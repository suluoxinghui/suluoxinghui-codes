# Repository Agent Guidelines (`annihilation` — Minecraft 1.21.1 Fabric)

本仓库为 **湮灭之剑 / Annihilation Sword（`annihilation`）** Minecraft **1.21.1 Fabric** 模组（Yarn 映射，`teamreborn:energy:4.1.0`，Java 21 产物 / JDK 25 运行 Gradle）。

## 项目核心文档
- 科技线大纲：`docs/annihilation-progression.md`
- E0~E2 物品与方块 ID 表：`docs/item-ids-e0-e2.md`
- 未完成施工清单：`docs/pending-work.md`
- **UEG /《流浪地球》UI 工作台与 Codex 交付标准**：`tools/ui-workbench/HANDOFF_CODEX.md`

## UI 与前端资产开发规范（强约束）
1. **所有机器 GUI 必须遵循 UEG /《流浪地球》硬科幻 UI 体系**，以 `tools/ui-workbench/blueprints/*.json` 为唯一布局与动效定义源。
2. **禁止手改 `tools/ui-workbench/output/` 中的生成产物**；修改布局/主题/动效请改 `blueprints/*.json` 后运行：
   ```powershell
   python tools/ui-workbench/generator/build_all.py
   ```
3. **不要破坏工作台前端美学**：`tools/ui-workbench/web/` 与 `tools/ui-workbench/generator/themes.py`、`texture_gen.py` 已完成像素级校准，除非明确需要扩展组件类型，不要随意更改色票、切角与布局样式。
4. **槽位坐标零错位**：编写任何机器的 `*ScreenHandler.java` 时，直接引用生成的 `<Machine>UiSpec.java` 中的 `SLOT_*_X / Y`、`PLAYER_INV_X / Y`、`PLAYER_HOTBAR_Y` 常量（已含 MC `+1px` 物品居中偏移）。
5. **datagen 资源分离**：不要把 Fabric datagen 输出指向 `src/main/resources`；手写与 UI 贴图放 `src/main/resources`，datagen 产物保留在 `src/main/generated`。
6. **命名注意**：大纲中的 `thermal_generator`（火力发电机）在当前代码里注册名为 `furnace_generator`；接入 UI 或重构前先确认兼容策略。
