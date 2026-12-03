# 物品与方块 ID 总表（v1.9）

> 对应设计：`docs/annihilation-progression.md`
> mod id：`annihilation`　命名：全小写 + 下划线，方块与其 BlockItem **同 id**
> 标记：（已加入）= 已注册且对应文件齐全（模型、贴图、语言、配方）；缺文件的条目统一放在第一部分并标出缺失文件；无标记 = 未加入。
> **Java 常量 = id 全大写**；方块与其 BlockItem 同 id，表里只列基础名。
>
> **v1.9 状态**：已注册 **149 / 204**（物品 121 + 方块 28）；配方 125 个；
> 世界生成 10/10（已按 1.21.1 高度 -64~320 重排并翻倍密度）；
> 战利品表 28/28；成就 0/24。缺文件的条目已在表中标注，未加入的条目不作标记。


## 新合金（待新增）

> 旧合金已废弃，见文末附录；以下为 v1.10 新合金，配方与用途待定。

| 中文 | id | Java 常量 | 类型 | 状态 |
| --- | --- | --- | --- | --- |
| 雷纹合金锭 | `thundervein_alloy_ingot` | `THUNDERVEIN_ALLOY_INGOT` | 物品 | 待新增 |
| 雷纹合金粒 | `thundervein_alloy_nugget` | `THUNDERVEIN_ALLOY_NUGGET` | 物品 | 待新增 |
| 雷纹合金块 | `thundervein_alloy_block` | `THUNDERVEIN_ALLOY_BLOCK` | 方块 | 待新增 |
| 雷纹合金板 | `thundervein_alloy_plate` | `THUNDERVEIN_ALLOY_PLATE` | 物品 | 待新增 |
| 雷纹合金粉 | `thundervein_alloy_dust` | `THUNDERVEIN_ALLOY_DUST` | 物品 | 待新增 |
| 雷纹合金齿轮 | `thundervein_alloy_gear` | `THUNDERVEIN_ALLOY_GEAR` | 物品 | 待新增 |
| 雷纹合金线圈 | `thundervein_alloy_coil` | `THUNDERVEIN_ALLOY_COIL` | 物品 | 待新增 |
| 暮影合金锭 | `duskshade_alloy_ingot` | `DUSKSHADE_ALLOY_INGOT` | 物品 | 待新增 |
| 暮影合金粒 | `duskshade_alloy_nugget` | `DUSKSHADE_ALLOY_NUGGET` | 物品 | 待新增 |
| 暮影合金块 | `duskshade_alloy_block` | `DUSKSHADE_ALLOY_BLOCK` | 方块 | 待新增 |
| 暮影合金板 | `duskshade_alloy_plate` | `DUSKSHADE_ALLOY_PLATE` | 物品 | 待新增 |
| 暮影合金粉 | `duskshade_alloy_dust` | `DUSKSHADE_ALLOY_DUST` | 物品 | 待新增 |
| 暮影合金齿轮 | `duskshade_alloy_gear` | `DUSKSHADE_ALLOY_GEAR` | 物品 | 待新增 |
| 暮影合金线圈 | `duskshade_alloy_coil` | `DUSKSHADE_ALLOY_COIL` | 物品 | 待新增 |
| 星核合金锭 | `starheart_alloy_ingot` | `STARHEART_ALLOY_INGOT` | 物品 | 待新增 |
| 星核合金粒 | `starheart_alloy_nugget` | `STARHEART_ALLOY_NUGGET` | 物品 | 待新增 |
| 星核合金块 | `starheart_alloy_block` | `STARHEART_ALLOY_BLOCK` | 方块 | 待新增 |
| 星核合金板 | `starheart_alloy_plate` | `STARHEART_ALLOY_PLATE` | 物品 | 待新增 |
| 星核合金粉 | `starheart_alloy_dust` | `STARHEART_ALLOY_DUST` | 物品 | 待新增 |
| 星核合金齿轮 | `starheart_alloy_gear` | `STARHEART_ALLOY_GEAR` | 物品 | 待新增 |
| 星核合金线圈 | `starheart_alloy_coil` | `STARHEART_ALLOY_COIL` | 物品 | 待新增 |
| 虚界合金锭 | `voidreach_alloy_ingot` | `VOIDREACH_ALLOY_INGOT` | 物品 | 待新增 |
| 虚界合金粒 | `voidreach_alloy_nugget` | `VOIDREACH_ALLOY_NUGGET` | 物品 | 待新增 |
| 虚界合金块 | `voidreach_alloy_block` | `VOIDREACH_ALLOY_BLOCK` | 方块 | 待新增 |
| 虚界合金板 | `voidreach_alloy_plate` | `VOIDREACH_ALLOY_PLATE` | 物品 | 待新增 |
| 虚界合金粉 | `voidreach_alloy_dust` | `VOIDREACH_ALLOY_DUST` | 物品 | 待新增 |
| 虚界合金齿轮 | `voidreach_alloy_gear` | `VOIDREACH_ALLOY_GEAR` | 物品 | 待新增 |
| 线圈 | `thundervein_alloy_coil` | `THUNDERVEIN_ALLOY_COIL` | 物品 | 待新增 |

### 新增齿轮

| 中文 | id | Java 常量 | 类型 | 状态 |
| --- | --- | --- | --- | --- |
| 铁齿轮 | `iron_gear` | `IRON_GEAR` | 物品 | 待新增 |

## 统计

| 类别 | 数量 |
| --- | --- |
| 矿物（方块） | 10 |
| 金属锭 / 合金 | 15 |
| 金属粒 | 15 |
| 金属块（方块） | 15 |
| 矿粉 | 23 |
| 板材 | 17 |
| 构件 | 43 |
| 工具 | 3 |
| 核燃料相关 | 4 |
| 湮灭物质链 | 7 |
| 护甲 | 4 |
| 机器 / 结构方块 | 28 |
| 管道（方块） | 16 |
| 流体 / 气体 | 4 |
| **合计** | **204** |

> v1.9：删除黑曜石粉（-1）、新增锉刀（+1）、钳子（+1）、线圈 18 种（+18）、火力发电机替代锅炉/汽轮机/水泵/缓冲罐（-3）、粉碎机计入机器方块；旧合金移入文末附录后合计 203。

---

> 结构：**未完成内容在前，已完成（已加入）内容集中在文末**；章节编号沿用原大纲，便于与设计文档对照。
>
> **合金待定**：旧合金（铝铜/镍铬/钨钢/基础/高级）已在大纲取消，条目移到文末附录，代码暂未移除；
> 新合金雷纹/暮影/星核/虚界见文首「新合金」表，配方与用途均待定。

## 第一部分：待完成

## 7. 构件（43 个物品）

> 当前状态：17 种齿轮、18 种线圈已注册；齿轮 9 种有配方、线圈 10 种有配方；其余 9 种构件未注册。
>
> 7.1 齿轮见第二部分；缺配方的 8 种见 7.1b。

### 7.1b 齿轮（8 种缺配方）

| 中文 | id | Java 常量 | 材质 |
| --- | --- | --- | --- |
| 钨齿轮（缺 recipe/crafting_shaped/tungsten_gear.json） | `tungsten_gear` | `TUNGSTEN_GEAR` | 钨锭 |
| 钢齿轮（缺 recipe/crafting_shaped/steel_gear.json） | `steel_gear` | `STEEL_GEAR` | 钢锭 |
| 湮灭合金齿轮（缺 recipe/crafting_shaped/annihilation_alloy_gear.json） | `annihilation_alloy_gear` | `ANNIHILATION_ALLOY_GEAR` | 湮灭合金锭 |

> 这些齿轮已注册，但缺 `recipe/crafting_shaped/<id>.json`。

### 7.2 线圈（17）

每种金属锭都能做对应材质的线圈。18 种均已注册；其中 10 种软/中软金属可用钳子绕制：**1 对应金属锭 + 1 把钳子 → 2 线圈**，其余 8 种等机器实现。所有线圈目前缺贴图。

| 中文 | id | Java 常量 | 材料 | 现实对应 | 用途 |
| --- | --- | --- | --- | --- | --- |
| 铜线圈 | `copper_coil` | `COPPER_COIL` | 铜锭 | 最常见导体，性价比最高 | 锅炉、电池、托卡马克、约束环、加速腔 |
| 锡线圈 | `tin_coil` | `TIN_COIL` | 锡锭 | 低熔点焊料/易加工 | 低成本机器 |
| 银线圈 | `silver_coil` | `SILVER_COIL` | 银锭 | 导电率最高，贵 | 同上，效率最高 |
| 铝线圈 | `aluminium_coil` | `ALUMINIUM_COIL` | 铝锭 | 轻、便宜，高压输电线 | 同上，成本低、耐热差 |
| 铅线圈 | `lead_coil` | `LEAD_COIL` | 铅锭 | 重、耐腐蚀 | 屏蔽类机器 |
| 镍线圈 | `nickel_coil` | `NICKEL_COIL` | 镍锭 | 耐热、抗氧化 | 中温机器 |
| 铬线圈 | `chromium_coil` | `CHROMIUM_COIL` | 铬锭 | 镀层、耐腐蚀 | 耐腐蚀机器 |
| 钨线圈 | `tungsten_coil` | `TUNGSTEN_COIL` | 钨锭 | 灯丝、高温发热体 | 高温机器、托卡马克 |
| 锂线圈 | `lithium_coil` | `LITHIUM_COIL` | 锂锭 | 轻金属、电池材料 | 电池类机器 |
| 钢线圈 | `steel_coil` | `STEEL_COIL` | 钢锭 | 结构材料 | 通用机器 |
| 铁线圈 | `iron_coil` | `IRON_COIL` | 铁锭 | 最常见发热/导磁材料 | 锅炉、加热类机器 |
| 金线圈 | `gold_coil` | `GOLD_COIL` | 金锭 | 抗氧化、接触件 | 同上，耐腐蚀 |
| 湮灭合金线圈 | `annihilation_alloy_coil` | `ANNIHILATION_ALLOY_COIL` | 湮灭合金锭 | 终极材料 | 终局机器 |

> 机器配方里的“线圈”直接指定具体材质，不再使用共享标签；不同线圈**不互通**，材质只影响效率/耐热档，不改变机器功能。

```python
# 18 种线圈
COIL_IDS = [
    "copper_coil", "tin_coil", "silver_coil", "aluminium_coil", "lead_coil",
    "nickel_coil", "chromium_coil", "tungsten_coil", "lithium_coil", "steel_coil",
    "iron_coil", "gold_coil", "aluminium_copper_coil", "nichrome_coil", "tungsten_steel_coil",
    "basic_alloy_coil", "advanced_alloy_coil", "annihilation_alloy_coil",
]
```

### 7.3 其他通用构件（5）

| 中文 | id | Java 常量 | 配方 | 用途 |
| --- | --- | --- | --- | --- |
| 铁外壳 | `iron_casing` | `IRON_CASING` | 4 铁板 + 1 个指定齿轮 → 2 | 锅炉、汽轮机 I、压板机 |
| 钢外壳 | `steel_casing` | `STEEL_CASING` | 4 钢板 + 1 个指定齿轮 → 2 | 电池、气罐 |
| 铅外壳 | `lead_casing` | `LEAD_CASING` | 4 铅板 + 1 个指定齿轮 → 2 | 裂变堆、离心机的辐射屏蔽 |
| 电路板 | `circuit` | `CIRCUIT` | 1 铜板 + 2 红石 + 1 石英 + 3 锡粒 → 2 | 电解槽、离心机、约束环 |

### 7.4 专用构件（4）

| 中文 | id | Java 常量 | 配方 | 用途 |
| --- | --- | --- | --- | --- |
| 控制棒 | `control_rod` | `CONTROL_ROD` | 1 钢锭 + 1 铅锭 → 2 | 裂变堆 ×4 |

### 8.1 锉刀（缺贴图）

| 中文 | id | Java 常量 | 类型 | 合成 | 备注 |
| --- | --- | --- | --- | --- | --- |
| 锉刀（缺 textures/item/file.png） | `file` | `FILE` | 工具 | 2 铁锭 + 1 木棍（OOI/OIO/SOO） | 耐久 1000，每次合成 -1；齿轮配方用 |

### 8.2 钳子（缺贴图）

| 中文 | id | Java 常量 | 类型 | 合成 | 备注 |
| --- | --- | --- | --- | --- | --- |
| 钳子（缺 textures/item/pliers.png） | `pliers` | `PLIERS` | 工具 | 2 铁锭 + 3 木棍（ I /MMI/ M ） | 耐久 1000，每次合成 -1；线圈配方用 |

## 9. 核燃料相关（4 个物品）

| 中文 | id | Java 常量 | 来源 | 用途 |
| --- | --- | --- | --- | --- |
| 浓缩铀 | `enriched_uranium` | `ENRICHED_URANIUM` | 离心机（4 铀粉 → 1 + 3 贫铀） | 燃料棒 |
| 贫铀 | `depleted_uranium` | `DEPLETED_URANIUM` | 离心机副产 | 储存 / 以后做后处理 |
| 铀燃料棒 | `uranium_fuel_rod` | `URANIUM_FUEL_ROD` | 1 浓缩铀 + 8 铁锭 | 裂变堆燃料 |
| 乏燃料棒 | `depleted_fuel_rod` | `DEPLETED_FUEL_ROD` | 裂变堆副产 | 只能储存 |

### 10.1 湮灭之剑（未加入）

| 中文 | id | Java 常量 | 类型 | 来源 |
| --- | --- | --- | --- | --- |
| 湮灭之剑 | `annihilation_sword` | `ANNIHILATION_SWORD` | 剑 | 1 奇点 + 1 木棍 |

### 10.2 物质团与反物质团（缺贴图）

| 中文 | id | Java 常量 | 类型 | 来源 | 状态 |
| --- | --- | --- | --- | --- | --- |
| 物质团（缺 textures/item/mass_clump.png） | `mass_clump` | `MASS_CLUMP` | 物品 | 物质压缩机（1024:1） | 缺贴图 |
| 反物质团（缺 textures/item/antimatter_clump.png） | `antimatter_clump` | `ANTIMATTER_CLUMP` | 物品 | 反物质收集器 | 缺贴图 |

## 11. 护甲（4 个，缺贴图）

| 中文 | id | Java 常量 |
| --- | --- | --- |
| 湮灭之头盔（缺 textures/item/annihilation_helmet.png、textures/models/armor/annihilation_ingot_layer_1.png） | `annihilation_helmet` | `ANNIHILATION_HELMET` |
| 湮灭之胸甲（缺 textures/item/annihilation_chestplate.png、textures/models/armor/annihilation_ingot_layer_1.png） | `annihilation_chestplate` | `ANNIHILATION_CHESTPLATE` |
| 湮灭之护腿（缺 textures/item/annihilation_leggings.png、textures/models/armor/annihilation_ingot_layer_2.png） | `annihilation_leggings` | `ANNIHILATION_LEGGINGS` |
| 湮灭之靴（缺 textures/item/annihilation_boots.png、textures/models/armor/annihilation_ingot_layer_1.png） | `annihilation_boots` | `ANNIHILATION_BOOTS` |

---

## 12. 机器 / 结构方块（28 个）

| 中文 | id | Java 常量 | 时代 | 备注 |
| --- | --- | --- | --- | --- |
| 粉碎机（缺 textures/block/crusher_mk1.png） | `crusher_mk1` | `CRUSHER_MK1` | E2 | 矿石 → 2 粉，200 J/t |
| 合金冶炼炉 | `alloy_smelter` | `ALLOY_SMELTER` | E2 | 单方块，熔炼常规合金，200 J/t |
| 金属压板机 | `plate_press` | `PLATE_PRESS` | E2 | 锭 → 板，200 J/t |
| 储罐 | `fluid_tank` | `FLUID_TANK` | E2 | 8,000 mB |
| 火力发电机 | `thermal_generator` | `THERMAL_GENERATOR` | E2 | 煤 → 500 J/t，内部缓冲 100,000 J |
| 电池 | `battery` | `BATTERY` | E2 | 1,000,000 J |
| 电解槽 | `electrolyzer` | `ELECTROLYZER` | E3 | 冰/铝两种模式 |
| 气罐 | `gas_tank` | `GAS_TANK` | E3 | 8,000 单位 |
| 电弧炉 | `arc_furnace` | `ARC_FURNACE` | E3 | 电熔炼，速度 2×，500 J/t |
| 气体压缩机 | `gas_compressor` | `GAS_COMPRESSOR` | E3 | 压缩/装罐氢气、氘 |
| 离心机 | `centrifuge` | `CENTRIFUGE` | E4 | 4 铀粉 → 1 浓缩铀 |
| 裂变堆 | `fission_reactor` | `FISSION_REACTOR` | E4 | 燃料棒 → 200 mB/t 蒸汽 + 氚 |
| 燃料棒组装机 | `fuel_assembler` | `FUEL_ASSEMBLER` | E4 | 浓缩铀 + 铁 → 燃料棒 |
| 冷却循环泵 | `coolant_pump` | `COOLANT_PUMP` | E4 | 水循环，降低堆芯过热 |
| 汽轮机 Mk.II | `steam_turbine_mk2` | `STEAM_TURBINE_MK2` | E4 | 200 mB/t → 2,000 J/t |
| 托卡马克线圈 | `tokamak_coil` | `TOKAMAK_COIL` | E5 | 多方块部件 |
| 托卡马克控制器 | `tokamak` | `TOKAMAK` | E5 | 3×3×3 多方块核心 |
| 汽轮机 Mk.III | `steam_turbine_mk3` | `STEAM_TURBINE_MK3` | E5 | 1,000 mB/t → 10,000 J/t |
| 物质压缩机 | `mass_compressor` | `MASS_COMPRESSOR` | E5 | 1024:1，2,000 J/t |
| 聚变注入器 | `fusion_injector` | `FUSION_INJECTOR` | E5 | 降低点火耗能、提高燃烧 |
| 反物质收集器 | `antimatter_collector` | `ANTIMATTER_COLLECTOR` | E6 | 露天 + Y≥128 |
| 反物质捕集器 | `antimatter_trap` | `ANTIMATTER_TRAP` | E6 | 缓冲储存反物质 |
| 湮灭反应腔 | `annihilation_chamber` | `ANNIHILATION_CHAMBER` | E7 | 团 + 反物质 + 水 → 4 粒 |
| 磁约束环 | `containment_ring` | `CONTAINMENT_RING` | E7 | 抑制反应腔爆炸 |
| 奇点稳定器 | `singularity_stabilizer` | `SINGULARITY_STABILIZER` | E7 | 降低压制爆炸、提高产出 |
| 奇点压制机 | `singularity_press` | `SINGULARITY_PRESS` | E7 | 8 锭 + 水晶 → 奇点 |
| 合金熔铸枢纽 | `alloy_casting_hub` | `ALLOY_CASTING_HUB` | E7 | 3×3×3 多方块，熔铸湮灭合金 |
| 湮灭锻造台 | `annihilation_forge` | `ANNIHILATION_FORGE` | E7 | 合成湮灭之剑与护甲 |

## 13. 管道（16 个方块）

| 介质 | 基础 | 中级 | 高级 | 终极 |
| --- | --- | --- | --- | --- |
| 物品 | `item_pipe` / `ITEM_PIPE` | `item_pipe_2` / `ITEM_PIPE_2` | `item_pipe_3` / `ITEM_PIPE_3` | `item_pipe_4` / `ITEM_PIPE_4` |
| 流体 | `fluid_pipe` / `FLUID_PIPE` | `fluid_pipe_2` / `FLUID_PIPE_2` | `fluid_pipe_3` / `FLUID_PIPE_3` | `fluid_pipe_4` / `FLUID_PIPE_4` |
| 气体 | `gas_pipe` / `GAS_PIPE` | `gas_pipe_2` / `GAS_PIPE_2` | `gas_pipe_3` / `GAS_PIPE_3` | `gas_pipe_4` / `GAS_PIPE_4` |
| 电力 | `energy_pipe` / `ENERGY_PIPE` | `energy_pipe_2` / `ENERGY_PIPE_2` | `energy_pipe_3` / `ENERGY_PIPE_3` | `energy_pipe_4` / `ENERGY_PIPE_4` |

> 等级后缀：无 = 基础（铜）、`_2` = 中级（基础合金）、`_3` = 高级（高级合金）、`_4` = 终极（湮灭合金）。

## 14. 流体与气体（4 个注册项）

| 中文 | id | Java 常量 | 类型 | 来源 | 用途 |
| --- | --- | --- | --- | --- | --- |
| 蒸汽 | `steam` | `STEAM` | 流体 | 锅炉 / 裂变堆 / 托卡马克 | 驱动汽轮机 |
| 氢气 | `hydrogen` | `HYDROGEN` | 气体 | 电解槽 | 收集器载气 |
| 氘 | `deuterium` | `DEUTERIUM` | 气体 | 电解槽副产 | 托卡马克燃料 |
| 氚 | `tritium` | `TRITIUM` | 气体 | 裂变堆包层（锂） | 托卡马克燃料 |

> 第一版气体复用 `Fluid`（带 gas 标签），不做独立 `GasStack`；也不做世界放置方块。

## 第二部分：已完成（已加入）

## 1. 矿物（10 个方块）

| 中文 | id | Java 常量 | 类型 | 来源 | 备注 |
| --- | --- | --- | --- | --- | --- |
| 铜矿（已加入） | `copper_ore` | `COPPER_ORE` | 方块 | 世界生成 Y-16~112 | 石镐 |
| 锡矿（已加入） | `tin_ore` | `TIN_ORE` | 方块 | 世界生成 Y-16~96 | 石镐 |
| 银矿（已加入） | `silver_ore` | `SILVER_ORE` | 方块 | 世界生成 Y-48~32 | 铁镐 |
| 铝矿（已加入） | `aluminium_ore` | `ALUMINIUM_ORE` | 方块 | 世界生成 Y0~112 | 石镐 |
| 铅矿（已加入） | `lead_ore` | `LEAD_ORE` | 方块 | 世界生成 Y-48~24 | 铁镐 |
| 镍矿（已加入） | `nickel_ore` | `NICKEL_ORE` | 方块 | 世界生成 Y-48~8 | 铁镐 |
| 铬矿（已加入） | `chromium_ore` | `CHROMIUM_ORE` | 方块 | 世界生成 Y-56~-8 | 铁镐 |
| 钨矿（已加入） | `tungsten_ore` | `TUNGSTEN_ORE` | 方块 | 世界生成 Y-64~-40 | 钻石镐 |
| 铀矿（已加入） | `uranium_ore` | `URANIUM_ORE` | 方块 | 世界生成 Y-64~-24 | 铁镐 |
| 锂矿（已加入） | `lithium_ore` | `LITHIUM_ORE` | 方块 | 世界生成 Y-48~24 | 铁镐 |

```python
# 10 种矿
ORE_IDS = [
    "copper_ore", "tin_ore", "silver_ore", "aluminium_ore", "lead_ore",
    "nickel_ore", "chromium_ore", "tungsten_ore", "uranium_ore", "lithium_ore",
]
```

### 1.1 矿的等级划分

**按开采等级（工具）**

| 等级 | 需要镐 | 矿 | 对应标签 |
| --- | --- | --- | --- |
| T1 | 石镐 | 铜、锡、铝 | `needs_stone_tool` |
| T2 | 铁镐 | 银、铅、镍、铬、铀、锂 | `needs_iron_tool` |
| T3 | 钻石镐 | 钨 | `needs_diamond_tool` |

**按科技时代**

| 时代 | 矿 | 用途 |
| --- | --- | --- |
| E1 | 铜、锡 | 手工锻造、合金 |
| E3 | 铝 | 电解法 |
| E4 | 铅、镍、铬、铀、锂 | 核电、包层产氚 |
| E5 | 钨 | 聚变第一壁 |

> 铁不是模组矿，钢由原版铁冶炼，所以不在这两张表里。

**按稀有度（每区块簇数）**

| 稀有度 | 矿（簇/区块） |
| --- | --- |
| 常见 | 铜 12、锡 8、铝 8、铅 6 |
| 少见 | 银 4、镍 4、铬 4、锂 4、铀 4 |
| 稀有 | 钨 2 |

**按深度分层**

| 层 | 矿（Y 范围） |
| --- | --- |
| 地表~中层（T1） | 铝 0~112、铜 -16~112、锡 -16~96 |
| 中层（T2） | 银 -48~32、铅 -48~24、锂 -48~24 |
| 深层（T2） | 镍 -48~8、铬 -56~-8、铀 -64~-24 |
| 底层（T3） | 钨 -64~-40 |

> 1.21.1 世界高度为 **-64~320**；矿石的 `configured_feature` 同时匹配
> `stone_ore_replaceables` 与 `deepslate_ore_replaceables`，因此负 Y 的深板岩区域也会生成。
> 目前深板岩里仍是同一个矿石方块，没有独立的 `deepslate_*_ore` 变种。

**代码用（Python）**

```python
ORE_TIERS = {
    "stone": ["copper_ore", "tin_ore", "aluminium_ore"],
    "iron": ["silver_ore", "lead_ore", "nickel_ore",
             "chromium_ore", "uranium_ore", "lithium_ore"],
    "diamond": ["tungsten_ore"],
}

ORE_ERAS = {
    "E1": ["copper_ore", "tin_ore"],
    "E3": ["aluminium_ore"],
    "E4": ["lead_ore", "nickel_ore", "chromium_ore",
           "uranium_ore", "lithium_ore"],
    "E5": ["tungsten_ore"],
}
```

## 2. 金属锭与合金（15 个物品）

| 中文 | id | Java 常量 | 类型 | 来源 | 备注 |
| --- | --- | --- | --- | --- | --- |
| 铜锭（已加入） | `copper_ingot` | `COPPER_INGOT` | 物品 | 熔炼铜矿/铜粉 | 线圈、导线、合金 |
| 锡锭（已加入） | `tin_ingot` | `TIN_INGOT` | 物品 | 熔炼锡矿/锡粉 | 电路板（锡粒） |
| 银锭（已加入） | `silver_ingot` | `SILVER_INGOT` | 物品 | 熔炼银矿/银粉 | 真空管、电池极板 |
| 铝锭（已加入） | `aluminium_ingot` | `ALUMINIUM_INGOT` | 物品 | 电解铝粉 | 电解槽 |
| 铅锭（已加入） | `lead_ingot` | `LEAD_INGOT` | 物品 | 熔炼铅矿/铅粉 | 铅板 |
| 锂锭（已加入） | `lithium_ingot` | `LITHIUM_INGOT` | 物品 | 熔炼锂矿 | 裂变堆包层产氚 |
| 钢锭（已加入） | `steel_ingot` | `STEEL_INGOT` | 物品 | 高炉炼铁 | 钢板、钢块、合金原料 |
| 湮灭合金锭（已加入） | `annihilation_alloy_ingot` | `ANNIHILATION_ALLOY_INGOT` | 物品 | 1 钨 + 1 湮灭锭 + 1 下界合金 → 1 | 终极管道 |

```python
# 16 种金属锭 / 合金锭
INGOT_IDS = [
    "copper_ingot", "tin_ingot", "silver_ingot", "aluminium_ingot", "lead_ingot",
    "nickel_ingot", "chromium_ingot", "tungsten_ingot", "lithium_ingot", "steel_ingot",
    "aluminium_copper_ingot", "nichrome_ingot", "tungsten_steel_ingot",
    "basic_alloy_ingot", "advanced_alloy_ingot", "annihilation_alloy_ingot",
]
```

## 3. 金属块（15 个方块）

每种金属和合金都有块形态：**9 锭 ↔ 1 块**（3×3 合成 / 无序拆回）。
块既是储存形式，**也可以直接当合成材料**（尤其是多方块外壳和高成本配方）。

| 中文 | id | Java 常量 | 类型 | 来源 | 备注 |
| --- | --- | --- | --- | --- | --- |
| 铜块（已加入） | `copper_block` | `COPPER_BLOCK` | 方块 | 9 铜锭 | 储存 / 配方 |
| 锡块（已加入） | `tin_block` | `TIN_BLOCK` | 方块 | 9 锡锭 | 储存 / 配方 |
| 银块（已加入） | `silver_block` | `SILVER_BLOCK` | 方块 | 9 银锭 | 储存 / 配方 |
| 铝块（已加入） | `aluminium_block` | `ALUMINIUM_BLOCK` | 方块 | 9 铝锭 | 储存 / 配方 |
| 铅块（已加入） | `lead_block` | `LEAD_BLOCK` | 方块 | 9 铅锭 | 储存 / 屏蔽结构 |
| 镍块（已加入） | `nickel_block` | `NICKEL_BLOCK` | 方块 | 9 镍锭 | 储存 / 配方 |
| 铬块（已加入） | `chromium_block` | `CHROMIUM_BLOCK` | 方块 | 9 铬锭 | 储存 / 配方 |
| 钨块（已加入） | `tungsten_block` | `TUNGSTEN_BLOCK` | 方块 | 9 钨锭 | 储存 / 配方 |
| 锂块（已加入） | `lithium_block` | `LITHIUM_BLOCK` | 方块 | 9 锂锭 | 储存 / 配方 |
| 钢块（已加入） | `steel_block` | `STEEL_BLOCK` | 方块 | 9 钢锭 | 托卡马克外壳（17 个） |
| 湮灭合金块（已加入） | `annihilation_alloy_block` | `ANNIHILATION_ALLOY_BLOCK` | 方块 | 9 湮灭合金锭 | 储存 / 终局结构 |

> 湮灭合金块和 `annihilation_block`（湮灭物质块）是两个东西：
> 前者是合金，后者是纯湮灭物质。硬度/抗爆见主文档 §4.4。

```python
# 16 种金属块 / 合金块
BLOCK_IDS = [
    "copper_block", "tin_block", "silver_block", "aluminium_block", "lead_block",
    "nickel_block", "chromium_block", "tungsten_block", "lithium_block", "steel_block",
    "aluminium_copper_block", "nichrome_block", "tungsten_steel_block",
    "basic_alloy_block", "advanced_alloy_block", "annihilation_alloy_block",
]
```

## 4. 金属粒（15 个物品）

每种金属和合金都有粒形态：**9 粒 ↔ 1 锭**，给“小剂量配方”和零散回收用。

| 中文 | id | Java 常量 | 来源 | 备注 |
| --- | --- | --- | --- | --- |
| 铜粒（已加入） | `copper_nugget` | `COPPER_NUGGET` | 9 铜锭拆 81 粒 | 小剂量配方 |
| 锡粒（已加入） | `tin_nugget` | `TIN_NUGGET` | 同上 | 小剂量配方 |
| 银粒（已加入） | `silver_nugget` | `SILVER_NUGGET` | 同上 | 小剂量配方 |
| 铝粒（已加入） | `aluminium_nugget` | `ALUMINIUM_NUGGET` | 同上 | 小剂量配方 |
| 铅粒（已加入） | `lead_nugget` | `LEAD_NUGGET` | 同上 | 小剂量配方 |
| 镍粒（已加入） | `nickel_nugget` | `NICKEL_NUGGET` | 同上 | 小剂量配方 |
| 铬粒（已加入） | `chromium_nugget` | `CHROMIUM_NUGGET` | 同上 | 小剂量配方 |
| 钨粒（已加入） | `tungsten_nugget` | `TUNGSTEN_NUGGET` | 同上 | 小剂量配方 |
| 锂粒（已加入） | `lithium_nugget` | `LITHIUM_NUGGET` | 同上 | 小剂量配方 |
| 钢粒（已加入） | `steel_nugget` | `STEEL_NUGGET` | 同上 | 小剂量配方 |
| 湮灭合金粒（已加入） | `annihilation_alloy_nugget` | `ANNIHILATION_ALLOY_NUGGET` | 同上 | 小剂量配方 |

> 合金粒和基础金属粒的规则完全一样（9:1）。
> 注意 `annihilation_alloy_nugget`（湮灭**合金**粒）和已有的 `annihilation_nugget`（湮灭**物质**粒）是两个东西，别混。
> 拆解链：1 块 → 9 锭 → 81 粒；反向 81 粒 → 9 锭 → 1 块。

```python
# 16 种金属粒 / 合金粒
NUGGET_IDS = [
    "copper_nugget", "tin_nugget", "silver_nugget", "aluminium_nugget", "lead_nugget",
    "nickel_nugget", "chromium_nugget", "tungsten_nugget", "lithium_nugget", "steel_nugget",
    "aluminium_copper_nugget", "nichrome_nugget", "tungsten_steel_nugget",
    "basic_alloy_nugget", "advanced_alloy_nugget", "annihilation_alloy_nugget",
]
```

## 5. 矿粉（23 个物品）

**10 种模组矿 + 8 种原版来源**一一对应；粉碎机统一 2 粉/矿（青金石 8 粉）。

### 5.1 模组矿粉（10）

| 中文 | id | Java 常量 | 来源 | 用途 |
| --- | --- | --- | --- | --- |
| 铜粉（已加入） | `copper_dust` | `COPPER_DUST` | 粉碎机（铜矿） | 熔炼 → 2 铜锭（增产） |
| 锡粉（已加入） | `tin_dust` | `TIN_DUST` | 粉碎机（锡矿） | 熔炼 → 2 锡锭 |
| 银粉（已加入） | `silver_dust` | `SILVER_DUST` | 粉碎机（银矿） | 熔炼 → 2 银锭 |
| 铝粉（已加入） | `aluminium_dust` | `ALUMINIUM_DUST` | 粉碎机（铝矿） | 电解 → 铝锭 |
| 铅粉（已加入） | `lead_dust` | `LEAD_DUST` | 粉碎机（铅矿） | 熔炼 → 2 铅锭 |
| 镍粉（已加入） | `nickel_dust` | `NICKEL_DUST` | 粉碎机（镍矿） | 熔炼 → 2 镍锭 |
| 铬粉（已加入） | `chromium_dust` | `CHROMIUM_DUST` | 粉碎机（铬矿） | 熔炼 → 2 铬锭 |
| 钨粉（已加入） | `tungsten_dust` | `TUNGSTEN_DUST` | 粉碎机（钨矿） | 高炉 → 钨锭 |
| 铀粉（已加入） | `uranium_dust` | `URANIUM_DUST` | 粉碎机（铀矿） | 离心 → 浓缩铀 + 贫铀 |
| 锂粉（已加入） | `lithium_dust` | `LITHIUM_DUST` | 粉碎机（锂矿） | 熔炼 → 2 锂锭 |

### 5.2 原版矿物粉（7）

| 中文 | id | Java 常量 | 来源 | 用途 |
| --- | --- | --- | --- | --- |
| 铁粉（已加入） | `iron_dust` | `IRON_DUST` | 粉碎机（铁矿） | 熔炼 → 2 铁锭（翻倍） |
| 金粉（已加入） | `gold_dust` | `GOLD_DUST` | 粉碎机（金矿/下界金矿） | 熔炼 → 2 金锭（翻倍） |
| 煤粉（已加入） | `coal_dust` | `COAL_DUST` | 粉碎机（煤矿） | 2 粉 → 1 煤 |
| 钻石粉（已加入） | `diamond_dust` | `DIAMOND_DUST` | 粉碎机（钻石矿） | 2 粉 → 1 钻石（持平） |
| 绿宝石粉（已加入） | `emerald_dust` | `EMERALD_DUST` | 粉碎机（绿宝石矿） | 2 粉 → 1 绿宝石（持平） |
| 青金石粉（已加入） | `lapis_dust` | `LAPIS_DUST` | 粉碎机（青金石矿，8 粉） | 2 粉 → 1 青金石（净 4 个） |
| 石英粉（已加入） | `quartz_dust` | `QUARTZ_DUST` | 粉碎机（下界石英矿） | 2 粉 → 1 石英（持平） |

> **可裁剪**：如果不想做 18 种粉，保留模组 10 种 + 铁/金 2 种即可，
> 宝石粉（钻石/绿宝石/青金石/石英）和煤粉可以后补。
>
> **红石矿不进粉系统**：粉碎机直接产 6 红石（原版掉 4~5），因为它本身就是粉。
>
> **翻倍边界**：只有铁、金翻倍；宝石类都是 2:1 压回，净产出持平，不会让钻石翻倍。

### 5.3 钢粉（1）

| 中文 | id | Java 常量 | 来源 | 用途 |
| --- | --- | --- | --- | --- |
| 钢粉（已加入） | `steel_dust` | `STEEL_DUST` | 钢锭粉碎 | 合金/构件配方 |
| 湮灭合金粉（已加入） | `annihilation_alloy_dust` | `ANNIHILATION_ALLOY_DUST` | 湮灭合金锭粉碎 | 合金/构件配方 |

> 钢/合金粉目前只作为“粉形态”存在，具体配方等到对应机器实现时再定。

> **v1.9 配方状态**：18 种金属粉（含原版铁粉/金粉）已提供 1:1 熔炉冶炼配方；
> 铀粉没有对应金属锭，暂不生成；宝石粉/煤粉仍待后续压回配方。

```python
# 24 种粉：17 金属/合金 + 7 原版来源
DUST_IDS = [
    "copper_dust", "tin_dust", "silver_dust", "aluminium_dust", "lead_dust",
    "nickel_dust", "chromium_dust", "tungsten_dust", "uranium_dust", "lithium_dust",
    "steel_dust", "aluminium_copper_dust", "nichrome_dust", "tungsten_steel_dust",
    "basic_alloy_dust", "advanced_alloy_dust", "annihilation_alloy_dust",
    "iron_dust", "gold_dust", "coal_dust", "diamond_dust", "emerald_dust",
    "lapis_dust", "quartz_dust",
]
```

## 6. 板材（17 个物品）

| 中文 | id | Java 常量 | 来源 | 用途 |
| --- | --- | --- | --- | --- |
| 铜板（已加入） | `copper_plate` | `COPPER_PLATE` | 锻造锤 / 压板机 | 电路板 |
| 铁板（已加入） | `iron_plate` | `IRON_PLATE` | 锻造锤 / 压板机 | 铁外壳、粉碎机 |
| 金板（已加入） | `gold_plate` | `GOLD_PLATE` | 锻造锤 / 压板机 | 电路、接触件（抗氧化） |
| 锡板（已加入） | `tin_plate` | `TIN_PLATE` | 锻造锤 / 压板机 | 电路板、罐体 |
| 银板（已加入） | `silver_plate` | `SILVER_PLATE` | 锻造锤 / 压板机 | 电池、真空管 |
| 铝板（已加入） | `aluminium_plate` | `ALUMINIUM_PLATE` | 锻造锤 / 压板机 | 轻质外壳 |
| 铅板（已加入） | `lead_plate` | `LEAD_PLATE` | 锻造锤 / 压板机 | 裂变堆屏蔽 |
| 锂板（已加入） | `lithium_plate` | `LITHIUM_PLATE` | 锻造锤 / 压板机 | 电池 |
| 钢板（已加入） | `steel_plate` | `STEEL_PLATE` | **压板机** | 钢外壳 |
| 镍板（已加入） | `nickel_plate` | `NICKEL_PLATE` | 锻造锤 / 压板机 | 耐热构件 |
| 铬板（已加入） | `chromium_plate` | `CHROMIUM_PLATE` | 锻造锤 / 压板机 | 镀层、反射件 |
| 钨板（已加入） | `tungsten_plate` | `TUNGSTEN_PLATE` | **压板机** | 托卡马克第一壁 |
| 湮灭合金板（已加入） | `annihilation_alloy_plate` | `ANNIHILATION_ALLOY_PLATE` | **压板机** | 终局构件 |

> 10 种软/中软金属（铜/铁/金/锡/银/铝/铅/锂/镍/铬）可以用锻造锤敲；
> 其余 10 种（钢/镍/铬/钨 + 6 种合金）必须用压板机。当前工程只为这 8 种生成锤板配方。

```python
# 18 种板材
PLATE_IDS = [
    "copper_plate", "iron_plate", "gold_plate", "tin_plate", "silver_plate", "aluminium_plate",
    "lead_plate", "lithium_plate", "steel_plate", "nickel_plate", "chromium_plate",
    "tungsten_plate", "aluminium_copper_plate", "nichrome_plate", "tungsten_steel_plate",
    "basic_alloy_plate", "advanced_alloy_plate", "annihilation_alloy_plate",
]
```

### 7.1 齿轮（9 个已加入）

所有软/中软金属都可用锉刀锉出齿轮：**十字 4 个对应金属锭 + 1 把锉刀 → 1 齿轮**。

| 中文 | id | Java 常量 | 材质 |
| --- | --- | --- | --- |
| 铜齿轮（已加入） | `copper_gear` | `COPPER_GEAR` | 铜锭 |
| 锡齿轮（已加入） | `tin_gear` | `TIN_GEAR` | 锡锭 |
| 银齿轮（已加入） | `silver_gear` | `SILVER_GEAR` | 银锭 |
| 铝齿轮（已加入） | `aluminium_gear` | `ALUMINIUM_GEAR` | 铝锭 |
| 铅齿轮（已加入） | `lead_gear` | `LEAD_GEAR` | 铅锭 |
| 镍齿轮（已加入） | `nickel_gear` | `NICKEL_GEAR` | 镍锭 |
| 铬齿轮（已加入） | `chromium_gear` | `CHROMIUM_GEAR` | 铬锭 |
| 锂齿轮（已加入） | `lithium_gear` | `LITHIUM_GEAR` | 锂锭 |
| 金齿轮（已加入） | `gold_gear` | `GOLD_GEAR` | 金锭（原版） |

> **v1.9 状态**：9 种已加十字配方；另外 8 种（钨/钢/6 种合金）缺配方，见第一部分 7.1b。
>
> 机器配方里的“齿轮”直接指定具体材质，不再使用共享标签。

## 8. 工具（1 个已加入）

| 中文 | id | Java 常量 | 类型 | 合成 | 备注 |
| --- | --- | --- | --- | --- | --- |
| 锻造锤（已加入） | `forging_hammer` | `FORGING_HAMMER` | 工具 | 5 铁锭 + 2 木棍（III/ISI/ S） | 耐久 1000，每次合成 -1 |

> 锉刀已注册但缺贴图，见第一部分 8.1。

## 10. 湮灭物质链（4 个）

| 中文 | id | Java 常量 | 类型 | 来源 | 状态 |
| --- | --- | --- | --- | --- | --- |
| 湮灭物质粒（已加入） | `annihilation_nugget` | `ANNIHILATION_NUGGET` | 物品 | 湮灭反应腔 | 已加入 |
| 湮灭物质锭（已加入） | `annihilation_ingot` | `ANNIHILATION_INGOT` | 物品 | 9 粒 | 已加入 |
| 湮灭物质块（已加入） | `annihilation_block` | `ANNIHILATION_BLOCK` | 方块 | 9 锭 | 已加入 |
| 湮灭奇点（已加入） | `annihilation_singularity` | `ANNIHILATION_SINGULARITY` | 物品 | 奇点压制机 | 已加入 |

> 物质团 / 反物质团缺贴图，见第一部分 10.2。

## 附：不在本表里的东西

- **原版物品**：煤、铁锭/铁块、金锭、红石、石英、玻璃、黏土、黑曜石、活塞、高炉、下界合金、末影珍珠/水晶、冰类——直接用 `minecraft:` 命名空间。
- **已删除的旧设定**：残渣、灰烬、湮灭矿石、青铜、不锈钢、套件——不要再注册。
- **标签**：`annihilation:compressible`（可压缩）、`annihilation:antimatter`（反物质系）需要单独写 tag 文件，不占物品位。

## 命名注意

1. **方块与 BlockItem 必须同 id**：`annihilation:thermal_generator` 同时是 Block 和 Item 的注册名；代码里建议 `THERMAL_GENERATOR`（Block）+ `THERMAL_GENERATOR_ITEM`（BlockItem）。
2. **不要用 `_block` 后缀**给机器起名（会和"材料块"混淆）；材料块只有 `annihilation_block`、`steel_block`。
3. **等级用 `_2/_3/_4` 后缀**，不要用 `_mk2`（机器才用 `_mk2/_mk3`）。
4. 物品 id 一旦进存档就不能改，注册前先把这张表定死。

---

## 附录：废弃合金（旧设计）

> 以下合金已在 v1.10 取消；代码暂未移除，仅作历史记录。

| 合金 | 锭 | 粒 | 块 | 板 | 粉 | 齿轮 | 线圈 |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 铝铜合金 | `aluminium_copper_ingot` | `aluminium_copper_nugget` | `aluminium_copper_block` | `aluminium_copper_plate` | `aluminium_copper_dust` | `aluminium_copper_gear` | `aluminium_copper_coil` |
| 镍铬合金 | `nichrome_ingot` | `nichrome_nugget` | `nichrome_block` | `nichrome_plate` | `nichrome_dust` | `nichrome_gear` | `nichrome_coil` |
| 钨钢 | `tungsten_steel_ingot` | `tungsten_steel_nugget` | `tungsten_steel_block` | `tungsten_steel_plate` | `tungsten_steel_dust` | `tungsten_steel_gear` | `tungsten_steel_coil` |
| 基础合金 | `basic_alloy_ingot` | `basic_alloy_nugget` | `basic_alloy_block` | `basic_alloy_plate` | `basic_alloy_dust` | `basic_alloy_gear` | `basic_alloy_coil` |
| 高级合金 | `advanced_alloy_ingot` | `advanced_alloy_nugget` | `advanced_alloy_block` | `advanced_alloy_plate` | `advanced_alloy_dust` | `advanced_alloy_gear` | `advanced_alloy_coil` |

> 这些 id 仍然注册在代码里，但不再属于设计目标。