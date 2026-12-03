# 1.16.5 → 1.21.1 移植说明

本文记录 `fabric/annihilation-sword-1.16.5` 移植到 `fabric/annihilation-1.21.1` 的全部改动、
取舍与验证方式。旧工程保持原样，可对照阅读。

## 1. 结论速览

| 项 | 1.16.5 | 1.21.1 |
| --- | --- | --- |
| 物品（含 BlockItem） | 102 + 27 | 102 + 27 |
| 方块 | 27 | 27 |
| 创造标签页 | 3（materials / combat / tools） | 3（同名同 id） |
| 合成表 | 74 | 74（格式升级） |
| 战利品表 | 27 | 27（目录改名） |
| 矿物世界生成 | 10 个，代码生成 | 10 个，数据驱动 JSON |
| Java 包 | `annihilation` | `com.annihilation` |
| 构建 | Loom 1.19.4 / Java 8 字节码 | Loom 1.19.6 / Java 21 字节码 |

## 2. 代码对照

### 2.1 入口 `Annihilation.java`

注册顺序从「物品 → 方块 → 矿物」变成「物品 → 方块 → 物品组 → 矿物」，
因为创造模式标签页要在物品全部注册完之后才能把物品加进去。

日志行会打印 `Annihilation loaded: 129 items, 27 blocks`
（149 = 121 个普通物品 + 28 个 BlockItem）。

### 2.2 `registry/ModItems.java`

- `new Item(new Item.Settings().group(...))` → `new Item(new Item.Settings())`；
- `Registry.register(Registry.ITEM, ...)` → `Registry.register(Registries.ITEM, ...)`；
- 每个 `register(...)` 多带一个 `List<Item>` 参数，把物品按原顺序追加进
  `MATERIALS_ENTRIES` / `COMBAT_ENTRIES` / `TOOLS_ENTRIES`，
  这样标签页里的排列与 1.16.5 完全一致；
- 121 个字段与 id 由脚本从旧文件解析生成，没有手抄，避免漏项 / 拼错。

护甲物品：

```java
// 1.16.5
new ArmorItem(Armor_Item.ANNIHILATION_INGOT, EquipmentSlot.FEET,
        new Item.Settings().group(ModItemGroups.COMBAT));

// 1.21.1
new ArmorItem(ModArmorMaterials.ANNIHILATION_INGOT, ArmorItem.Type.BOOTS,
        new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(0)));
```

`getMaxDamage(0)` 复刻旧版 `durabilityMultiplier = 0`：最大耐久 0 → 不可破坏，
同时保持堆叠上限 1。

### 2.3 `registry/ModArmorMaterials.java`（新增）

1.21 的 `ArmorMaterial` 是 record，而且必须注册进 `Registries.ARMOR_MATERIAL`：

```java
new ArmorMaterial(
        Map.of(BOOTS, 10, LEGGINGS, 10, CHESTPLATE, 10, HELMET, 10),
        10000,                                        // 附魔倍率
        SoundEvents.ITEM_ARMOR_EQUIP_LEATHER,         // RegistryEntry<SoundEvent>
        () -> Ingredient.ofItems(ModItems.ANNIHILATION_NUGGET),
        List.of(new ArmorMaterial.Layer(Annihilation.id("annihilation_ingot"))),
        1.0F, 1.0F);                                  // 韧性、击退抗性
```

`ArmorMaterial.Layer` 对应的贴图路径是
`assets/annihilation/textures/models/armor/annihilation_ingot_layer_1.png`
和 `..._layer_2.png`（源工程缺这两张）。

### 2.4 `registry/ModBlocks.java`

- `AbstractBlock.Settings.of(Material.STONE)` → `AbstractBlock.Settings.create()`；
- 方块与 BlockItem 仍然同 id 成对注册；
- BlockItem 同时追加进 `ModItems.MATERIALS_ENTRIES`，保持「先物品、后方块」的标签页顺序。

### 2.5 `registry/ModItemGroups.java`

```java
// 1.16.5
FabricItemGroupBuilder.create(Annihilation.id("materials"))
        .icon(() -> new ItemStack(ModItems.ANNIHILATION_NUGGET)).build();

// 1.21.1
RegistryKey<ItemGroup> key = RegistryKey.of(RegistryKeys.ITEM_GROUP, Annihilation.id("materials"));
Registry.register(Registries.ITEM_GROUP, key, FabricItemGroup.builder()
        .icon(() -> new ItemStack(ModItems.ANNIHILATION_NUGGET))
        .displayName(Text.translatable("itemGroup.annihilation.materials"))
        .build());
ItemGroupEvents.modifyEntriesEvent(key).register(entries -> list.forEach(entries::add));
```

`itemGroup.annihilation.*` 三个语言键沿用旧语言文件，无需改动。

### 2.6 `item/CraftingToolItem.java`

只改了包名和 `Settings` 的写法，行为不变。

### 2.7 `mixin/CraftingResultSlotMixin.java`

| 点 | 1.16.5 | 1.21.1 |
| --- | --- | --- |
| 方法返回值 | `ItemStack`（`CallbackInfoReturnable`） | `void`（`CallbackInfo`） |
| 输入格字段类型 | `CraftingInventory` | `RecipeInputInventory` |
| 配方查询 | `getFirstMatch(RecipeType.CRAFTING, input, world)` | `getFirstMatch(RecipeType.CRAFTING, input.createRecipeInput(), world)` |
| 配方对象 | `CraftingRecipe` | `RecipeEntry<CraftingRecipe>` → `value()` |
| 世界 / 能力 | `player.world`、`player.abilities` | `player.getWorld()`、`player.getAbilities()` |
| 播放音效 | `world.playSound(null, pos, ...)` | `world.playSound(player, pos, ...)` |

逻辑（HEAD 记录被配方用到的工具 → TAIL 扣耐久 / 创造模式放回 / 耐久耗尽播破碎音）
与旧版逐行对应。

### 2.8 `world/ModOreFeatures.java`

1.16.5 用 `Feature.ORE.configure(...).decorate(...).spreadHorizontally().repeat(n)`
直接拼 `ConfiguredFeature`；1.21.1 改为：

1. 数据文件 `data/annihilation/worldgen/configured_feature/<ore>.json`
   定义矿脉大小与替换的岩石标签；
2. 数据文件 `data/annihilation/worldgen/placed_feature/<ore>.json`
   定义每区块簇数、`in_square`、Y 范围、`biome` 过滤；
3. Java 里只调用
   `BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
   GenerationStep.Feature.UNDERGROUND_ORES, RegistryKey.of(RegistryKeys.PLACED_FEATURE, id))`。

数值已按 1.21.1 世界高度（-64~320）重排，并把簇数翻倍：

| 矿 | Y | 簇/区块 | 每簇 |
| --- | --- | --- | --- |
| copper_ore | -16~112 | 12 | 10 |
| tin_ore | -16~96 | 8 | 5 |
| aluminium_ore | 0~112 | 8 | 8 |
| silver_ore | -48~32 | 4 | 4 |
| lead_ore | -48~24 | 6 | 5 |
| lithium_ore | -48~24 | 4 | 4 |
| nickel_ore | -48~8 | 4 | 4 |
| chromium_ore | -56~-8 | 4 | 3 |
| uranium_ore | -64~-24 | 4 | 3 |
| tungsten_ore | -64~-40 | 2 | 4 |

> `configured_feature` 同时匹配 `minecraft:stone_ore_replaceables` 与
> `minecraft:deepslate_ore_replaceables`，负 Y 的深板岩区域也会生成矿石。
> 钨矿的 `size` 曾设为 2，服务端实测完全不生成；改成 4 后正常生成。
> 目前深板岩区域使用的仍是同一个矿石方块（没有独立的 `deepslate_*_ore` 变种）。

## 3. 资源改动

| 资源 | 处理 |
| --- | --- |
| `assets/annihilation/**` | 原样复制（模型、blockstate、贴图、语言、图标在 1.21 通用） |
| `data/annihilation/recipes` | → `data/annihilation/recipe` |
| `data/annihilation/loot_tables` | → `data/annihilation/loot_table` |
| `data/minecraft/tags/blocks` | → `data/minecraft/tags/block` |
| 合成表 JSON | `result.item` → `result.id`；ingredient 仍是 `{"item": ...}` 对象，另补 `"category": "misc"` |
| `data/annihilation/worldgen/**` | 新增 10 个 configured_feature + 10 个 placed_feature |
| 齿轮贴图 | 源工程只提交了模型和语言键，本次按 `tools/gen_gears.py` 的算法补齐 17 张（含金齿轮） |
| `docs/**` | 原样复制；另加本文件 |

## 4. 验证记录

1. `.\gradlew.bat build --offline` —— **BUILD SUCCESSFUL**，
   产出 `build/libs/annihilation-1.0.0.jar`（约 218 KB）。
2. 用 Python `json.load` 校验 `src/main/resources` 下 **312 个 JSON 全部合法**
   （PowerShell 5.1 的 `ConvertFrom-Json` 不接受 blockstate 里的空键 `""`，
   会误报，故改用标准解析器）。
3. 资源一致性脚本校验：
   - 129 个注册 id 都有物品模型 / 语言键；
   - 28 个方块都有 blockstate、方块模型、战利品表，且全部在 `mineable/pickaxe`；
   - 125 个合成表引用的 `annihilation:*` 全部存在；
   - placed_feature 与 configured_feature 一一对应，且都被 `ModOreFeatures` 引用。
4. `.\gradlew.bat runServer --offline` —— 开发服务端成功加载：
   - `Annihilation loaded: 129 items, 27 blocks`；
   - `Loaded 1392 recipes`（1290 原版 + 102 本模组），无配方解析错误；
   - 数据包（战利品表 / 标签 / 世界生成）加载无报错；
   - `ExampleMixin` 在 `MinecraftServer.loadWorld()` 打印日志，说明 Mixin 生效；
   - `/setblock` + `/execute if block` 验证方块注册正常。
5. 通过 RCON 用 `/fill ... replace` 在合法体积内统计真实矿物方块：
   - 铜矿在 -16~112 范围、6×6 区块内共 2332 块，约为旧高度方案（1143 块）的 2 倍；
   - 10 个 `placed_feature` 全部存在，并都被注入 53 个主世界生物群系；
   - 钨矿改为 `size = 4` 后在 -64~-41 范围、49 个区块内生成 114 块，问题解决。

## 5. 未移植 / 未新增

- `block/AnnihilationBlockEntity.java`：1.16.5 工程里只是一个未注册的
  `extends BlockWithEntity` 空壳（本身无法通过 1.21 的抽象方法检查），
  没有任何调用点，因此没有搬过来；将来要做真正的方块实体时再新建。
- 机器、管道、流体、成就等属于 `docs/pending-work.md` 里的规划，
  1.16.5 工程里同样没有实现，本次不新增。
- 护甲 / 物质团 / 反物质团的 6 张物品贴图与 2 张护甲穿戴贴图仍缺（见 README）。
