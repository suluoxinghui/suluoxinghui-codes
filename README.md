# 湮灭之剑 / Annihilation Sword（annihilation）

Minecraft **1.21.1** 的 Fabric 模组，由同工作区的 1.16.5 工程
（`fabric/annihilation-sword-1.16.5`）整体移植而来。

包含：

- **物品 121 个**：金属锭 / 合金锭 16、金属粒 16、矿粉 24、板材 17、齿轮 17、线圈 17、
  湮灭物质链材料 5、护甲 4、工具 3（锻造锤 / 锉刀 / 钳子）；
- **方块 28 个**：矿物 10、金属块 / 合金块 16、湮灭物质块 1、粉碎机 1，全部带 BlockItem；
- **创造模式标签页 4 个**：材料、装备、工具、机器；
- **合成表 125 个**：锭 ↔ 粒、锭 ↔ 块、锻造锤敲板、齿轮、线圈；
- **矿物世界生成 10 种**：数据驱动（configured_feature / placed_feature），
  Y 范围与簇数沿用 1.16.5 设计；
- **锻造锤耐久机制**：合成时按次扣耐久（Mixin 注入 `CraftingResultSlot#onTakeItem`）；
- 战利品表、挖掘标签（`mineable/pickaxe`、`needs_*_tool`）、中英文语言、方块模型与贴图。

## 环境要求

| 项目 | 版本 |
| --- | --- |
| Minecraft | 1.21.1 |
| Fabric Loader | 0.20.1 |
| Fabric API | 0.116.18+1.21.1 |
| Yarn 映射 | 1.21.1+build.3 |
| Fabric Loom | 1.19.6 |
| Gradle | 9.8.2（wrapper 自动下载） |
| 跑 Gradle 的 JDK | **Java 25**（Loom 1.19 强制要求） |
| 产物字节码 | Java 21（`options.release = 21`） |

工程本身不再写死 JDK 路径：本机可通过 `JAVA_HOME`，或在用户级
`%USERPROFILE%\.gradle\gradle.properties` 里配置 `org.gradle.java.home`；
CI 由 `.github/workflows/build.yml` 的 `actions/setup-java` 提供 JDK 25。

## 国内镜像

已按 Fabric 官方 Wiki 的写法配置（见 `gradle.properties` 与 `settings.gradle`）：

| 内容 | 镜像 |
| --- | --- |
| Fabric 仓库（Loom / Loader / Yarn / Fabric API） | Hanbings 代理 `https://repository.hanbings.io/proxy/` |
| Gradle 插件与 Maven Central 依赖 | 阿里云 `https://maven.aliyun.com/repository/gradle-plugin`、`.../public` |
| Minecraft 库 `com.mojang:*` | 保持官方 `libraries.minecraft.net`（USTC/BMCLAPI 缺这些包） |
| Gradle 发行版 | 仍为官方地址（本机已缓存） |

不需要镜像时：注释 `gradle.properties` 里的 `loom_fabric_repository`，
以及 `settings.gradle` 中 `Hanbings` 和两个阿里云 `maven {}` 块，即恢复官方源。

另外：Loom 1.19.6 的 `remapJar` 与 Gradle configuration cache 不兼容，
`org.gradle.configuration-cache` 已关闭。

## IDEA 提示

IDEA 自带构建器无法解析 `filesMatching + expand` 形式的资源过滤，会报
“Cannot resolve resource filtering of MatchingCopyAction”。本工程已改为在
`processResources` 结束时按 UTF-8 手动替换 `${version}`，版本号仍然只来自
`gradle.properties`；同时 `.idea/gradle.xml` 已开启 `delegatedBuild`，
编译 / 运行 / 资源处理都交给 Gradle。IDE 里执行一次
**File → Reload Gradle Project** 即可。

## 常用命令

```powershell
.\gradlew.bat build        # 打包，产物在 build/libs/annihilation-1.0.0.jar
.\gradlew.bat runClient    # 启动开发环境客户端
.\gradlew.bat runServer    # 启动开发环境服务端
.\gradlew.bat runDatagen   # 重新生成配方 / 战利品 / 标签 / 模型 / 语言
.\gradlew.bat genSources   # 反编译 Minecraft 源码，方便看实现
```

## 数据生成（datagen）

入口：`com.annihilation.datagen.AnnihilationDataGenerator`（`fabric-datagen`）。
运行 `runDatagen` 后生成到 **`src/main/generated`**，Loom 会自动把它加入主资源集。

| Provider | 产出 |
| --- | --- |
| `ModBlockTagsProvider` | `mineable/pickaxe` 与 `needs_stone/iron/diamond_tool` |
| `ModItemTagsProvider` | 预留，当前不产出（构件不互通，不使用共享标签） |
| `ModLootTableProvider` | 28 个方块战利品表 |
| `ModModelsProvider` | 28 个 blockstate + 28 个方块模型 + 149 个物品模型 |
| `ModRecipesProvider` | 125 个配方 + 对应 125 个配方进度 |
| `ModENUSLanProvider` / `ModZHCNLanProvider` | `en_us` / `zh_cn` 各 132 个键 |

`ModRecipesProvider` 的 125 个配方构成：

- 16 种金属的「9 锭 ↔ 1 块、1 锭 ↔ 9 粒」：64 个；
- 湮灭物质链：2 个；
- 锻造锤敲板：**只有 8 种软金属**（铜/铁/金/锡/银/铝/铅/锂），8 个；
- 锻造锤本身：3 铁锭 + 2 木棍，1 个；
- 熔炉：9 种矿石 → 1 个对应金属锭、18 种金属粉 → 1 个对应金属锭（1:1；铀无对应锭），共 27 个。

> 齿轮的「1 锭 → 2 齿轮」配方暂时不生成（`ModRecipesProvider` 里保留了表格，
> 取消注释即可恢复）。机器配方不使用共享标签：齿轮、线圈等各类构件之间互不通用，配方会写具体物品。
> 按大纲 §4.1，钢/镍/铬/钨和 6 种合金板必须用**金属压板机**，不能用锻造锤。
> 压板机尚未实现，所以这些硬板目前**没有工作台配方**，等机器做好后由机器配方提供。

**注意**：不要把 `outputDirectory` 指到 `src/main/resources`。datagen 的缓存清理会把
输出目录里“不是本次生成”的文件（贴图、图标、worldgen 等）删掉。手写资源与生成资源分开：

- `src/main/resources`：贴图、图标、`fabric.mod.json`、Mixin 配置、世界生成 JSON；
- `src/main/generated`：配方、战利品表、标签、模型、blockstate、语言（不要手改）。

## 目录结构

```
src/main/java/com/annihilation/
├── Annihilation.java                 入口：按顺序调用四个注册入口
├── datagen/                          7 个数据生成 provider + datagen 入口
├── item/CraftingToolItem.java        锻造锤（每次合成扣 damagePerUse 耐久）
├── mixin/
│   ├── ExampleMixin.java             示例 Mixin（服务端加载世界时打印日志）
│   └── CraftingResultSlotMixin.java  合成工具耐久消耗
├── registry/
│   ├── ModItems.java                 121 个物品 + 创造标签页顺序
│   ├── ModBlocks.java                27 个方块与 BlockItem（机器在 ModMachines）
│   ├── ModItemGroups.java            3 个创造模式标签页
│   └── ModArmorMaterials.java        护甲材料（1.21 的独立注册项）
└── world/ModOreFeatures.java         把 placed_feature 注入主世界生物群系

src/main/resources/                   手写资源
├── fabric.mod.json
├── annihilation.mixins.json
├── assets/annihilation/textures/     方块 / 物品贴图与动画
├── assets/annihilation/icon.png
└── data/annihilation/worldgen/       10 个 configured_feature + 10 个 placed_feature

src/main/generated/                   datagen 产物（不要手改）
├── assets/annihilation/
│   ├── blockstates/                  27 个
│   ├── models/block|item/            27 + 129 个
│   └── lang/                         en_us / zh_cn
└── data/
    ├── annihilation/recipe/          125 个配方
    ├── annihilation/advancement/     125 个配方进度
    ├── annihilation/loot_table/      27 个战利品表
    └── minecraft/tags/block/         mineable / needs_*_tool
```

## 从 1.16.5 到 1.21.1 的主要改动

| 主题 | 1.16.5 | 1.21.1 |
| --- | --- | --- |
| 物品栏分组 | `Item.Settings.group(...)` | `FabricItemGroup` + `ItemGroupEvents.modifyEntriesEvent` |
| 注册表 | `Registry.ITEM` / `Registry.BLOCK` | `Registries.ITEM` / `Registries.BLOCK` |
| 标识符 | `new Identifier(...)` | `Identifier.of(...)` |
| 护甲材料 | 枚举实现 `ArmorMaterial` 接口 | record + `Registries.ARMOR_MATERIAL` 注册，`ArmorItem` 用 `RegistryEntry` 引用 |
| 护甲耐久 | `getDurability()` 返回 base×0 | `ArmorItem.Type.getMaxDamage(0)`，仍为不可破坏 |
| 方块设置 | `AbstractBlock.Settings.of(Material.STONE)` | `AbstractBlock.Settings.create()` |
| 合成表格式 | `result.item` | `result.id`（1.20.5 起），ingredient 仍为 `{"item": ...}` |
| 数据包目录 | `loot_tables` / `recipes` / `tags/blocks` | `loot_table` / `recipe` / `tags/block` |
| 世界生成 | 代码拼 `ConfiguredFeature` + `Decorator` | 数据驱动 JSON + `BiomeModifications.addFeature` |
| Mixin | `onTakeItem` 返回 `ItemStack` | `onTakeItem` 返回 `void`（`CallbackInfo`），配方查询用 `CraftingRecipeInput` |

完整对照与逐文件说明见 [docs/port-1.21.1.md](docs/port-1.21.1.md)。

## 已知缺口（沿用 1.16.5 源工程）

源工程本身缺以下贴图，移植时只补齐了齿轮；其余保持原状：

- `mass_clump.png`（物质团）、`antimatter_clump.png`（反物质团）；
- 4 件护甲的物品图标：`annihilation_{helmet,chestplate,leggings,boots}.png`；
- 护甲穿戴模型：`textures/models/armor/annihilation_ingot_layer_{1,2}.png`。

缺少这些文件时，对应物品在游戏里显示紫黑格，护甲穿戴时也是缺失贴图；
补齐文件即可，无需改代码。

`docs/` 下的设计文档已统一更新到 **v1.9**（科技线、id 总表、施工清单），
设计数值不变，只补了 1.21.1 工程状态与缺口标注；索引见
[docs/README.md](docs/README.md)。本次移植没有新增机器 / 管道 / 流体等系统。

## 世界生成现状

10 种矿物全部接入数据驱动世界生成，并按 1.21.1 的世界高度（-64~320）重排：

- 铜 -16~112、锡 -16~96、铝 0~112；
- 银 -48~32、铅 -48~24、锂 -48~24、镍 -48~8、铬 -56~-8、铀 -64~-24；
- 钨 -64~-40。

簇/区块在 1.16.5 基础上全部翻倍（铜 12、锡/铝 8、铅 6、其余 4、钨 2）。
`configured_feature` 同时匹配石头与深板岩，因此负 Y 区域也会生成；
深板岩里目前仍是同一个矿石方块，没有独立的 `deepslate_*_ore` 变种。
服务端实测铜的生成量约为旧方案 2 倍，钨矿在 `size = 4` 时正常生成。

## 命名约定

| 项目 | 值 |
| --- | --- |
| mod id | `annihilation` |
| 显示名 | `Annihilation Sword` |
| Java 包 | `com.annihilation` |
| 物品 id | `annihilation:<name>`，方块与其 BlockItem **同 id** |
| 语言键 | `item.annihilation.<name>` / `block.annihilation.<name>` / `itemGroup.annihilation.<materials\|combat\|tools>` |

## 许可

CC0-1.0，可自由取用。
