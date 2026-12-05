"""
UEG UI 蓝图实时体检器（Layout Linter）。

在工作台、CLI 构建与自动化测试中共用，提前拦截常见 Minecraft GUI 隐患：
- 槽位索引冲突（会导致 ScreenHandler 槽位错乱或崩溃）
- 槽位之间或槽位与玩家背包重叠
- 组件超出画布边界（或超出 256x256 贴图上限）
- 重复组件 ID
- 槽位压住所属子面板的顶栏铭牌
- 遥测读数在极限数值下可能超出文本框宽度
"""

from __future__ import annotations
import re
from typing import Dict, Any, List

VALID_ID_RE = re.compile(r"^[a-z0-9_]{2,48}$")


def _rects_overlap(a: Dict[str, Any], b: Dict[str, Any]) -> bool:
    return (
        int(a["x"]) < int(b["x"]) + int(b["w"])
        and int(a["x"]) + int(a["w"]) > int(b["x"])
        and int(a["y"]) < int(b["y"]) + int(b["h"])
        and int(a["y"]) + int(a["h"]) > int(b["y"])
    )


def _sample_telemetry_text(fmt: str, sim: Dict[str, Any]) -> str:
    energy_max = int(sim.get("energy_max", 30000))
    fluid_max = int(sim.get("fluid_max", 8000))
    return (
        str(fmt or "")
        .replace("{progress_pct}", "100")
        .replace("{progress_2_pct}", "100")
        .replace("{energy_pct}", "100")
        .replace("{energy_now}", str(energy_max))
        .replace("{energy_max}", str(energy_max))
        .replace("{fluid_mb}", str(fluid_max))
        .replace("{burn_pct}", "100")
        .replace("{power_rate}", str(int(sim.get("power_rate", 120))))
        .replace("{altitude_y}", "320")
    )


def lint_blueprint(blueprint: Dict[str, Any]) -> List[Dict[str, Any]]:
    """Return a list of structured lint issues: {level: 'error'|'warn', widget_id, code, message}."""
    issues: List[Dict[str, Any]] = []
    meta = blueprint.get("meta") or {}
    widgets = blueprint.get("widgets") or []
    sim = blueprint.get("simulation") or {}

    mid = str(meta.get("id", "")).strip()
    if not VALID_ID_RE.match(mid):
        issues.append({
            "level": "error",
            "widget_id": None,
            "code": "INVALID_MACHINE_ID",
            "message": f"机器 ID '{mid}' 不合法（须为 2~48 位小写字母、数字或下划线）",
        })

    w = int(meta.get("width", 210))
    h = int(meta.get("height", 184))
    if w < 160 or w > 256 or h < 140 or h > 256:
        issues.append({
            "level": "error",
            "widget_id": None,
            "code": "CANVAS_OUT_OF_RANGE",
            "message": f"画布尺寸 {w}×{h} 超出 Minecraft GUI 标准范围（宽 160~256，高 140~256）",
        })

    seen_ids: set[str] = set()
    slot_indices: Dict[int, str] = {}
    slots: List[Dict[str, Any]] = []
    panels: List[Dict[str, Any]] = []
    inv_widget: Dict[str, Any] | None = None

    for wg in widgets:
        wid = str(wg.get("id", ""))
        wtype = wg.get("type", "")
        wx, wy = int(wg.get("x", 0)), int(wg.get("y", 0))
        ww, wh = int(wg.get("w", 0)), int(wg.get("h", 0))

        if wid in seen_ids:
            issues.append({
                "level": "error",
                "widget_id": wid,
                "code": "DUPLICATE_WIDGET_ID",
                "message": f"组件 ID '{wid}' 重复",
            })
        seen_ids.add(wid)

        # Bounds check
        if wx < 2 or wy < 2 or wx + ww > w - 2 or wy + wh > h - 2:
            issues.append({
                "level": "error",
                "widget_id": wid,
                "code": "OUT_OF_BOUNDS",
                "message": f"组件 {wid} ({wx},{wy} {ww}×{wh}) 超出画布安全边界",
            })

        if wtype == "slot":
            slots.append(wg)
            sidx = int(wg.get("slot_index", 0))
            if sidx in slot_indices:
                issues.append({
                    "level": "error",
                    "widget_id": wid,
                    "code": "DUPLICATE_SLOT_INDEX",
                    "message": f"槽位 {wid} 与 {slot_indices[sidx]} 共用了相同的 slot_index={sidx}",
                })
            else:
                slot_indices[sidx] = wid
        elif wtype == "panel":
            panels.append(wg)
        elif wtype == "player_inventory":
            inv_widget = wg
        elif wtype == "telemetry_text":
            sample = _sample_telemetry_text(wg.get("format", ""), sim)
            # Worst-case width at 0.75x MC font (~4.5px per char)
            est_w = len(sample) * 4.5
            if ww > 0 and est_w > ww + 8:
                issues.append({
                    "level": "warn",
                    "widget_id": wid,
                    "code": "TEXT_MAY_SHRINK",
                    "message": f"遥测文本 {wid} 在峰值 '{sample}' 下较窄（宽 {ww}px，游戏内会自动缩小适配）",
                })

    # Slot-to-slot overlap check
    for i in range(len(slots)):
        for j in range(i + 1, len(slots)):
            if _rects_overlap(slots[i], slots[j]):
                issues.append({
                    "level": "error",
                    "widget_id": slots[j]["id"],
                    "code": "SLOT_OVERLAP",
                    "message": f"槽位 {slots[i]['id']} 与 {slots[j]['id']} 发生区域重叠",
                })

    # Slot overlapping player inventory
    if inv_widget is not None:
        for sl in slots:
            if _rects_overlap(sl, inv_widget):
                issues.append({
                    "level": "error",
                    "widget_id": sl["id"],
                    "code": "SLOT_HITS_INVENTORY",
                    "message": f"机器槽位 {sl['id']} 与玩家背包区重叠",
                })

    # Slot touching panel header text
    for sl in slots:
        for pn in panels:
            if not pn.get("label"):
                continue
            title_band = {"x": pn["x"], "y": pn["y"], "w": pn["w"], "h": 9}
            if _rects_overlap(sl, title_band):
                issues.append({
                    "level": "warn",
                    "widget_id": sl["id"],
                    "code": "SLOT_TOUCHES_PANEL_TITLE",
                    "message": f"槽位 {sl['id']} 贴近或压住子面板 {pn['id']} 顶栏标题",
                })

    return issues
