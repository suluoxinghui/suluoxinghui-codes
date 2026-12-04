"""
UEG Motion Language (流浪地球动效语言规范)

统一定义工作台 Canvas 实时预览引擎与 Minecraft 1.21.1 Java 运行时共享的
声明式动效原语、缓动函数、开机自检序列与状态反馈预设。
"""

from __future__ import annotations
from typing import Dict, Any

EASING_CURVES = {
    "linear": "线性推进，适用于恒速扫描线与传送脉冲",
    "ease_out_expo": "极速切入后精密锁定，适用于开机面板展开与角标对准",
    "ease_out_cubic": "平滑机械阻尼减速，适用于能量柱液位与数值过渡",
    "quantized_step": "工业离散步进（8 级量化），适用于 550W/UEG 仪表数字跳变",
    "heartbeat": "MOSS 单眼式双脉冲心跳曲线，适用于在线/告警指示灯",
}

BOOT_MODES = {
    "scan_reveal": {
        "label": "扫描线自检展开",
        "description": "亮青/橙色扫描光束自上而下扫过面板，逐行显现内部模块与角标锁定",
        "default_duration_ms": 280,
    },
    "center_expand": {
        "label": "中线横向展开",
        "description": "从水平中轴线极速上下展开，配合边框高光闪动",
        "default_duration_ms": 240,
    },
    "telemetry_lock": {
        "label": "准星聚焦锁定",
        "description": "四角 L 型定位锚点向内收敛锁定，同时读数完成自检稳定",
        "default_duration_ms": 300,
    },
    "none": {
        "label": "无开机动画（即时显示）",
        "description": "打开瞬间直接呈现终态，适合高频操作机器",
        "default_duration_ms": 0,
    },
}

DEFAULT_MOTION: Dict[str, Any] = {
    "boot": {
        "mode": "scan_reveal",
        "duration_ms": 280,
        "easing": "ease_out_expo",
        "bracket_lock_flash": True,
    },
    "ambient": {
        "scanline_enabled": True,
        "scanline_speed_px_s": 22.0,
        "scanline_alpha": 0.14,
        "grid_breathe_alpha": 0.06,
    },
    "flow": {
        "pulse_period_ms": 1100,
        "chevron_step_ms": 180,
        "energy_wave_speed": 1.6,
        "fluid_wave_speed": 2.2,
    },
    "beacon": {
        "idle_period_ms": 2400,
        "active_period_ms": 1200,
        "alert_period_ms": 520,
    },
    "hover": {
        "reticle_enabled": True,
        "reticle_expand_px": 2,
        "tooltip_accent_bar": True,
    },
}


def merge_motion(custom: Dict[str, Any] | None) -> Dict[str, Any]:
    """Deep-merge user motion config with DEFAULT_MOTION."""
    result: Dict[str, Any] = {}
    custom = custom or {}
    for section, defaults in DEFAULT_MOTION.items():
        merged = dict(defaults)
        if isinstance(custom.get(section), dict):
            merged.update(custom[section])
        result[section] = merged
    return result


def format_motion_dsl(machine_id: str, theme_id: str, motion: Dict[str, Any]) -> str:
    """Render a readable UEG Motion Language DSL block for preview/documentation."""
    m = merge_motion(motion)
    b = m["boot"]
    a = m["ambient"]
    f = m["flow"]
    bc = m["beacon"]
    h = m["hover"]
    return f"""// UEG-ML v1.0 :: Wandering Earth Motion Specification
machine "{machine_id}" theme "{theme_id}" {{
  sequence boot {{
    mode     = {b['mode']};
    duration = {b['duration_ms']}ms;
    easing   = {b['easing']};
    lockFlash = {str(b['bracket_lock_flash']).lower()};
  }}

  field ambient {{
    scanline = {str(a['scanline_enabled']).lower()} @ {a['scanline_speed_px_s']}px/s (alpha={a['scanline_alpha']});
    gridBreathe = {a['grid_breathe_alpha']};
  }}

  signal flow {{
    pulsePeriod  = {f['pulse_period_ms']}ms;
    chevronStep  = {f['chevron_step_ms']}ms;
    energyWave   = {f['energy_wave_speed']}Hz;
    fluidWave    = {f['fluid_wave_speed']}Hz;
  }}

  beacon status {{
    idle   = {bc['idle_period_ms']}ms;
    active = {bc['active_period_ms']}ms;
    alert  = {bc['alert_period_ms']}ms;
  }}

  interact hover {{
    reticle = {str(h['reticle_enabled']).lower()} (+{h['reticle_expand_px']}px);
    tooltipAccentBar = {str(h['tooltip_accent_bar']).lower()};
  }}
}}
"""
