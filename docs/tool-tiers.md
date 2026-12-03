# 金属工具设计（原版五件套）

> 派生设计，不替代主大纲；数值是建议值，可调。
> 工具 = 剑 / 镐 / 斧 / 锹 / 锄，档位沿用原版 `ToolMaterial` 的挖掘等级。

---

## 1. 设计原则

1. **不是每种金属都能做工具**：太软（锡、铅、锂）的不做，避免堆出 80 把工具。
2. **档位对齐原版**：1 = 石，2 = 铁，3 = 钻石，4 = 下界合金。
3. **工具等级要和矿的等级配合**：
   - 铜工具（1）只能挖石级矿（铜/锡/铝）；
   - 钢工具（2）才能挖铁矿级（银/铅/镍/铬/铀/锂）；
   - 钨/铬/钨钢/基础合金（3）才能挖钨矿；
   - 高级合金（4）能挖所有东西。
4. **每把工具都要有取舍**：银快但脆、钨硬但慢、合金全面。

---

## 2. 档位对照

| 档位 | 等同原版 | 可挖的矿 |
| --- | --- | --- |
| 1 | 石 | 铜、锡、铝 |
| 2 | 铁 | 银、铅、镍、铬、铀、锂 |
| 3 | 钻石 | 钨、湮灭物质块 |
| 4 | 下界合金 | 全部 |

> 湮灭合金是**独立档位 5**，不参与本次重排，后面单独设计。

---

## 3. 各金属工具表

| 金属 | 档位 | 耐久 | 挖掘速度 | 攻击加成 | 附魔 | 工具 |
| --- | --- | --- | --- | --- | --- | --- |
| 铜 | 1 | 190 | 5.0 | +1.0 | 12 | 剑、镐、斧、锹、锄 |
| 铝 | 1 | 140 | 8.0 | +0.5 | 10 | 锹 |
| 银 | 1 | 120 | 7.5 | +1.5 | 22 | 剑、镐、锹 |
| 钢 | 2 | 480 | 7.0 | +2.5 | 12 | 剑、镐、斧、锹、锄 |
| 铝铜合金 | 2 | 420 | 6.5 | +2.0 | 14 | 剑、镐、斧、锹、锄 |
| 镍 | 2 | 320 | 6.5 | +2.0 | 12 | 镐、斧、剑 |
| 钨钢 | 3 | 1600 | 8.0 | +3.5 | 10 | 镐、斧、剑 |
| 基础合金 | 3 | 1400 | 8.0 | +3.0 | 12 | 剑、镐、斧、锹、锄 |
| 铬 | 3 | 1100 | 8.5 | +3.0 | 8 | 镐、斧、剑 |
| 镍铬合金 | 3 | 700 | 7.5 | +2.5 | 10 | 镐、斧、剑 |
| 钨 | 3 | 500 | 6.0 | +2.5 | 6 | 镐、斧 |
| 高级合金 | 4 | 2400 | 9.5 | +4.0 | 14 | 剑、镐、斧、锹、锄 |
| 锡 | — | — | — | — | — | 无（太软） |
| 铅 | — | — | — | — | — | 无（重且软） |
| 锂 | — | — | — | — | — | 无 |

> 攻击加成只算材料部分；剑、斧的最终伤害还要加原版基础值。
>
> **钨从 2 档挪到 3 档**：钨矿本身要 3 级镐，如果钨工具只有 2 级，就会出现“用钨镐挖不了钨矿”的尴尬。现在它和钨钢、铬同档，但耐久最低（500），体现“硬而脆”。
>
> **湮灭合金不参与这次重排**：它的工具（档位 5、无限耐久、四件套）留到后面单独设计。

---

## 4. 数量与首批建议

按上表统计（不含湮灭合金）：**43 把工具**（43 张贴图 + 43 个模型）。

| 批次 | 内容 | 数量 |
| --- | --- | --- |
| 首批（推荐） | 铜、钢、铝铜合金、基础合金、高级合金，各 5 件 | 25 |
| 第二批 | 银、铝、镍、铬、镍铬、钨钢、钨 | 18 |

如果嫌多，也可以只做**每档一把镐 + 一把剑**：
- 铜镐/铜剑、钢镐/钢剑、铬镐、钨钢剑、高级合金镐剑、湮灭合金剑。

---

## 5. 1.16.5 实现要点

### 5.1 工具材质枚举

```java
public enum ModToolMaterial implements ToolMaterial {
    COPPER(1, 190, 5.0F, 1.0F, 12, () -> Ingredient.ofItems(ModItems.COPPER_INGOT)),
    SILVER(1, 120, 7.5F, 1.5F, 22, () -> Ingredient.ofItems(ModItems.SILVER_INGOT)),
    STEEL(2, 480, 7.0F, 2.5F, 12, () -> Ingredient.ofItems(ModItems.STEEL_INGOT)),
    // ...

    private final int miningLevel;
    private final int durability;
    private final float speed;
    private final float attackDamage;
    private final int enchantability;
    private final Lazy<Ingredient> repair;

    ModToolMaterial(int miningLevel, int durability, float speed, float attackDamage,
                    int enchantability, Supplier<Ingredient> repair) { ... }

    @Override public int getDurability() { return durability; }
    @Override public float getMiningSpeedMultiplier() { return speed; }
    @Override public float getAttackDamage() { return attackDamage; }
    @Override public int getMiningLevel() { return miningLevel; }
    @Override public int getEnchantability() { return enchantability; }
    @Override public Ingredient getRepairIngredient() { return repair.get(); }
}
```

### 5.2 注册一把工具

```java
public static final Item COPPER_PICKAXE = new PickaxeItem(
        ModToolMaterial.COPPER, 1, -2.8F,
        new Item.Settings().group(ModItemGroups.TOOLS));
```

攻击速度参考原版：

| 工具 | 攻速 |
| --- | --- |
| 剑 | -2.4 |
| 镐 | -2.8 |
| 斧 | -3.0 |
| 锹 | -3.0 |
| 锄 | -3.0 |

### 5.3 物品组

建议新建一个 `TOOLS` 页签，图标用高级合金镐，避免和材料挤在一起。

### 5.4 湮灭合金：档位 5 + 无限耐久（暂缓）

> 以下内容先记录，实际设计留到后面单独进行；当前工具表不包含湮灭合金。

材质定义：

```java
ANNIHILATION_ALLOY(5, 0, 12.0F, 5.0F, 20,
        () -> Ingredient.ofItems(ModItems.ANNIHILATION_ALLOY_INGOT)),
```

两个关键点：

1. **档位 5**：`getMiningLevel()` 返回 5。原版判断是“工具等级 ≥ 方块所需等级”，所以 5 级能挖 0~4 级的一切，包括钨矿和湮灭物质块。
2. **耐久 0 = 无限**：`ToolItem` 会用 `settings.maxDamageIfAbsent(material.getDurability())`，传入 0 后 `maxDamage` 为 0，`ItemStack.isDamageable()` 返回 false，工具**永远不会掉耐久**——和护甲“不可破坏”是同一套做法。

需要注意：

- 工具没有耐久条，符合“无限耐久”的观感；
- 附魔台的“耐久”附魔对它没有意义；
- 原版标签最高只到钻石级（`needs_diamond_tool`），所以**“只有 5 级能挖”的方块不能只靠标签**。以后真要做这种方块，需要自定义 `canMine` 判断（mixin 或自定义方块类）；
- 如果哪天 `maxDamage = 0` 在某个版本里引发异常，可以改成自定义 `MiningToolItem` 子类显式 `isDamageable()` 返回 false。

---

## 6. 与矿物等级的配合

| 工具档位 | 能挖 | 挖不了 |
| --- | --- | --- |
| 铜（1） | 铜、锡、铝 | 银及以下全部 |
| 钢（2） | 银、铅、镍、铬、铀、锂 | 钨 |
| 铬 / 钨钢 / 基础合金 / 钨（3） | 钨 | — |
| 高级合金（4） | 全部 | — |

这样玩家必须经历“铜 → 钢 → 铬/钨钢 → 高级合金”的工具升级链，和时代推进一致。

---

## 7. 纹理清单

每把工具需要：

```
textures/item/<金属>_<工具>.png      例：copper_pickaxe.png
models/item/<金属>_<工具>.json       parent: item/handheld
```

注意工具模型要用 `item/handheld`，不是 `item/generated`，否则手持角度不对。

46 把工具 = 46 张 16×16 贴图；如果按首批 25 把做，就先画 25 张。
