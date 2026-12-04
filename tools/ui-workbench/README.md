# UEG // 流浪地球风格 UI 制作工作台（Annihilation Mod）

面向 **Annihilation Sword（Fabric 1.21.1）** 的独立硬科幻 FUI 制作工作台，参考《流浪地球》/《流浪地球2》的 UEG 工程终端与 550W 控制台美学，集 **可视化拖拽布局、实时动效语言预览、Python 程序化像素素材生成、Minecraft 1.21.1 Java 代码生成** 于一体。

> 当前为安全隔离模式：所有构建与导出默认写入 `tools/ui-workbench/output/`，**不会自动修改模组 `src/` 下的任何现有 Java 代码**。

---

## 快速启动

### 方式 1：启动可视化工作台（推荐）
双击 `start-workbench.bat`，或在终端执行：

```powershell
cd E:\SLXHUI\suluoxinghui-codes\tools\ui-workbench
python server.py --port 8765
```

浏览器自动打开 `http://127.0.0.1:8765`：
- 左侧切换 **E1~E2 全部 11 台机器预设蓝图**，或点击 `+ 新建` 创建新机器；
- 画布支持鼠标拖拽、2px 吸附、方向键 1px / `Shift+方向键` 4px 微调、`Delete` 删除；
- 右侧可实时模拟 `progress / energy / fluid / burn / altitude_y` 及 `ACTIVE / IDLE / FULL / WARN / ALERT` 状态，并实时调整 **UEG-ML 动效语言**（开机扫描展开、中线展开、准星锁定、扫描线速度、脉冲周期）；
- 底部代码面板实时预览 `UEG-ML`、`Screen.java`、`UiSpec.java`、`UegMotion.java`、`Blueprint JSON`；
- 点击 **「导出当前」** 或 **「批量生成全部 11 台」** 一键产出全部 PNG 贴图与 Java 代码。

### 方式 2：命令行一键批量生成全部素材与代码
```powershell
python E:\SLXHUI\suluoxinghui-codes\tools\ui-workbench\generator\build_all.py
```

---

## 目录说明

- `blueprints/`：E1~E2 全部 11 台机器的声明式 JSON 蓝图（E1 4 台 + E2 7 台）。
- `generator/`：
  - `themes.py`：E1~E6 全时代色票与切角几何 Token。
  - `motion_lang.py`：UEG-ML 动效语言规范与格式化输出。
  - `texture_gen.py`：Python + Pillow 程序化像素素材生成引擎（256×256 MC GUI 底图 + `ueg_atlas.png` 公共图集 + 3× 预览图）。
  - `java_codegen.py`：MC 1.21.1 Fabric `DrawContext` 动效运行时库与每台机器的 `*UiSpec.java` / `*UegScreen.java` 代码生成器。
  - `build_all.py`：批量构建 CLI 与 11 台机器总览拼图生成。
- `web/`：可视化工作台前端（含 1:1 复现 Java 运行时数学公式的 `motion_runtime.js`）。
- `output/`：构建产物目录：
  - `output/assets/annihilation/textures/gui/`（公共图集 + 11 台机器 256×256 PNG 底图）
  - `output/assets/annihilation/ui/`（运行时 JSON 蓝图）
  - `output/java/com/annihilation/client/ui/`（通用动效引擎 4 个类 + 11 台机器 `UiSpec` / `UegScreen`）
  - `output/motion-dsl/`（每台机器可读 `.uegml` 动效声明）
  - `output/previews/`（单机 3× 高清预览图 + `contact_sheet.png` 11 台合集总览图）

---

## 后续接入到 Mod 工程（随时可做）

当你准备好把某台机器接入到 Minecraft 1.21.1 模组时，只需两步：
1. 将 `output/assets/annihilation/textures/gui/` 复制到 `src/main/resources/assets/annihilation/textures/gui/`；
2. 将 `output/java/com/annihilation/client/ui/` 复制到 `src/main/java/com/annihilation/client/ui/`，在 `ScreenHandler` 中使用 `<Machine>UiSpec.SLOT_*_X / Y` 与 `PLAYER_INV_X / Y`，并在 `AnnihilationClient` 注册 `<Machine>UegScreen` 即可。
