"""
UEG / 流浪地球 UI 可视化制作工作台本地服务。
纯 Python 标准库 + Pillow，运行即开浏览器：
    python server.py --port 8765
"""

from __future__ import annotations
import argparse
import io
import json
import mimetypes
import re
import sys
import webbrowser
from http import HTTPStatus
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path
from typing import Dict, Any
from urllib.parse import urlparse

ROOT = Path(__file__).resolve().parent
if str(ROOT) not in sys.path:
    sys.path.insert(0, str(ROOT))

from generator.themes import THEMES
from generator.motion_lang import BOOT_MODES, EASING_CURVES, DEFAULT_MOTION, format_motion_dsl
from generator.texture_gen import render_machine_texture
from generator.java_codegen import (
    generate_machine_ui_spec_java,
    generate_machine_screen_java,
    generate_ueg_motion_java,
)
from generator.build_all import build_all, export_single
from generator.presets import write_all_presets

WEB_DIR = ROOT / "web"
BLUEPRINTS_DIR = ROOT / "blueprints"
OUTPUT_DIR = ROOT / "output"

VALID_ID_RE = re.compile(r"^[a-z0-9_]{2,48}$")


def load_all_blueprints() -> list[Dict[str, Any]]:
    if not BLUEPRINTS_DIR.exists() or not any(BLUEPRINTS_DIR.glob("*.json")):
        write_all_presets(BLUEPRINTS_DIR, overwrite=False)
    items = []
    for p in sorted(BLUEPRINTS_DIR.glob("*.json")):
        try:
            items.append(json.loads(p.read_text(encoding="utf-8")))
        except Exception as exc:
            print(f"[WARN] Failed to load {p.name}: {exc}")
    # Order E1 before E2, then alphabetical
    items.sort(key=lambda b: (b.get("meta", {}).get("theme", "z"), b.get("meta", {}).get("serial", ""), b.get("meta", {}).get("id", "")))
    return items


class WorkbenchHandler(BaseHTTPRequestHandler):
    def log_message(self, format: str, *args: Any) -> None:
        # Keep terminal clean unless error
        if args and len(args) >= 2 and str(args[1]).startswith(("4", "5")):
            super().log_message(format, *args)

    def _send_json(self, payload: Any, status: int = HTTPStatus.OK) -> None:
        raw = json.dumps(payload, ensure_ascii=False).encode("utf-8")
        self.send_response(status)
        self.send_header("Content-Type", "application/json; charset=utf-8")
        self.send_header("Content-Length", str(len(raw)))
        self.send_header("Cache-Control", "no-store")
        self.end_headers()
        self.wfile.write(raw)

    def _send_bytes(self, data: bytes, content_type: str, status: int = HTTPStatus.OK) -> None:
        self.send_response(status)
        self.send_header("Content-Type", content_type)
        self.send_header("Content-Length", str(len(data)))
        self.send_header("Cache-Control", "no-store")
        self.end_headers()
        self.wfile.write(data)

    def _read_json_body(self) -> Dict[str, Any]:
        length = int(self.headers.get("Content-Length", "0"))
        raw = self.rfile.read(length) if length > 0 else b"{}"
        return json.loads(raw.decode("utf-8"))

    def do_GET(self) -> None:
        parsed = urlparse(self.path)
        path = parsed.path

        if path == "/api/config":
            self._send_json({
                "themes": THEMES,
                "boot_modes": BOOT_MODES,
                "easing_curves": EASING_CURVES,
                "default_motion": DEFAULT_MOTION,
                "blueprints": load_all_blueprints(),
                "output_dir": str(OUTPUT_DIR),
            })
            return

        if path == "/api/health":
            self._send_json({"ok": True})
            return

        # Serve static files from web/
        rel = "index.html" if path in ("/", "") else path.lstrip("/")
        file_path = (WEB_DIR / rel).resolve()
        if not str(file_path).startswith(str(WEB_DIR.resolve())) or not file_path.is_file():
            self._send_json({"error": "Not found"}, HTTPStatus.NOT_FOUND)
            return

        ctype, _ = mimetypes.guess_type(str(file_path))
        self._send_bytes(file_path.read_bytes(), ctype or "application/octet-stream")

    def do_POST(self) -> None:
        parsed = urlparse(self.path)
        path = parsed.path

        try:
            body = self._read_json_body()
        except Exception as exc:
            self._send_json({"error": f"Invalid JSON body: {exc}"}, HTTPStatus.BAD_REQUEST)
            return

        try:
            if path == "/api/preview-texture":
                img = render_machine_texture(body, canvas_256=False)
                buf = io.BytesIO()
                img.save(buf, format="PNG")
                self._send_bytes(buf.getvalue(), "image/png")
                return

            if path == "/api/codegen":
                mid = body.get("meta", {}).get("id", "custom_machine")
                theme_id = body.get("meta", {}).get("theme", "e1_industrial")
                self._send_json({
                    "motion_dsl": format_motion_dsl(mid, theme_id, body.get("motion", {})),
                    "spec_java": generate_machine_ui_spec_java(body),
                    "screen_java": generate_machine_screen_java(body),
                    "runtime_motion_java": generate_ueg_motion_java(),
                })
                return

            if path == "/api/save":
                mid = str(body.get("meta", {}).get("id", "")).strip()
                if not VALID_ID_RE.match(mid):
                    self._send_json({"error": "机器 ID 须为 2~48 位小写字母、数字或下划线"}, HTTPStatus.BAD_REQUEST)
                    return
                BLUEPRINTS_DIR.mkdir(parents=True, exist_ok=True)
                target = BLUEPRINTS_DIR / f"{mid}.json"
                target.write_text(json.dumps(body, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
                self._send_json({"ok": True, "path": str(target), "id": mid})
                return

            if path == "/api/export-one":
                mid = str(body.get("meta", {}).get("id", "")).strip()
                if not VALID_ID_RE.match(mid):
                    self._send_json({"error": "无效的机器 ID"}, HTTPStatus.BAD_REQUEST)
                    return
                # Also persist blueprint
                BLUEPRINTS_DIR.mkdir(parents=True, exist_ok=True)
                (BLUEPRINTS_DIR / f"{mid}.json").write_text(
                    json.dumps(body, ensure_ascii=False, indent=2) + "\n", encoding="utf-8"
                )
                result = export_single(body, OUTPUT_DIR)
                self._send_json({"ok": True, "result": result})
                return

            if path == "/api/export-all":
                summary = build_all(BLUEPRINTS_DIR, OUTPUT_DIR)
                self._send_json({"ok": True, "summary": summary})
                return

            if path == "/api/reset-presets":
                paths = write_all_presets(BLUEPRINTS_DIR, overwrite=True)
                self._send_json({"ok": True, "count": len(paths), "blueprints": load_all_blueprints()})
                return

            self._send_json({"error": "Unknown API endpoint"}, HTTPStatus.NOT_FOUND)
        except Exception as exc:
            self._send_json({"error": str(exc)}, HTTPStatus.INTERNAL_SERVER_ERROR)


def main() -> None:
    parser = argparse.ArgumentParser(description="UEG Wandering Earth UI Workbench Server")
    parser.add_argument("--host", default="127.0.0.1")
    parser.add_argument("--port", type=int, default=8765)
    parser.add_argument("--no-browser", action="store_true")
    args = parser.parse_args()

    url = f"http://{args.host}:{args.port}"
    server = ThreadingHTTPServer((args.host, args.port), WorkbenchHandler)
    print(f"[UEG-WORKBENCH] Running at {url}")
    print(f"[UEG-WORKBENCH] Blueprints : {BLUEPRINTS_DIR}")
    print(f"[UEG-WORKBENCH] Output Dir : {OUTPUT_DIR}")
    print("[UEG-WORKBENCH] Press Ctrl+C to stop.")

    if not args.no_browser:
        webbrowser.open(url)

    try:
        server.serve_forever()
    except KeyboardInterrupt:
        print("\n[UEG-WORKBENCH] Stopped.")
    finally:
        server.server_close()


if __name__ == "__main__":
    main()
