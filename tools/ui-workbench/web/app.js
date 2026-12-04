(() => {
  const state = {
    themes: {},
    bootModes: {},
    easingCurves: {},
    blueprints: [],
    current: null,
    selectedWidgetId: null,
    hoveredWidget: null,
    baseImage: null,
    zoom: 3,
    showGrid: true,
    showBounds: true,
    snap2px: true,
    bootStartMs: performance.now(),
    simAutoLoop: true,
    activeCodeTab: "motion_dsl",
    codeCache: {},
    drag: null,
    textureTimer: null,
  };

  const els = {
    canvas: document.getElementById("uiCanvas"),
    machineList: document.getElementById("machineList"),
    layerList: document.getElementById("layerList"),
    widgetCountTag: document.getElementById("widgetCountTag"),
    stageEraBadge: document.getElementById("stageEraBadge"),
    stageMachineTitle: document.getElementById("stageMachineTitle"),
    stageDimInfo: document.getElementById("stageDimInfo"),
    cursorCoord: document.getElementById("cursorCoord"),
    statusToast: document.getElementById("statusToast"),
    codePreview: document.getElementById("codePreview"),
    widgetPropForm: document.getElementById("widgetPropForm"),
    sizePresetSelect: document.getElementById("sizePresetSelect"),
    zoomSelect: document.getElementById("zoomSelect"),
    toggleGrid: document.getElementById("toggleGrid"),
    toggleBounds: document.getElementById("toggleBounds"),
    toggleSnap: document.getElementById("toggleSnap"),
    simAutoLoop: document.getElementById("simAutoLoop"),
  };
  const ctx = els.canvas.getContext("2d");

  function toast(msg, isError = false) {
    els.statusToast.textContent = msg;
    els.statusToast.style.color = isError ? "#ff2e43" : "#2ee59d";
  }

  function deepClone(obj) {
    return JSON.parse(JSON.stringify(obj));
  }

  async function apiGet(url) {
    const res = await fetch(url);
    if (!res.ok) throw new Error(`HTTP ${res.status}`);
    return res.json();
  }

  async function apiPostJson(url, payload) {
    const res = await fetch(url, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload),
    });
    const data = await res.json();
    if (!res.ok) throw new Error(data.error || `HTTP ${res.status}`);
    return data;
  }

  function scheduleRefreshTextureAndCode(immediate = false) {
    if (state.textureTimer) clearTimeout(state.textureTimer);
    state.textureTimer = setTimeout(async () => {
      await Promise.all([refreshBaseTexture(), refreshCodegen()]);
    }, immediate ? 0 : 90);
  }

  async function refreshBaseTexture() {
    if (!state.current) return;
    try {
      const res = await fetch("/api/preview-texture", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(state.current),
      });
      if (!res.ok) return;
      const blob = await res.blob();
      const url = URL.createObjectURL(blob);
      const img = new Image();
      img.onload = () => {
        if (state.baseImage && state.baseImage._blobUrl) {
          URL.revokeObjectURL(state.baseImage._blobUrl);
        }
        img._blobUrl = url;
        state.baseImage = img;
      };
      img.src = url;
    } catch (err) {
      toast(`底图渲染失败: ${err.message}`, true);
    }
  }

  async function refreshCodegen() {
    if (!state.current) return;
    try {
      const data = await apiPostJson("/api/codegen", state.current);
      state.codeCache = data;
      renderCodeTab();
    } catch (err) {
      toast(`代码生成失败: ${err.message}`, true);
    }
  }

  function renderCodeTab() {
    if (!state.current) return;
    if (state.activeCodeTab === "blueprint_json") {
      els.codePreview.textContent = JSON.stringify(state.current, null, 2);
    } else {
      els.codePreview.textContent = state.codeCache[state.activeCodeTab] || "// Generating...";
    }
  }

  function syncCanvasSize() {
    if (!state.current) return;
    const w = state.current.meta.width || 210;
    const h = state.current.meta.height || 184;
    els.canvas.width = w;
    els.canvas.height = h;
    els.canvas.style.width = `${w * state.zoom}px`;
    els.canvas.style.height = `${h * state.zoom}px`;
    ctx.imageSmoothingEnabled = false;
    els.stageDimInfo.textContent = `${w}×${h} px`;

    const presetKey = `${w}x${h}`;
    els.sizePresetSelect.value = presetKey === "210x184" || presetKey === "176x166" ? presetKey : "custom";
  }

  function renderMachineList() {
    els.machineList.innerHTML = "";
    for (const bp of state.blueprints) {
      const div = document.createElement("div");
      const active = state.current && bp.meta.id === state.current.meta.id;
      div.className = `machine-item${active ? " active" : ""}`;
      const themeId = bp.meta.theme || "e1_industrial";
      const eraCls = themeId.startsWith("e1") ? "era-e1" : themeId.startsWith("e2") ? "era-e2" : "era-other";
      const eraShort = themeId.slice(0, 2).toUpperCase();
      div.innerHTML = `
        <div>
          <div class="m-name">${bp.meta.name_zh || bp.meta.id}</div>
          <div class="m-id">${bp.meta.id}</div>
        </div>
        <span class="era-dot ${eraCls}">${eraShort}</span>
      `;
      div.onclick = () => selectMachine(bp.meta.id);
      els.machineList.appendChild(div);
    }
  }

  function renderLayerList() {
    els.layerList.innerHTML = "";
    const widgets = state.current?.widgets || [];
    els.widgetCountTag.textContent = `${widgets.length}`;
    for (const wg of widgets) {
      const div = document.createElement("div");
      div.className = `layer-item${wg.id === state.selectedWidgetId ? " active" : ""}`;
      div.innerHTML = `<span>${wg.id}</span><span class="layer-type">${wg.type} (${wg.x},${wg.y})</span>`;
      div.onclick = () => {
        state.selectedWidgetId = wg.id;
        renderLayerList();
        renderWidgetPropForm();
      };
      els.layerList.appendChild(div);
    }
  }

  function syncMetaAndMotionForms() {
    const bp = state.current;
    if (!bp) return;
    const m = bp.meta;
    els.stageEraBadge.textContent = m.era_badge || m.theme;
    els.stageMachineTitle.textContent = `${m.name_zh || m.id} (${m.code || m.id.toUpperCase()})`;

    document.getElementById("meta_theme").value = m.theme || "e1_industrial";
    document.getElementById("meta_id").value = m.id || "";
    document.getElementById("meta_name_zh").value = m.name_zh || "";
    document.getElementById("meta_code").value = m.code || "";
    document.getElementById("meta_era_badge").value = m.era_badge || "";
    document.getElementById("meta_serial").value = m.serial || "";
    document.getElementById("meta_width").value = m.width || 210;
    document.getElementById("meta_height").value = m.height || 184;

    const mot = bp.motion || {};
    document.getElementById("mot_boot_mode").value = mot.boot?.mode || "scan_reveal";
    document.getElementById("mot_boot_easing").value = mot.boot?.easing || "ease_out_expo";
    document.getElementById("mot_boot_duration").value = mot.boot?.duration_ms ?? 280;
    document.getElementById("mot_scan_speed").value = mot.ambient?.scanline_speed_px_s ?? 22;
    document.getElementById("mot_scan_alpha").value = mot.ambient?.scanline_alpha ?? 0.13;
    document.getElementById("mot_pulse_period").value = mot.flow?.pulse_period_ms ?? 1100;
    document.getElementById("mot_scan_enabled").checked = mot.ambient?.scanline_enabled !== false;
    document.getElementById("mot_lock_flash").checked = mot.boot?.bracket_lock_flash !== false;
    document.getElementById("mot_hover_reticle").checked = mot.hover?.reticle_enabled !== false;

    syncSimControls();
  }

  function syncSimControls() {
    const sim = state.current?.simulation;
    if (!sim) return;
    const setSlider = (id, pctVal, labelText) => {
      const inp = document.getElementById(`sim_${id}`);
      const lbl = document.getElementById(`val_${id}`);
      if (inp) inp.value = pctVal;
      if (lbl) lbl.textContent = labelText;
    };
    setSlider("progress", Math.round((sim.progress || 0) * 100), `${Math.round((sim.progress || 0) * 100)}%`);
    setSlider("progress_2", Math.round((sim.progress_2 || 0) * 100), `${Math.round((sim.progress_2 || 0) * 100)}%`);
    setSlider("energy", Math.round((sim.energy || 0) * 100), `${Math.round((sim.energy || 0) * 100)}%`);
    setSlider("fluid", Math.round((sim.fluid || 0) * 100), `${Math.round((sim.fluid || 0) * 100)}%`);
    setSlider("burn", Math.round((sim.burn || 0) * 100), `${Math.round((sim.burn || 0) * 100)}%`);
    setSlider("altitude_y", Math.round(sim.altitude_y || 64), `Y=${Math.round(sim.altitude_y || 64)}`);

    document.querySelectorAll("#statusPills .pill").forEach((btn) => {
      btn.classList.toggle("active", btn.dataset.status === (sim.status || "active"));
    });
  }

  function renderWidgetPropForm() {
    const form = els.widgetPropForm;
    const wg = state.current?.widgets?.find((item) => item.id === state.selectedWidgetId);
    if (!wg) {
      form.innerHTML = `<div class="empty-hint">在画布或左侧层级中点击组件以编辑坐标、样式与数据绑定。支持拖拽移动、方向键微调（Shift+方向键 4px）。</div>`;
      return;
    }

    const fields = [
      { key: "id", label: "组件 ID", type: "text", full: true },
      { key: "x", label: "X 坐标", type: "number" },
      { key: "y", label: "Y 坐标", type: "number" },
      { key: "w", label: "宽度 W", type: "number" },
      { key: "h", label: "高度 H", type: "number" },
    ];

    if (wg.type === "slot") {
      fields.push({ key: "slot_index", label: "槽位索引", type: "number" });
      fields.push({
        key: "role",
        label: "槽位角色",
        type: "select",
        options: ["input", "output", "fuel", "ore", "ingot", "fluid", "catalyst", "inventory"],
      });
    }
    if (wg.type === "progress") {
      fields.push({
        key: "style",
        label: "工艺动效形态",
        type: "select",
        full: true,
        options: ["chevron_arrow", "crusher_jaws", "press_piston", "gear_mesh", "coil_wind", "furnace_heat", "alloy_merge"],
      });
      fields.push({ key: "bind", label: "绑定字段", type: "select", options: ["progress", "progress_2", "burn", "fluid"] });
    }
    if (wg.type === "waveform") {
      fields.push({ key: "mode", label: "波形形态", type: "select", options: ["electric", "mechanical", "wind"] });
      fields.push({ key: "bind", label: "绑定字段", type: "select", options: ["progress", "burn", "fluid", "altitude_y"] });
    }
    if (wg.type === "energy_bar" || wg.type === "fluid_tank") {
      fields.push({ key: "bind", label: "绑定字段", type: "select", options: ["energy", "fluid", "progress"] });
    }
    if (wg.type === "panel" || wg.type === "divider_band") {
      fields.push({ key: "label", label: "铭牌文字", type: "text", full: true });
    }
    if (wg.type === "telemetry_text") {
      fields.push({ key: "format", label: "遥测模板", type: "text", full: true });
      fields.push({ key: "align", label: "对齐", type: "select", options: ["left", "center", "right"] });
      fields.push({ key: "tone", label: "色阶", type: "select", options: ["primary", "accent", "muted", "warn"] });
    }

    form.innerHTML = "";
    for (const f of fields) {
      const wrap = document.createElement("label");
      if (f.full) wrap.className = "full";
      wrap.textContent = f.label;
      let ctrl;
      if (f.type === "select") {
        ctrl = document.createElement("select");
        for (const opt of f.options) {
          const o = document.createElement("option");
          o.value = opt;
          o.textContent = opt;
          ctrl.appendChild(o);
        }
        ctrl.value = wg[f.key] ?? f.options[0];
      } else {
        ctrl = document.createElement("input");
        ctrl.type = f.type;
        ctrl.value = wg[f.key] ?? "";
      }
      ctrl.oninput = () => {
        const val = f.type === "number" ? parseInt(ctrl.value || "0", 10) : ctrl.value;
        if (f.key === "id" && val) {
          state.selectedWidgetId = val;
        }
        wg[f.key] = val;
        renderLayerList();
        scheduleRefreshTextureAndCode();
      };
      wrap.appendChild(ctrl);
      form.appendChild(wrap);
    }
  }

  function selectMachine(machineId) {
    const found = state.blueprints.find((b) => b.meta.id === machineId);
    if (!found) return;
    state.current = found;
    state.selectedWidgetId = null;
    state.bootStartMs = performance.now();
    renderMachineList();
    renderLayerList();
    syncCanvasSize();
    syncMetaAndMotionForms();
    renderWidgetPropForm();
    scheduleRefreshTextureAndCode(true);
    toast(`已载入 ${found.meta.name_zh || machineId}`);
  }

  function addWidget(spec) {
    if (!state.current) return;
    const [type, role] = spec.split(":");
    const uid = `${type}_${(state.current.widgets.length + 1)}`;
    const base = { id: uid, type, x: 76, y: 44, w: 18, h: 18 };
    if (type === "slot") {
      const slotCount = state.current.widgets.filter((w) => w.type === "slot").length;
      Object.assign(base, { role: role || "input", slot_index: slotCount, w: 18, h: 18 });
    } else if (type === "energy_bar") {
      Object.assign(base, { x: 170, y: 36, w: 14, h: 42, bind: "energy" });
    } else if (type === "fluid_tank") {
      Object.assign(base, { x: 22, y: 36, w: 16, h: 42, bind: "fluid" });
    } else if (type === "progress") {
      Object.assign(base, { x: 64, y: 46, w: 48, h: 16, style: "chevron_arrow", bind: "progress" });
    } else if (type === "waveform") {
      Object.assign(base, { x: 56, y: 58, w: 60, h: 20, mode: "electric", bind: "progress" });
    } else if (type === "panel") {
      Object.assign(base, { x: 20, y: 30, w: 80, h: 50, chamfer: 3, brackets: true, label: "MODULE" });
    } else if (type === "hazard_strip") {
      Object.assign(base, { x: 20, y: 78, w: 80, h: 5, period: 6, stripe_w: 3 });
    } else if (type === "telemetry_text") {
      Object.assign(base, { x: 50, y: 72, w: 60, h: 8, format: "PROG {progress_pct}%", align: "left", tone: "accent" });
    } else if (type === "status_beacon") {
      Object.assign(base, { x: 174, y: 7, w: 22, h: 9, bind: "status" });
    }
    state.current.widgets.push(base);
    state.selectedWidgetId = uid;
    renderLayerList();
    renderWidgetPropForm();
    scheduleRefreshTextureAndCode(true);
    toast(`已添加组件 ${uid}`);
  }

  function hitTestWidget(px, py) {
    const widgets = state.current?.widgets || [];
    // Prefer interactive/foreground widgets over background panels
    const priority = { slot: 10, progress: 9, energy_bar: 9, fluid_tank: 9, status_beacon: 8, waveform: 8, telemetry_text: 7, hazard_strip: 6, divider_band: 5, player_inventory: 4, panel: 2, conduit: 1 };
    const hits = widgets.filter((wg) => px >= wg.x && px <= wg.x + wg.w && py >= wg.y && py <= wg.y + wg.h);
    hits.sort((a, b) => (priority[b.type] || 3) - (priority[a.type] || 3));
    return hits[0] || null;
  }

  function canvasPointFromEvent(e) {
    const rect = els.canvas.getBoundingClientRect();
    const px = Math.floor((e.clientX - rect.left) / state.zoom);
    const py = Math.floor((e.clientY - rect.top) / state.zoom);
    return { px, py };
  }

  function bindEvents() {
    els.zoomSelect.onchange = () => {
      state.zoom = parseInt(els.zoomSelect.value, 10);
      syncCanvasSize();
    };
    els.toggleGrid.onchange = () => { state.showGrid = els.toggleGrid.checked; };
    els.toggleBounds.onchange = () => { state.showBounds = els.toggleBounds.checked; };
    els.toggleSnap.onchange = () => { state.snap2px = els.toggleSnap.checked; };
    els.simAutoLoop.onchange = () => { state.simAutoLoop = els.simAutoLoop.checked; };

    function moveWidgetBy(wg, dx, dy) {
      const maxX = (state.current.meta.width || 210) - wg.w - 2;
      const maxY = (state.current.meta.height || 184) - wg.h - 2;
      const targetX = Math.max(2, Math.min(maxX, wg.x + dx));
      const targetY = Math.max(2, Math.min(maxY, wg.y + dy));
      const adx = targetX - wg.x;
      const ady = targetY - wg.y;
      wg.x = targetX;
      wg.y = targetY;
      if (wg.type === "conduit" && Array.isArray(wg.points) && (adx !== 0 || ady !== 0)) {
        wg.points = wg.points.map((pt) => [pt[0] + adx, pt[1] + ady]);
      }
    }

    els.sizePresetSelect.onchange = () => {
      if (!state.current) return;
      const v = els.sizePresetSelect.value;
      if (v === "210x184") {
        state.current.meta.width = 210;
        state.current.meta.height = 184;
        const inv = state.current.widgets.find((w) => w.type === "player_inventory");
        if (inv) { inv.x = 24; inv.y = 104; }
        const div = state.current.widgets.find((w) => w.type === "divider_band");
        if (div) { div.x = 12; div.y = 93; div.w = 186; }
      } else if (v === "176x166") {
        state.current.meta.width = 176;
        state.current.meta.height = 166;
        const inv = state.current.widgets.find((w) => w.type === "player_inventory");
        if (inv) { inv.x = 7; inv.y = 83; }
        const div = state.current.widgets.find((w) => w.type === "divider_band");
        if (div) { div.x = 7; div.y = 73; div.w = 162; }
      }
      const cw = state.current.meta.width || 210;
      const ch = state.current.meta.height || 184;
      for (const wg of state.current.widgets || []) {
        if (wg.type === "status_beacon") {
          wg.x = Math.max(6, cw - wg.w - 12);
          wg.y = 7;
          continue;
        }
        if (wg.type === "player_inventory" || wg.type === "divider_band") {
          continue;
        }
        const maxX = Math.max(6, cw - wg.w - 6);
        const maxY = Math.max(6, ch - wg.h - 6);
        const clampedX = Math.max(6, Math.min(maxX, wg.x));
        const clampedY = Math.max(6, Math.min(maxY, wg.y));
        const dx = clampedX - wg.x;
        const dy = clampedY - wg.y;
        wg.x = clampedX;
        wg.y = clampedY;
        if (wg.type === "conduit" && Array.isArray(wg.points) && (dx !== 0 || dy !== 0)) {
          wg.points = wg.points.map((pt) => [pt[0] + dx, pt[1] + dy]);
        }
      }
      renderLayerList();
      renderWidgetPropForm();
      syncCanvasSize();
      syncMetaAndMotionForms();
      scheduleRefreshTextureAndCode(true);
    };

    document.getElementById("btnReplayBoot").onclick = () => {
      state.bootStartMs = performance.now();
      toast("已触发开机自检动画");
    };

    document.getElementById("btnNewMachine").onclick = () => {
      const id = prompt("请输入新机器 ID（全小写+下划线，例如 centrifuge_mk1）:", "custom_machine_mk1");
      if (!id) return;
      const cleanId = id.trim().toLowerCase();
      if (!/^[a-z0-9_]{2,48}$/.test(cleanId)) {
        toast("ID 格式不合法：请使用小写字母/数字/下划线", true);
        return;
      }
      const template = deepClone(state.blueprints[0]);
      template.meta.id = cleanId;
      template.meta.name_zh = cleanId;
      template.meta.code = cleanId.toUpperCase().slice(0, 12);
      state.blueprints.push(template);
      selectMachine(cleanId);
    };

    document.getElementById("btnSave").onclick = async () => {
      if (!state.current) return;
      try {
        const res = await apiPostJson("/api/save", state.current);
        toast(`已保存蓝图 ${res.id}.json`);
      } catch (err) {
        toast(`保存失败: ${err.message}`, true);
      }
    };

    document.getElementById("btnExportOne").onclick = async () => {
      if (!state.current) return;
      try {
        const res = await apiPostJson("/api/export-one", state.current);
        toast(`已导出 ${res.result.machine_id}（PNG + JSON + Java）`);
      } catch (err) {
        toast(`导出失败: ${err.message}`, true);
      }
    };

    document.getElementById("btnExportAll").onclick = async () => {
      try {
        toast("正在批量生成全部素材与代码...");
        const res = await apiPostJson("/api/export-all", {});
        toast(`批量完成：${res.summary.count} 台机器素材 + 图集 + Java 动效库 -> output/`);
      } catch (err) {
        toast(`批量导出失败: ${err.message}`, true);
      }
    };

    document.getElementById("btnCopyCode").onclick = async () => {
      await navigator.clipboard.writeText(els.codePreview.textContent || "");
      toast("代码已复制到剪贴板");
    };

    document.querySelectorAll("#widgetPalette .pal-btn").forEach((btn) => {
      btn.onclick = () => addWidget(btn.dataset.add);
    });

    document.querySelectorAll(".drawer-tabs .tab-btn").forEach((btn) => {
      btn.onclick = () => {
        document.querySelectorAll(".drawer-tabs .tab-btn").forEach((b) => b.classList.remove("active"));
        btn.classList.add("active");
        state.activeCodeTab = btn.dataset.codetab;
        renderCodeTab();
      };
    });

    document.querySelectorAll(".right-tabs .rtab-btn").forEach((btn) => {
      btn.onclick = () => {
        document.querySelectorAll(".right-tabs .rtab-btn").forEach((b) => b.classList.remove("active"));
        document.querySelectorAll(".rtab-pane").forEach((p) => p.classList.remove("active"));
        btn.classList.add("active");
        document.getElementById(`rtab-${btn.dataset.rtab}`).classList.add("active");
      };
    });

    // Status pills
    document.querySelectorAll("#statusPills .pill").forEach((btn) => {
      btn.onclick = () => {
        if (!state.current) return;
        state.current.simulation.status = btn.dataset.status;
        syncSimControls();
      };
    });

    // Simulation sliders
    ["progress", "progress_2", "energy", "fluid", "burn", "altitude_y"].forEach((key) => {
      const inp = document.getElementById(`sim_${key}`);
      inp.oninput = () => {
        if (!state.current) return;
        state.simAutoLoop = false;
        els.simAutoLoop.checked = false;
        const v = Number(inp.value);
        state.current.simulation[key] = key === "altitude_y" ? v : v / 100;
        syncSimControls();
      };
    });

    // Motion controls
    const bindMotion = (id, fn) => {
      document.getElementById(id).oninput = (e) => {
        if (!state.current) return;
        fn(e.target);
        scheduleRefreshTextureAndCode();
      };
    };
    bindMotion("mot_boot_mode", (el) => { state.current.motion.boot.mode = el.value; state.bootStartMs = performance.now(); });
    bindMotion("mot_boot_easing", (el) => { state.current.motion.boot.easing = el.value; state.bootStartMs = performance.now(); });
    bindMotion("mot_boot_duration", (el) => { state.current.motion.boot.duration_ms = parseInt(el.value || "0", 10); });
    bindMotion("mot_scan_speed", (el) => { state.current.motion.ambient.scanline_speed_px_s = parseFloat(el.value || "0"); });
    bindMotion("mot_scan_alpha", (el) => { state.current.motion.ambient.scanline_alpha = parseFloat(el.value || "0"); });
    bindMotion("mot_pulse_period", (el) => { state.current.motion.flow.pulse_period_ms = parseInt(el.value || "500", 10); });
    bindMotion("mot_scan_enabled", (el) => { state.current.motion.ambient.scanline_enabled = el.checked; });
    bindMotion("mot_lock_flash", (el) => { state.current.motion.boot.bracket_lock_flash = el.checked; });
    bindMotion("mot_hover_reticle", (el) => { state.current.motion.hover.reticle_enabled = el.checked; });

    // Meta controls
    const bindMeta = (id, key, isNum = false) => {
      document.getElementById(id).oninput = (e) => {
        if (!state.current) return;
        state.current.meta[key] = isNum ? parseInt(e.target.value || "180", 10) : e.target.value;
        if (key === "theme") {
          const th = state.themes[e.target.value];
          if (th) {
            state.current.meta.era_badge = th.era_badge;
            document.getElementById("meta_era_badge").value = th.era_badge;
          }
        }
        syncCanvasSize();
        renderMachineList();
        els.stageEraBadge.textContent = state.current.meta.era_badge;
        els.stageMachineTitle.textContent = `${state.current.meta.name_zh} (${state.current.meta.code})`;
        scheduleRefreshTextureAndCode();
      };
    };
    bindMeta("meta_theme", "theme");
    bindMeta("meta_id", "id");
    bindMeta("meta_name_zh", "name_zh");
    bindMeta("meta_code", "code");
    bindMeta("meta_era_badge", "era_badge");
    bindMeta("meta_serial", "serial");
    bindMeta("meta_width", "width", true);
    bindMeta("meta_height", "height", true);

    document.getElementById("btnDupWidget").onclick = () => {
      const wg = state.current?.widgets?.find((w) => w.id === state.selectedWidgetId);
      if (!wg) return;
      const copy = deepClone(wg);
      copy.id = `${wg.id}_copy`;
      copy.x += 10;
      copy.y += 10;
      state.current.widgets.push(copy);
      state.selectedWidgetId = copy.id;
      renderLayerList();
      renderWidgetPropForm();
      scheduleRefreshTextureAndCode(true);
    };

    document.getElementById("btnDelWidget").onclick = () => {
      if (!state.current || !state.selectedWidgetId) return;
      state.current.widgets = state.current.widgets.filter((w) => w.id !== state.selectedWidgetId);
      state.selectedWidgetId = null;
      renderLayerList();
      renderWidgetPropForm();
      scheduleRefreshTextureAndCode(true);
    };

    // Canvas mouse drag & hover
    els.canvas.addEventListener("mousedown", (e) => {
      const { px, py } = canvasPointFromEvent(e);
      const hit = hitTestWidget(px, py);
      if (hit) {
        state.selectedWidgetId = hit.id;
        state.drag = { widget: hit, offsetX: px - hit.x, offsetY: py - hit.y };
        renderLayerList();
        renderWidgetPropForm();
      } else {
        state.selectedWidgetId = null;
        renderLayerList();
        renderWidgetPropForm();
      }
    });

    window.addEventListener("mousemove", (e) => {
      const { px, py } = canvasPointFromEvent(e);
      if (px >= 0 && py >= 0 && state.current && px <= state.current.meta.width && py <= state.current.meta.height) {
        els.cursorCoord.textContent = `X: ${px}  Y: ${py}`;
        state.hoveredWidget = hitTestWidget(px, py);
      } else {
        state.hoveredWidget = null;
      }

      if (state.drag) {
        let nx = px - state.drag.offsetX;
        let ny = py - state.drag.offsetY;
        if (state.snap2px) {
          nx = Math.round(nx / 2) * 2;
          ny = Math.round(ny / 2) * 2;
        }
        const wg = state.drag.widget;
        moveWidgetBy(wg, nx - wg.x, ny - wg.y);
        renderWidgetPropForm();
        renderLayerList();
        scheduleRefreshTextureAndCode();
      }
    });

    window.addEventListener("mouseup", () => {
      if (state.drag) {
        state.drag = null;
        scheduleRefreshTextureAndCode(true);
      }
    });

    // Keyboard nudge & delete
    window.addEventListener("keydown", (e) => {
      if (["INPUT", "SELECT", "TEXTAREA"].includes(document.activeElement?.tagName)) return;
      const wg = state.current?.widgets?.find((w) => w.id === state.selectedWidgetId);
      if (!wg) return;
      const step = e.shiftKey ? 4 : 1;
      let changed = false;
      if (e.key === "ArrowLeft") { moveWidgetBy(wg, -step, 0); changed = true; }
      if (e.key === "ArrowRight") { moveWidgetBy(wg, step, 0); changed = true; }
      if (e.key === "ArrowUp") { moveWidgetBy(wg, 0, -step); changed = true; }
      if (e.key === "ArrowDown") { moveWidgetBy(wg, 0, step); changed = true; }
      if (e.key === "Delete") {
        state.current.widgets = state.current.widgets.filter((w) => w.id !== wg.id);
        state.selectedWidgetId = null;
        changed = true;
      }
      if (changed) {
        e.preventDefault();
        renderLayerList();
        renderWidgetPropForm();
        scheduleRefreshTextureAndCode();
      }
    });
  }

  function startAnimationLoop() {
    let lastTs = performance.now();
    function tick(now) {
      const dt = (now - lastTs) / 1000;
      lastTs = now;

      if (state.current) {
        if (state.simAutoLoop && state.current.simulation.status === "active") {
          const sim = state.current.simulation;
          sim.progress = (sim.progress + dt * 0.28) % 1;
          sim.progress_2 = (sim.progress_2 + dt * 0.21) % 1;
          sim.burn = 0.25 + 0.75 * (0.5 + 0.5 * Math.sin(now / 1600));
          sim.energy = 0.22 + 0.72 * (0.5 + 0.5 * Math.sin(now / 2600));
          sim.fluid = 0.25 + 0.68 * (0.5 + 0.5 * Math.cos(now / 2200));
          syncSimControls();
        }

        const theme = state.themes[state.current.meta.theme] || Object.values(state.themes)[0];
        if (theme) {
          window.UegMotionRuntime.renderFrame({
            ctx,
            baseImage: state.baseImage,
            blueprint: state.current,
            theme,
            sim: state.current.simulation,
            bootStartMs: state.bootStartMs,
            nowMs: now,
            hoveredWidget: state.hoveredWidget,
            selectedId: state.selectedWidgetId,
            showGrid: state.showGrid,
            showBounds: state.showBounds,
          });
        }
      }
      requestAnimationFrame(tick);
    }
    requestAnimationFrame(tick);
  }

  async function init() {
    const cfg = await apiGet("/api/config");
    state.themes = cfg.themes;
    state.bootModes = cfg.boot_modes;
    state.easingCurves = cfg.easing_curves;
    state.blueprints = cfg.blueprints;

    // Populate dropdowns
    const themeSel = document.getElementById("meta_theme");
    Object.values(state.themes).forEach((t) => {
      const o = document.createElement("option");
      o.value = t.id;
      o.textContent = t.name;
      themeSel.appendChild(o);
    });

    const bootSel = document.getElementById("mot_boot_mode");
    Object.entries(state.bootModes).forEach(([k, v]) => {
      const o = document.createElement("option");
      o.value = k;
      o.textContent = `${v.label} (${k})`;
      bootSel.appendChild(o);
    });

    const easeSel = document.getElementById("mot_boot_easing");
    Object.entries(state.easingCurves).forEach(([k, desc]) => {
      const o = document.createElement("option");
      o.value = k;
      o.textContent = `${k}`;
      o.title = desc;
      easeSel.appendChild(o);
    });

    bindEvents();
    if (state.blueprints.length > 0) {
      selectMachine(state.blueprints[0].meta.id);
    }
    startAnimationLoop();
  }

  init().catch((err) => {
    toast(`初始化失败: ${err.message}`, true);
  });
})();
