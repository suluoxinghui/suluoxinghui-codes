"""
E1~E2 全部 11 台机器的标准蓝图模板库（基于 docs/item-ids-e0-e2.md）。
既用于首次初始化 blueprints/*.json，也供工作台“新建模板/重置默认”使用。
"""

from __future__ import annotations
import json
from pathlib import Path
from typing import Dict, Any, List


def _base_blueprint(
    machine_id: str,
    name_zh: str,
    code: str,
    theme: str,
    era_badge: str,
    serial: str,
    description: str,
    widgets: List[Dict[str, Any]],
    boot_mode: str = "scan_reveal",
    legacy_id: str | None = None,
    sim_defaults: Dict[str, Any] | None = None,
) -> Dict[str, Any]:
    meta: Dict[str, Any] = {
        "id": machine_id,
        "name_zh": name_zh,
        "code": code,
        "theme": theme,
        "era_badge": era_badge,
        "serial": serial,
        "description": description,
        "width": 210,
        "height": 184,
    }
    if legacy_id:
        meta["legacy_id"] = legacy_id

    common_widgets: List[Dict[str, Any]] = [
        {
            "id": "status_beacon",
            "type": "status_beacon",
            "x": 176,
            "y": 7,
            "w": 22,
            "h": 9,
            "bind": "status",
        },
        {
            "id": "logistics_divider",
            "type": "divider_band",
            "x": 12,
            "y": 93,
            "w": 186,
            "h": 9,
            "label": "LOGISTICS BAY // 36-SLOT",
        },
        {
            "id": "player_inv",
            "type": "player_inventory",
            "x": 24,
            "y": 104,
            "w": 162,
            "h": 76,
        },
    ]

    return {
        "schema_version": "1.0",
        "meta": meta,
        "motion": {
            "boot": {
                "mode": boot_mode,
                "duration_ms": 280,
                "easing": "ease_out_expo",
                "bracket_lock_flash": True,
            },
            "ambient": {
                "scanline_enabled": True,
                "scanline_speed_px_s": 22.0,
                "scanline_alpha": 0.13,
                "grid_breathe_alpha": 0.05,
            },
            "flow": {
                "pulse_period_ms": 1100,
                "chevron_step_ms": 170,
                "energy_wave_speed": 1.6,
                "fluid_wave_speed": 2.2,
            },
            "beacon": {
                "idle_period_ms": 2400,
                "active_period_ms": 1100,
                "alert_period_ms": 500,
            },
            "hover": {
                "reticle_enabled": True,
                "reticle_expand_px": 2,
                "tooltip_accent_bar": True,
            },
        },
        "simulation": sim_defaults or {
            "status": "active",
            "progress": 0.64,
            "progress_2": 0.38,
            "energy": 0.72,
            "energy_max": 30000,
            "fluid": 0.68,
            "fluid_max": 8000,
            "burn": 0.55,
            "power_rate": 120,
            "altitude_y": 144,
        },
        "widgets": widgets + common_widgets,
    }


def _e1_single_lane_machine(
    machine_id: str,
    name_zh: str,
    code: str,
    serial: str,
    desc: str,
    progress_style: str,
    chamber_label: str,
    input_role: str = "input",
    telemetry_label: str = "PRESSURE",
    telemetry_unit: str = "BAR",
) -> Dict[str, Any]:
    widgets = [
        {
            "id": "chamber_panel",
            "type": "panel",
            "x": 14,
            "y": 27,
            "w": 126,
            "h": 62,
            "chamfer": 3,
            "brackets": True,
            "label": chamber_label,
        },
        {
            "id": "telemetry_panel",
            "type": "panel",
            "x": 144,
            "y": 27,
            "w": 52,
            "h": 62,
            "chamfer": 3,
            "brackets": True,
            "label": "TELEMETRY",
        },
        {
            "id": "conduit_main",
            "type": "conduit",
            "x": 46,
            "y": 54,
            "w": 64,
            "h": 2,
            "points": [[46, 55], [108, 55]],
        },
        {
            "id": "slot_in_0",
            "type": "slot",
            "x": 28,
            "y": 46,
            "w": 18,
            "h": 18,
            "slot_index": 0,
            "role": input_role,
            "label": "INPUT",
        },
        {
            "id": "progress_main",
            "type": "progress",
            "x": 54,
            "y": 47,
            "w": 46,
            "h": 16,
            "style": progress_style,
            "bind": "progress",
        },
        {
            "id": "slot_out_0",
            "type": "slot",
            "x": 108,
            "y": 46,
            "w": 18,
            "h": 18,
            "slot_index": 1,
            "role": "output",
            "label": "OUTPUT",
        },
        {
            "id": "hazard_bar",
            "type": "hazard_strip",
            "x": 20,
            "y": 79,
            "w": 114,
            "h": 5,
            "period": 6,
            "stripe_w": 3,
        },
        {
            "id": "progress_pct",
            "type": "telemetry_text",
            "x": 54,
            "y": 67,
            "w": 46,
            "h": 8,
            "align": "center",
            "format": "PROG {progress_pct}%",
            "bind": "progress",
        },
        {
            "id": "wave_load",
            "type": "waveform",
            "x": 148,
            "y": 38,
            "w": 44,
            "h": 22,
            "bind": "progress",
            "mode": "mechanical",
        },
        {
            "id": "lbl_metric",
            "type": "telemetry_text",
            "x": 148,
            "y": 64,
            "w": 44,
            "h": 8,
            "align": "left",
            "format": telemetry_label,
            "tone": "muted",
        },
        {
            "id": "val_metric",
            "type": "telemetry_text",
            "x": 148,
            "y": 73,
            "w": 44,
            "h": 9,
            "align": "left",
            "format": "{power_rate} " + telemetry_unit,
            "tone": "accent",
            "bind": "power_rate",
        },
    ]
    return _base_blueprint(
        machine_id=machine_id,
        name_zh=name_zh,
        code=code,
        theme="e1_industrial",
        era_badge="E1 // MK.I",
        serial=serial,
        description=desc,
        widgets=widgets,
        boot_mode="scan_reveal",
    )


def _e2_dual_lane_machine(
    machine_id: str,
    name_zh: str,
    code: str,
    serial: str,
    desc: str,
    progress_style: str,
    chamber_label: str,
    input_role: str = "input",
) -> Dict[str, Any]:
    widgets = [
        {
            "id": "chamber_panel",
            "type": "panel",
            "x": 14,
            "y": 27,
            "w": 146,
            "h": 62,
            "chamfer": 3,
            "brackets": True,
            "label": chamber_label,
        },
        {
            "id": "power_panel",
            "type": "panel",
            "x": 164,
            "y": 27,
            "w": 32,
            "h": 62,
            "chamfer": 3,
            "brackets": True,
            "label": "PWR",
        },
        # Lane A (Top)
        {
            "id": "conduit_a",
            "type": "conduit",
            "x": 48,
            "y": 46,
            "w": 76,
            "h": 2,
            "points": [[48, 46], [124, 46]],
        },
        {
            "id": "slot_in_0",
            "type": "slot",
            "x": 30,
            "y": 37,
            "w": 18,
            "h": 18,
            "slot_index": 0,
            "role": input_role,
            "label": "CH-A IN",
        },
        {
            "id": "progress_a",
            "type": "progress",
            "x": 58,
            "y": 39,
            "w": 56,
            "h": 14,
            "style": progress_style,
            "bind": "progress",
        },
        {
            "id": "slot_out_0",
            "type": "slot",
            "x": 124,
            "y": 37,
            "w": 18,
            "h": 18,
            "slot_index": 2,
            "role": "output",
            "label": "CH-A OUT",
        },
        # Lane B (Bottom)
        {
            "id": "conduit_b",
            "type": "conduit",
            "x": 48,
            "y": 70,
            "w": 76,
            "h": 2,
            "points": [[48, 70], [124, 70]],
        },
        {
            "id": "slot_in_1",
            "type": "slot",
            "x": 30,
            "y": 61,
            "w": 18,
            "h": 18,
            "slot_index": 1,
            "role": input_role,
            "label": "CH-B IN",
        },
        {
            "id": "progress_b",
            "type": "progress",
            "x": 58,
            "y": 63,
            "w": 56,
            "h": 14,
            "style": progress_style,
            "bind": "progress_2",
        },
        {
            "id": "slot_out_1",
            "type": "slot",
            "x": 124,
            "y": 61,
            "w": 18,
            "h": 18,
            "slot_index": 3,
            "role": "output",
            "label": "CH-B OUT",
        },
        {
            "id": "lane_tag_a",
            "type": "telemetry_text",
            "x": 18,
            "y": 44,
            "w": 10,
            "h": 7,
            "format": "A",
            "tone": "accent",
        },
        {
            "id": "lane_tag_b",
            "type": "telemetry_text",
            "x": 18,
            "y": 68,
            "w": 10,
            "h": 7,
            "format": "B",
            "tone": "accent",
        },
        # Right Segmented Energy Bar
        {
            "id": "energy_main",
            "type": "energy_bar",
            "x": 171,
            "y": 38,
            "w": 14,
            "h": 38,
            "bind": "energy",
        },
        {
            "id": "energy_pct",
            "type": "telemetry_text",
            "x": 165,
            "y": 79,
            "w": 30,
            "h": 7,
            "align": "center",
            "format": "{energy_pct}%",
            "tone": "accent",
            "bind": "energy",
        },
    ]
    return _base_blueprint(
        machine_id=machine_id,
        name_zh=name_zh,
        code=code,
        theme="e2_electric",
        era_badge="E2 // MK.II",
        serial=serial,
        description=desc,
        widgets=widgets,
        boot_mode="telemetry_lock",
        sim_defaults={
            "status": "active",
            "progress": 0.72,
            "progress_2": 0.41,
            "energy": 0.84,
            "energy_max": 60000,
            "fluid": 0.0,
            "fluid_max": 8000,
            "burn": 0.0,
            "power_rate": 240,
            "altitude_y": 64,
        },
    )


def build_all_presets() -> List[Dict[str, Any]]:
    presets: List[Dict[str, Any]] = []

    # ===== E1 · 蒸汽重工业 (4 台) =====
    presets.append(_e1_single_lane_machine(
        machine_id="crusher_mk1",
        name_zh="粉碎机 Mk.I",
        code="CRUSHER-01",
        serial="UEG-CR1-01",
        desc="E1 基础矿石粉碎机（1 原矿 → 2 矿粉，1 并行）",
        progress_style="crusher_jaws",
        chamber_label="CRUSHING BAY // 1X",
        input_role="ore",
        telemetry_label="TORQUE",
        telemetry_unit="KN",
    ))

    presets.append(_e1_single_lane_machine(
        machine_id="plate_press_mk1",
        name_zh="板材压制机 Mk.I",
        code="PRESS-01",
        serial="UEG-PP1-02",
        desc="E1 板材压制机（压制铜/铁/金/锡/铝/铅板，1 并行）",
        progress_style="press_piston",
        chamber_label="HYDRAULIC PRESS // 1X",
        input_role="ingot",
        telemetry_label="FORCE",
        telemetry_unit="MP",
    ))

    presets.append(_e1_single_lane_machine(
        machine_id="gear_cutter_mk1",
        name_zh="齿轮加工机 Mk.I",
        code="GEARCUT-01",
        serial="UEG-GC1-03",
        desc="E1 齿轮加工机（精密切削金属齿轮，1 并行）",
        progress_style="gear_mesh",
        chamber_label="MILLING UNIT // 1X",
        input_role="ingot",
        telemetry_label="RPM",
        telemetry_unit="HZ",
    ))

    presets.append(_e1_single_lane_machine(
        machine_id="coil_former_mk1",
        name_zh="线圈成型器 Mk.I",
        code="COILFRM-01",
        serial="UEG-CF1-04",
        desc="E1 线圈成型器（拉丝绕制金属线圈，1 并行）",
        progress_style="coil_wind",
        chamber_label="WINDING BAY // 1X",
        input_role="ingot",
        telemetry_label="TENSION",
        telemetry_unit="N",
    ))

    # ===== E2 · 电气化终端 (7 台) =====
    presets.append(_e2_dual_lane_machine(
        machine_id="crusher_mk2",
        name_zh="粉碎机 Mk.II",
        code="CRUSHER-02",
        serial="UEG-CR2-05",
        desc="E2 双通道电气粉碎机（1 原矿 → 3 矿粉，2 并行）",
        progress_style="crusher_jaws",
        chamber_label="DUAL CRUSHING // 2X",
        input_role="ore",
    ))

    presets.append(_e2_dual_lane_machine(
        machine_id="plate_press_mk2",
        name_zh="板材压制机 Mk.II",
        code="PRESS-02",
        serial="UEG-PP2-06",
        desc="E2 双通道液压压板机（2 并行高速压板）",
        progress_style="press_piston",
        chamber_label="DUAL HYDRAULIC // 2X",
        input_role="ingot",
    ))

    presets.append(_e2_dual_lane_machine(
        machine_id="gear_cutter_mk2",
        name_zh="齿轮加工机 Mk.II",
        code="GEARCUT-02",
        serial="UEG-GC2-12",
        desc="E2 双通道数控齿轮加工机（2 并行精密切削）",
        progress_style="gear_mesh",
        chamber_label="DUAL MILLING // 2X",
        input_role="ingot",
    ))

    presets.append(_e2_dual_lane_machine(
        machine_id="coil_former_mk2",
        name_zh="线圈成型器 Mk.II",
        code="COILFRM-02",
        serial="UEG-CF2-13",
        desc="E2 双通道高速线圈成型器（2 并行电磁绕制）",
        progress_style="coil_wind",
        chamber_label="DUAL WINDING // 2X",
        input_role="ingot",
    ))

    # 7. 电炉 Mk.I
    presets.append(_base_blueprint(
        machine_id="electric_furnace_mk1",
        name_zh="电炉 Mk.I",
        code="EFURN-01",
        serial="UEG-EF1-07",
        theme="e2_electric",
        era_badge="E2 // ARC",
        description="E2 电气化高级熔炉（速度 1.5x，纯电驱动）",
        boot_mode="center_expand",
        widgets=[
            {"id": "chamber_panel", "type": "panel", "x": 14, "y": 27, "w": 146, "h": 62, "chamfer": 3, "brackets": True, "label": "ARC SMELT // 1.5X"},
            {"id": "power_panel", "type": "panel", "x": 164, "y": 27, "w": 32, "h": 62, "chamfer": 3, "brackets": True, "label": "PWR"},
            {"id": "conduit_1", "type": "conduit", "x": 46, "y": 50, "w": 84, "h": 2, "points": [[46, 51], [130, 51]]},
            {"id": "slot_in_0", "type": "slot", "x": 28, "y": 42, "w": 18, "h": 18, "slot_index": 0, "role": "ore", "label": "INPUT"},
            {"id": "progress_heat", "type": "progress", "x": 54, "y": 43, "w": 68, "h": 16, "style": "furnace_heat", "bind": "progress"},
            {"id": "slot_out_0", "type": "slot", "x": 130, "y": 42, "w": 18, "h": 18, "slot_index": 1, "role": "output", "label": "OUTPUT"},
            {"id": "wave_arc", "type": "waveform", "x": 28, "y": 65, "w": 72, "h": 18, "bind": "progress", "mode": "electric"},
            {"id": "temp_readout", "type": "telemetry_text", "x": 106, "y": 67, "w": 46, "h": 8, "format": "ARC {progress_pct}%", "tone": "accent", "bind": "progress"},
            {"id": "rate_readout", "type": "telemetry_text", "x": 106, "y": 76, "w": 46, "h": 8, "format": "-200 J/T", "tone": "muted"},
            {"id": "energy_main", "type": "energy_bar", "x": 171, "y": 38, "w": 14, "h": 38, "bind": "energy"},
            {"id": "energy_pct", "type": "telemetry_text", "x": 165, "y": 79, "w": 30, "h": 7, "align": "center", "format": "{energy_pct}%", "tone": "accent", "bind": "energy"},
        ],
    ))

    # 8. 合金冶炼炉 Mk.I（3 输入汇流 → 雷纹合金）
    presets.append(_base_blueprint(
        machine_id="alloy_smelter_mk1",
        name_zh="合金冶炼炉 Mk.I",
        code="ALLOY-01",
        serial="UEG-AS1-08",
        theme="e2_electric",
        era_badge="E2 // ALLOY",
        description="E2 三元合金冶炼炉（3 输入汇流合成雷纹合金）",
        boot_mode="telemetry_lock",
        widgets=[
            {"id": "chamber_panel", "type": "panel", "x": 14, "y": 27, "w": 146, "h": 62, "chamfer": 3, "brackets": True, "label": "ALLOY FUSION // 3-IN"},
            {"id": "power_panel", "type": "panel", "x": 164, "y": 27, "w": 32, "h": 62, "chamfer": 3, "brackets": True, "label": "PWR"},
            # 3-to-1 convergence conduits
            {"id": "conduit_top", "type": "conduit", "x": 42, "y": 46, "w": 36, "h": 14, "points": [[42, 46], [58, 46], [68, 58]]},
            {"id": "conduit_mid", "type": "conduit", "x": 62, "y": 58, "w": 14, "h": 2, "points": [[62, 58], [76, 58]]},
            {"id": "conduit_bot", "type": "conduit", "x": 42, "y": 58, "w": 36, "h": 18, "points": [[42, 74], [58, 74], [68, 58]]},
            {"id": "conduit_out", "type": "conduit", "x": 120, "y": 58, "w": 12, "h": 2, "points": [[120, 58], [130, 58]]},
            # 3 Input slots arranged cleanly below panel title
            {"id": "slot_in_0", "type": "slot", "x": 24, "y": 37, "w": 18, "h": 18, "slot_index": 0, "role": "ingot", "label": "MAT-A"},
            {"id": "slot_in_1", "type": "slot", "x": 44, "y": 49, "w": 18, "h": 18, "slot_index": 1, "role": "catalyst", "label": "CAT"},
            {"id": "slot_in_2", "type": "slot", "x": 24, "y": 65, "w": 18, "h": 18, "slot_index": 2, "role": "ingot", "label": "MAT-B"},
            {"id": "progress_alloy", "type": "progress", "x": 74, "y": 50, "w": 46, "h": 16, "style": "alloy_merge", "bind": "progress"},
            {"id": "slot_out_0", "type": "slot", "x": 130, "y": 49, "w": 18, "h": 18, "slot_index": 3, "role": "output", "label": "ALLOY"},
            {"id": "prog_readout", "type": "telemetry_text", "x": 74, "y": 72, "w": 46, "h": 8, "align": "center", "format": "SYNC {progress_pct}%", "tone": "accent", "bind": "progress"},
            {"id": "energy_main", "type": "energy_bar", "x": 171, "y": 38, "w": 14, "h": 38, "bind": "energy"},
            {"id": "energy_pct", "type": "telemetry_text", "x": 165, "y": 79, "w": 30, "h": 7, "align": "center", "format": "{energy_pct}%", "tone": "accent", "bind": "energy"},
        ],
    ))

    # 9. 蒸汽发电机（蒸汽流体柱 + 汽轮机发电）
    presets.append(_base_blueprint(
        machine_id="steam_generator",
        name_zh="蒸汽发电机",
        code="STEAMGEN-01",
        serial="UEG-SG1-09",
        theme="e2_electric",
        era_badge="E2 // TURBINE",
        description="E2 蒸汽汽轮发电机（输入蒸汽驱动涡轮输出电力）",
        boot_mode="scan_reveal",
        widgets=[
            {"id": "fluid_panel", "type": "panel", "x": 14, "y": 27, "w": 52, "h": 62, "chamfer": 3, "brackets": True, "label": "STEAM"},
            {"id": "turbine_panel", "type": "panel", "x": 70, "y": 27, "w": 90, "h": 62, "chamfer": 3, "brackets": True, "label": "TURBINE CORE"},
            {"id": "power_panel", "type": "panel", "x": 164, "y": 27, "w": 32, "h": 62, "chamfer": 3, "brackets": True, "label": "PWR"},
            {"id": "steam_tank", "type": "fluid_tank", "x": 20, "y": 38, "w": 16, "h": 38, "bind": "fluid"},
            {"id": "slot_fluid_in", "type": "slot", "x": 42, "y": 48, "w": 18, "h": 18, "slot_index": 0, "role": "fluid", "label": "CELL"},
            {"id": "steam_val", "type": "telemetry_text", "x": 18, "y": 80, "w": 44, "h": 7, "format": "{fluid_mb} MB", "tone": "accent", "bind": "fluid"},
            {"id": "progress_turbine", "type": "progress", "x": 78, "y": 39, "w": 74, "h": 14, "style": "chevron_arrow", "bind": "fluid"},
            {"id": "wave_turbine", "type": "waveform", "x": 78, "y": 56, "w": 74, "h": 18, "bind": "fluid", "mode": "electric"},
            {"id": "out_rate", "type": "telemetry_text", "x": 78, "y": 77, "w": 74, "h": 8, "align": "center", "format": "OUT +{power_rate} J/T", "tone": "accent", "bind": "power_rate"},
            {"id": "energy_main", "type": "energy_bar", "x": 171, "y": 38, "w": 14, "h": 38, "bind": "energy"},
            {"id": "energy_pct", "type": "telemetry_text", "x": 165, "y": 79, "w": 30, "h": 7, "align": "center", "format": "{energy_pct}%", "tone": "accent", "bind": "energy"},
        ],
        sim_defaults={
            "status": "active",
            "progress": 0.80,
            "progress_2": 0.0,
            "energy": 0.66,
            "energy_max": 40000,
            "fluid": 0.74,
            "fluid_max": 8000,
            "burn": 0.0,
            "power_rate": 320,
            "altitude_y": 64,
        },
    ))

    # 10. 火力发电机（兼容现有 furnace_generator）
    presets.append(_base_blueprint(
        machine_id="thermal_generator",
        legacy_id="furnace_generator",
        name_zh="火力发电机",
        code="THERMAL-01",
        serial="UEG-TG1-10",
        theme="e2_electric",
        era_badge="E2 // THERM",
        description="E2 火力发电机（燃烧燃料产电 120 J/t，容量 30,000 E；对应现有 furnace_generator）",
        boot_mode="scan_reveal",
        widgets=[
            {"id": "chamber_panel", "type": "panel", "x": 14, "y": 27, "w": 146, "h": 62, "chamfer": 3, "brackets": True, "label": "COMBUSTION CHAMBER"},
            {"id": "power_panel", "type": "panel", "x": 164, "y": 27, "w": 32, "h": 62, "chamfer": 3, "brackets": True, "label": "PWR"},
            {"id": "conduit_burn", "type": "conduit", "x": 46, "y": 51, "w": 114, "h": 2, "points": [[46, 51], [160, 51]]},
            {"id": "slot_fuel", "type": "slot", "x": 26, "y": 42, "w": 18, "h": 18, "slot_index": 0, "role": "fuel", "label": "FUEL"},
            {"id": "progress_burn", "type": "progress", "x": 54, "y": 43, "w": 48, "h": 16, "style": "furnace_heat", "bind": "burn"},
            {"id": "wave_output", "type": "waveform", "x": 108, "y": 41, "w": 46, "h": 20, "bind": "burn", "mode": "electric"},
            {"id": "hazard_burn", "type": "hazard_strip", "x": 20, "y": 79, "w": 62, "h": 5, "period": 6, "stripe_w": 3},
            {"id": "burn_val", "type": "telemetry_text", "x": 26, "y": 65, "w": 56, "h": 8, "format": "BURN {burn_pct}%", "tone": "warn", "bind": "burn"},
            {"id": "energy_val", "type": "telemetry_text", "x": 86, "y": 66, "w": 70, "h": 8, "align": "right", "format": "{energy_now}/{energy_max} E", "tone": "accent", "bind": "energy"},
            {"id": "rate_val", "type": "telemetry_text", "x": 86, "y": 76, "w": 70, "h": 8, "align": "right", "format": "+{power_rate} J/T", "tone": "muted", "bind": "power_rate"},
            {"id": "energy_main", "type": "energy_bar", "x": 171, "y": 38, "w": 14, "h": 38, "bind": "energy"},
            {"id": "energy_pct", "type": "telemetry_text", "x": 165, "y": 79, "w": 30, "h": 7, "align": "center", "format": "{energy_pct}%", "tone": "accent", "bind": "energy"},
        ],
        sim_defaults={
            "status": "active",
            "progress": 0.58,
            "progress_2": 0.0,
            "energy": 0.62,
            "energy_max": 30000,
            "fluid": 0.0,
            "fluid_max": 8000,
            "burn": 0.68,
            "power_rate": 120,
            "altitude_y": 64,
        },
    ))

    # 11. 风力发电机（Y 轴高度遥测 + 气动示波器）
    presets.append(_base_blueprint(
        machine_id="wind_generator",
        name_zh="风力发电机",
        code="WINDGEN-01",
        serial="UEG-WG1-11",
        theme="e2_electric",
        era_badge="E2 // AERO",
        description="E2 风力发电机（发电效率随放置高度 Y 轴提升，无原料槽）",
        boot_mode="center_expand",
        widgets=[
            {"id": "aero_panel", "type": "panel", "x": 14, "y": 27, "w": 146, "h": 62, "chamfer": 3, "brackets": True, "label": "AERO TELEMETRY // Y-AXIS"},
            {"id": "power_panel", "type": "panel", "x": 164, "y": 27, "w": 32, "h": 62, "chamfer": 3, "brackets": True, "label": "PWR"},
            {"id": "wave_wind", "type": "waveform", "x": 20, "y": 38, "w": 84, "h": 28, "bind": "altitude_y", "mode": "wind"},
            {"id": "progress_rotor", "type": "progress", "x": 20, "y": 70, "w": 84, "h": 12, "style": "chevron_arrow", "bind": "progress"},
            {"id": "alt_lbl", "type": "telemetry_text", "x": 110, "y": 39, "w": 46, "h": 7, "format": "ALTITUDE", "tone": "muted"},
            {"id": "alt_val", "type": "telemetry_text", "x": 110, "y": 48, "w": 46, "h": 8, "format": "Y = {altitude_y}", "tone": "accent", "bind": "altitude_y"},
            {"id": "eff_lbl", "type": "telemetry_text", "x": 110, "y": 60, "w": 46, "h": 7, "format": "OUTPUT", "tone": "muted"},
            {"id": "eff_val", "type": "telemetry_text", "x": 110, "y": 69, "w": 46, "h": 8, "format": "+{power_rate} J/T", "tone": "accent", "bind": "power_rate"},
            {"id": "energy_main", "type": "energy_bar", "x": 171, "y": 38, "w": 14, "h": 38, "bind": "energy"},
            {"id": "energy_pct", "type": "telemetry_text", "x": 165, "y": 79, "w": 30, "h": 7, "align": "center", "format": "{energy_pct}%", "tone": "accent", "bind": "energy"},
        ],
        sim_defaults={
            "status": "active",
            "progress": 0.78,
            "progress_2": 0.0,
            "energy": 0.88,
            "energy_max": 30000,
            "fluid": 0.0,
            "fluid_max": 8000,
            "burn": 0.0,
            "power_rate": 165,
            "altitude_y": 192,
        },
    ))

    return presets


def create_from_archetype(
    archetype: str,
    machine_id: str,
    name_zh: str,
    code: str | None = None,
    theme_id: str | None = None,
    width: int = 210,
    height: int = 184,
) -> Dict[str, Any]:
    """根据模板原型生成一台可直接编辑的新机器蓝图（供工作台新建向导使用）。"""
    clean_code = (code or machine_id.upper())[:12]
    presets_by_id = {bp["meta"]["id"]: bp for bp in build_all_presets()}

    if archetype == "blank":
        bp = _base_blueprint(
            machine_id=machine_id,
            name_zh=name_zh or machine_id,
            code=clean_code,
            theme=theme_id or "e2_electric",
            era_badge="E2 // CUSTOM",
            serial="UEG-CUS-99",
            description="自定义 UEG 机器界面",
            widgets=[
                {
                    "id": "main_panel",
                    "type": "panel",
                    "x": 14,
                    "y": 27,
                    "w": 182,
                    "h": 62,
                    "chamfer": 3,
                    "brackets": True,
                    "label": "PROCESS MODULE",
                }
            ],
        )
    else:
        source_map = {
            "e1_single": "crusher_mk1",
            "e2_dual": "crusher_mk2",
            "e2_alloy": "alloy_smelter_mk1",
            "e2_generator": "thermal_generator",
            "e2_steam": "steam_generator",
            "e2_aero": "wind_generator",
        }
        src = presets_by_id.get(source_map.get(archetype, "crusher_mk1"), presets_by_id["crusher_mk1"])
        bp = json.loads(json.dumps(src))
        bp["meta"]["id"] = machine_id
        bp["meta"]["name_zh"] = name_zh or machine_id
        bp["meta"]["code"] = clean_code
        bp["meta"].pop("legacy_id", None)
        if theme_id:
            bp["meta"]["theme"] = theme_id

    if width == 176 and height == 166:
        bp["meta"]["width"] = 176
        bp["meta"]["height"] = 166
        for wg in bp["widgets"]:
            if wg["type"] == "player_inventory":
                wg["x"], wg["y"] = 7, 83
            elif wg["type"] == "divider_band":
                wg["x"], wg["y"], wg["w"] = 7, 73, 162
            elif wg["type"] == "status_beacon":
                wg["x"], wg["y"] = 142, 7
            else:
                wg["x"] = max(6, min(176 - int(wg["w"]) - 6, int(wg["x"])))
                wg["y"] = max(6, min(166 - int(wg["h"]) - 6, int(wg["y"])))
    else:
        bp["meta"]["width"] = width
        bp["meta"]["height"] = height

    return bp


def write_all_presets(blueprints_dir: Path, overwrite: bool = False) -> List[Path]:
    blueprints_dir.mkdir(parents=True, exist_ok=True)
    written: List[Path] = []
    for bp in build_all_presets():
        out_path = blueprints_dir / f"{bp['meta']['id']}.json"
        if overwrite or not out_path.exists():
            out_path.write_text(json.dumps(bp, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
            written.append(out_path)
    return written
