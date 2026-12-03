package com.annihilation.registry;

import com.annihilation.Annihilation;
import com.annihilation.item.CraftingToolItem;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import java.util.ArrayList;
import java.util.List;

/**
 * 所有物品的注册。
 *
 * 1.21.1 与 1.16.5 的写法差别：
 * - 创造模式标签页不再由 Item.Settings.group(...) 指定，改为在 ModItemGroups 里
 *   通过 ItemGroupEvents 把物品加进对应标签页；
 * - Registry.ITEM / Registry.BLOCK 改成 Registries.ITEM / Registries.BLOCK；
 * - 护甲材料 ArmorMaterial 是独立注册项，用 RegistryEntry 引用，见 ModArmorMaterials。
 *
 * 约定：
 * - 字段名 = id 的大写形式（如 copper_ingot → COPPER_INGOT）。
 * - 字段只负责“创建”，真正的 Registry.register 在 register() 里做，
 *   注册顺序同时决定创造模式标签页里的排列顺序。
 */
public final class ModItems {

    public static final List<Item> MATERIALS_ENTRIES = new ArrayList<>();
    public static final List<Item> COMBAT_ENTRIES = new ArrayList<>();
    public static final List<Item> TOOLS_ENTRIES = new ArrayList<>();
    public static final List<Item> ITEMS = new ArrayList<>();

    public static final Item ANNIHILATION_SINGULARITY = new Item(new Item.Settings());

    public static final Item ANNIHILATION_NUGGET = new Item(new Item.Settings());

    public static final Item ANNIHILATION_INGOT = new Item(new Item.Settings());

    public static final Item MASS_CLUMP = new Item(new Item.Settings());

    public static final Item ANTIMATTER_CLUMP = new Item(new Item.Settings());

    public static final Item COPPER_INGOT = new Item(new Item.Settings());

    public static final Item TIN_INGOT = new Item(new Item.Settings());

    public static final Item SILVER_INGOT = new Item(new Item.Settings());

    public static final Item ALUMINIUM_INGOT = new Item(new Item.Settings());

    public static final Item LEAD_INGOT = new Item(new Item.Settings());

    public static final Item NICKEL_INGOT = new Item(new Item.Settings());

    public static final Item CHROMIUM_INGOT = new Item(new Item.Settings());

    public static final Item TUNGSTEN_INGOT = new Item(new Item.Settings());

    public static final Item LITHIUM_INGOT = new Item(new Item.Settings());

    public static final Item STEEL_INGOT = new Item(new Item.Settings());

    public static final Item ALUMINIUM_COPPER = new Item(new Item.Settings());

    public static final Item NICHROME = new Item(new Item.Settings());

    public static final Item TUNGSTEN_STEEL = new Item(new Item.Settings());

    public static final Item BASIC_ALLOY = new Item(new Item.Settings());

    public static final Item ADVANCED_ALLOY = new Item(new Item.Settings());

    public static final Item ANNIHILATION_ALLOY = new Item(new Item.Settings());

    public static final Item COPPER_NUGGET = new Item(new Item.Settings());

    public static final Item TIN_NUGGET = new Item(new Item.Settings());

    public static final Item SILVER_NUGGET = new Item(new Item.Settings());

    public static final Item ALUMINIUM_NUGGET = new Item(new Item.Settings());

    public static final Item LEAD_NUGGET = new Item(new Item.Settings());

    public static final Item NICKEL_NUGGET = new Item(new Item.Settings());

    public static final Item CHROMIUM_NUGGET = new Item(new Item.Settings());

    public static final Item TUNGSTEN_NUGGET = new Item(new Item.Settings());

    public static final Item LITHIUM_NUGGET = new Item(new Item.Settings());

    public static final Item STEEL_NUGGET = new Item(new Item.Settings());

    public static final Item ALUMINIUM_COPPER_NUGGET = new Item(new Item.Settings());

    public static final Item NICHROME_NUGGET = new Item(new Item.Settings());

    public static final Item TUNGSTEN_STEEL_NUGGET = new Item(new Item.Settings());

    public static final Item BASIC_ALLOY_NUGGET = new Item(new Item.Settings());

    public static final Item ADVANCED_ALLOY_NUGGET = new Item(new Item.Settings());

    public static final Item ANNIHILATION_ALLOY_NUGGET = new Item(new Item.Settings());

    public static final Item COPPER_DUST = new Item(new Item.Settings());

    public static final Item TIN_DUST = new Item(new Item.Settings());

    public static final Item SILVER_DUST = new Item(new Item.Settings());

    public static final Item ALUMINIUM_DUST = new Item(new Item.Settings());

    public static final Item LEAD_DUST = new Item(new Item.Settings());

    public static final Item NICKEL_DUST = new Item(new Item.Settings());

    public static final Item CHROMIUM_DUST = new Item(new Item.Settings());

    public static final Item TUNGSTEN_DUST = new Item(new Item.Settings());

    public static final Item URANIUM_DUST = new Item(new Item.Settings());

    public static final Item LITHIUM_DUST = new Item(new Item.Settings());

    public static final Item STEEL_DUST = new Item(new Item.Settings());

    public static final Item ALUMINIUM_COPPER_DUST = new Item(new Item.Settings());

    public static final Item NICHROME_DUST = new Item(new Item.Settings());

    public static final Item TUNGSTEN_STEEL_DUST = new Item(new Item.Settings());

    public static final Item BASIC_ALLOY_DUST = new Item(new Item.Settings());

    public static final Item ADVANCED_ALLOY_DUST = new Item(new Item.Settings());

    public static final Item ANNIHILATION_ALLOY_DUST = new Item(new Item.Settings());

    public static final Item IRON_DUST = new Item(new Item.Settings());

    public static final Item GOLD_DUST = new Item(new Item.Settings());

    public static final Item COAL_DUST = new Item(new Item.Settings());

    public static final Item DIAMOND_DUST = new Item(new Item.Settings());

    public static final Item EMERALD_DUST = new Item(new Item.Settings());

    public static final Item LAPIS_DUST = new Item(new Item.Settings());

    public static final Item QUARTZ_DUST = new Item(new Item.Settings());

    public static final Item COPPER_PLATE = new Item(new Item.Settings());

    public static final Item IRON_PLATE = new Item(new Item.Settings());

    public static final Item GOLD_PLATE = new Item(new Item.Settings());

    public static final Item TIN_PLATE = new Item(new Item.Settings());

    public static final Item SILVER_PLATE = new Item(new Item.Settings());

    public static final Item ALUMINIUM_PLATE = new Item(new Item.Settings());

    public static final Item LEAD_PLATE = new Item(new Item.Settings());

    public static final Item LITHIUM_PLATE = new Item(new Item.Settings());

    public static final Item STEEL_PLATE = new Item(new Item.Settings());

    public static final Item NICKEL_PLATE = new Item(new Item.Settings());

    public static final Item CHROMIUM_PLATE = new Item(new Item.Settings());

    public static final Item TUNGSTEN_PLATE = new Item(new Item.Settings());

    public static final Item ALUMINIUM_COPPER_PLATE = new Item(new Item.Settings());

    public static final Item NICHROME_PLATE = new Item(new Item.Settings());

    public static final Item TUNGSTEN_STEEL_PLATE = new Item(new Item.Settings());

    public static final Item BASIC_ALLOY_PLATE = new Item(new Item.Settings());

    public static final Item ADVANCED_ALLOY_PLATE = new Item(new Item.Settings());

    public static final Item ANNIHILATION_ALLOY_PLATE = new Item(new Item.Settings());

    public static final Item COPPER_GEAR = new Item(new Item.Settings());

    public static final Item TIN_GEAR = new Item(new Item.Settings());

    public static final Item SILVER_GEAR = new Item(new Item.Settings());

    public static final Item ALUMINIUM_GEAR = new Item(new Item.Settings());

    public static final Item LEAD_GEAR = new Item(new Item.Settings());

    public static final Item NICKEL_GEAR = new Item(new Item.Settings());

    public static final Item CHROMIUM_GEAR = new Item(new Item.Settings());

    public static final Item TUNGSTEN_GEAR = new Item(new Item.Settings());

    public static final Item LITHIUM_GEAR = new Item(new Item.Settings());

    public static final Item STEEL_GEAR = new Item(new Item.Settings());

    public static final Item GOLD_GEAR = new Item(new Item.Settings());

    public static final Item ALUMINIUM_COPPER_GEAR = new Item(new Item.Settings());

    public static final Item NICHROME_GEAR = new Item(new Item.Settings());

    public static final Item TUNGSTEN_STEEL_GEAR = new Item(new Item.Settings());

    public static final Item BASIC_ALLOY_GEAR = new Item(new Item.Settings());

    public static final Item ADVANCED_ALLOY_GEAR = new Item(new Item.Settings());

    public static final Item ANNIHILATION_ALLOY_GEAR = new Item(new Item.Settings());

    public static final Item ANNIHILATION_BOOTS = new ArmorItem(ModArmorMaterials.ANNIHILATION_INGOT, ArmorItem.Type.BOOTS,
            new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(0)));

    public static final Item ANNIHILATION_LEGGINGS = new ArmorItem(ModArmorMaterials.ANNIHILATION_INGOT, ArmorItem.Type.LEGGINGS,
            new Item.Settings().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(0)));

    public static final Item ANNIHILATION_CHESTPLATE = new ArmorItem(ModArmorMaterials.ANNIHILATION_INGOT, ArmorItem.Type.CHESTPLATE,
            new Item.Settings().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(0)));

    public static final Item ANNIHILATION_HELMET = new ArmorItem(ModArmorMaterials.ANNIHILATION_INGOT, ArmorItem.Type.HELMET,
            new Item.Settings().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(0)));

    public static final Item FORGING_HAMMER = new CraftingToolItem(1, new Item.Settings().maxDamage(1000));

    public static final Item FILE = new CraftingToolItem(1, new Item.Settings().maxDamage(1000));

    public static final Item PLIERS = new CraftingToolItem(1,new Item.Settings().maxDamage(1000));

    public static final Item COPPER_COIL = new Item(new Item.Settings());

    public static final Item TIN_COIL = new Item(new Item.Settings());

    public static final Item SILVER_COIL = new Item(new Item.Settings());

    public static final Item ALUMINIUM_COIL = new Item(new Item.Settings());

    public static final Item LEAD_COIL = new Item(new Item.Settings());

    public static final Item NICKEL_COIL = new Item(new Item.Settings());

    public static final Item CHROMIUM_COIL = new Item(new Item.Settings());

    public static final Item TUNGSTEN_COIL = new Item(new Item.Settings());

    public static final Item LITHIUM_COIL = new Item(new Item.Settings());

    public static final Item STEEL_COIL = new Item(new Item.Settings());

    public static final Item GOLD_COIL = new Item(new Item.Settings());

    public static final Item ALUMINIUM_COPPER_COIL = new Item(new Item.Settings());

    public static final Item NICHROME_COIL = new Item(new Item.Settings());

    public static final Item TUNGSTEN_STEEL_COIL = new Item(new Item.Settings());

    public static final Item BASIC_ALLOY_COIL = new Item(new Item.Settings());

    public static final Item ADVANCED_ALLOY_COIL = new Item(new Item.Settings());

    public static final Item ANNIHILATION_ALLOY_COIL = new Item(new Item.Settings());

    public static final Item IRON_COIL = new Item(new Item.Settings());

    /* ===== 注册 ===== */

    public static void register() {
        register("annihilation_singularity", ANNIHILATION_SINGULARITY, MATERIALS_ENTRIES);
        register("annihilation_nugget", ANNIHILATION_NUGGET, MATERIALS_ENTRIES);
        register("annihilation_ingot", ANNIHILATION_INGOT, MATERIALS_ENTRIES);
        register("mass_clump", MASS_CLUMP, MATERIALS_ENTRIES);
        register("antimatter_clump", ANTIMATTER_CLUMP, MATERIALS_ENTRIES);
        register("copper_ingot", COPPER_INGOT, MATERIALS_ENTRIES);
        register("tin_ingot", TIN_INGOT, MATERIALS_ENTRIES);
        register("silver_ingot", SILVER_INGOT, MATERIALS_ENTRIES);
        register("aluminium_ingot", ALUMINIUM_INGOT, MATERIALS_ENTRIES);
        register("lead_ingot", LEAD_INGOT, MATERIALS_ENTRIES);
        register("nickel_ingot", NICKEL_INGOT, MATERIALS_ENTRIES);
        register("chromium_ingot", CHROMIUM_INGOT, MATERIALS_ENTRIES);
        register("tungsten_ingot", TUNGSTEN_INGOT, MATERIALS_ENTRIES);
        register("lithium_ingot", LITHIUM_INGOT, MATERIALS_ENTRIES);
        register("steel_ingot", STEEL_INGOT, MATERIALS_ENTRIES);
        register("aluminium_copper_ingot", ALUMINIUM_COPPER, MATERIALS_ENTRIES);
        register("nichrome_ingot", NICHROME, MATERIALS_ENTRIES);
        register("tungsten_steel_ingot", TUNGSTEN_STEEL, MATERIALS_ENTRIES);
        register("basic_alloy_ingot", BASIC_ALLOY, MATERIALS_ENTRIES);
        register("advanced_alloy_ingot", ADVANCED_ALLOY, MATERIALS_ENTRIES);
        register("annihilation_alloy_ingot", ANNIHILATION_ALLOY, MATERIALS_ENTRIES);
        register("copper_nugget", COPPER_NUGGET, MATERIALS_ENTRIES);
        register("tin_nugget", TIN_NUGGET, MATERIALS_ENTRIES);
        register("silver_nugget", SILVER_NUGGET, MATERIALS_ENTRIES);
        register("aluminium_nugget", ALUMINIUM_NUGGET, MATERIALS_ENTRIES);
        register("lead_nugget", LEAD_NUGGET, MATERIALS_ENTRIES);
        register("nickel_nugget", NICKEL_NUGGET, MATERIALS_ENTRIES);
        register("chromium_nugget", CHROMIUM_NUGGET, MATERIALS_ENTRIES);
        register("tungsten_nugget", TUNGSTEN_NUGGET, MATERIALS_ENTRIES);
        register("lithium_nugget", LITHIUM_NUGGET, MATERIALS_ENTRIES);
        register("steel_nugget", STEEL_NUGGET, MATERIALS_ENTRIES);
        register("aluminium_copper_nugget", ALUMINIUM_COPPER_NUGGET, MATERIALS_ENTRIES);
        register("nichrome_nugget", NICHROME_NUGGET, MATERIALS_ENTRIES);
        register("tungsten_steel_nugget", TUNGSTEN_STEEL_NUGGET, MATERIALS_ENTRIES);
        register("basic_alloy_nugget", BASIC_ALLOY_NUGGET, MATERIALS_ENTRIES);
        register("advanced_alloy_nugget", ADVANCED_ALLOY_NUGGET, MATERIALS_ENTRIES);
        register("annihilation_alloy_nugget", ANNIHILATION_ALLOY_NUGGET, MATERIALS_ENTRIES);
        register("copper_dust", COPPER_DUST, MATERIALS_ENTRIES);
        register("tin_dust", TIN_DUST, MATERIALS_ENTRIES);
        register("silver_dust", SILVER_DUST, MATERIALS_ENTRIES);
        register("aluminium_dust", ALUMINIUM_DUST, MATERIALS_ENTRIES);
        register("lead_dust", LEAD_DUST, MATERIALS_ENTRIES);
        register("nickel_dust", NICKEL_DUST, MATERIALS_ENTRIES);
        register("chromium_dust", CHROMIUM_DUST, MATERIALS_ENTRIES);
        register("tungsten_dust", TUNGSTEN_DUST, MATERIALS_ENTRIES);
        register("uranium_dust", URANIUM_DUST, MATERIALS_ENTRIES);
        register("lithium_dust", LITHIUM_DUST, MATERIALS_ENTRIES);
        register("iron_dust", IRON_DUST, MATERIALS_ENTRIES);
        register("gold_dust", GOLD_DUST, MATERIALS_ENTRIES);
        register("coal_dust", COAL_DUST, MATERIALS_ENTRIES);
        register("diamond_dust", DIAMOND_DUST, MATERIALS_ENTRIES);
        register("emerald_dust", EMERALD_DUST, MATERIALS_ENTRIES);
        register("lapis_dust", LAPIS_DUST, MATERIALS_ENTRIES);
        register("quartz_dust", QUARTZ_DUST, MATERIALS_ENTRIES);
        register("steel_dust", STEEL_DUST, MATERIALS_ENTRIES);
        register("aluminium_copper_dust", ALUMINIUM_COPPER_DUST, MATERIALS_ENTRIES);
        register("nichrome_dust", NICHROME_DUST, MATERIALS_ENTRIES);
        register("tungsten_steel_dust", TUNGSTEN_STEEL_DUST, MATERIALS_ENTRIES);
        register("basic_alloy_dust", BASIC_ALLOY_DUST, MATERIALS_ENTRIES);
        register("advanced_alloy_dust", ADVANCED_ALLOY_DUST, MATERIALS_ENTRIES);
        register("annihilation_alloy_dust", ANNIHILATION_ALLOY_DUST, MATERIALS_ENTRIES);
        register("copper_plate", COPPER_PLATE, MATERIALS_ENTRIES);
        register("iron_plate", IRON_PLATE, MATERIALS_ENTRIES);
        register("gold_plate", GOLD_PLATE, MATERIALS_ENTRIES);
        register("tin_plate", TIN_PLATE, MATERIALS_ENTRIES);
        register("silver_plate", SILVER_PLATE, MATERIALS_ENTRIES);
        register("aluminium_plate", ALUMINIUM_PLATE, MATERIALS_ENTRIES);
        register("lead_plate", LEAD_PLATE, MATERIALS_ENTRIES);
        register("lithium_plate", LITHIUM_PLATE, MATERIALS_ENTRIES);
        register("steel_plate", STEEL_PLATE, MATERIALS_ENTRIES);
        register("nickel_plate", NICKEL_PLATE, MATERIALS_ENTRIES);
        register("chromium_plate", CHROMIUM_PLATE, MATERIALS_ENTRIES);
        register("tungsten_plate", TUNGSTEN_PLATE, MATERIALS_ENTRIES);
        register("aluminium_copper_plate", ALUMINIUM_COPPER_PLATE, MATERIALS_ENTRIES);
        register("nichrome_plate", NICHROME_PLATE, MATERIALS_ENTRIES);
        register("tungsten_steel_plate", TUNGSTEN_STEEL_PLATE, MATERIALS_ENTRIES);
        register("basic_alloy_plate", BASIC_ALLOY_PLATE, MATERIALS_ENTRIES);
        register("advanced_alloy_plate", ADVANCED_ALLOY_PLATE, MATERIALS_ENTRIES);
        register("annihilation_alloy_plate", ANNIHILATION_ALLOY_PLATE, MATERIALS_ENTRIES);
        register("copper_gear", COPPER_GEAR, MATERIALS_ENTRIES);
        register("tin_gear", TIN_GEAR, MATERIALS_ENTRIES);
        register("silver_gear", SILVER_GEAR, MATERIALS_ENTRIES);
        register("aluminium_gear", ALUMINIUM_GEAR, MATERIALS_ENTRIES);
        register("lead_gear", LEAD_GEAR, MATERIALS_ENTRIES);
        register("nickel_gear", NICKEL_GEAR, MATERIALS_ENTRIES);
        register("chromium_gear", CHROMIUM_GEAR, MATERIALS_ENTRIES);
        register("tungsten_gear", TUNGSTEN_GEAR, MATERIALS_ENTRIES);
        register("lithium_gear", LITHIUM_GEAR, MATERIALS_ENTRIES);
        register("steel_gear", STEEL_GEAR, MATERIALS_ENTRIES);
        register("gold_gear", GOLD_GEAR, MATERIALS_ENTRIES);
        register("aluminium_copper_gear", ALUMINIUM_COPPER_GEAR, MATERIALS_ENTRIES);
        register("nichrome_gear", NICHROME_GEAR, MATERIALS_ENTRIES);
        register("tungsten_steel_gear", TUNGSTEN_STEEL_GEAR, MATERIALS_ENTRIES);
        register("basic_alloy_gear", BASIC_ALLOY_GEAR, MATERIALS_ENTRIES);
        register("advanced_alloy_gear", ADVANCED_ALLOY_GEAR, MATERIALS_ENTRIES);
        register("annihilation_alloy_gear", ANNIHILATION_ALLOY_GEAR, MATERIALS_ENTRIES);
        register("copper_coil", COPPER_COIL, MATERIALS_ENTRIES);
        register("tin_coil", TIN_COIL, MATERIALS_ENTRIES);
        register("silver_coil", SILVER_COIL, MATERIALS_ENTRIES);
        register("aluminium_coil", ALUMINIUM_COIL, MATERIALS_ENTRIES);
        register("lead_coil", LEAD_COIL, MATERIALS_ENTRIES);
        register("nickel_coil", NICKEL_COIL, MATERIALS_ENTRIES);
        register("chromium_coil", CHROMIUM_COIL, MATERIALS_ENTRIES);
        register("tungsten_coil", TUNGSTEN_COIL, MATERIALS_ENTRIES);
        register("lithium_coil", LITHIUM_COIL, MATERIALS_ENTRIES);
        register("steel_coil", STEEL_COIL, MATERIALS_ENTRIES);
        register("iron_coil", IRON_COIL, MATERIALS_ENTRIES);
        register("gold_coil", GOLD_COIL, MATERIALS_ENTRIES);
        register("aluminium_copper_coil", ALUMINIUM_COPPER_COIL, MATERIALS_ENTRIES);
        register("nichrome_coil", NICHROME_COIL, MATERIALS_ENTRIES);
        register("tungsten_steel_coil", TUNGSTEN_STEEL_COIL, MATERIALS_ENTRIES);
        register("basic_alloy_coil", BASIC_ALLOY_COIL, MATERIALS_ENTRIES);
        register("advanced_alloy_coil", ADVANCED_ALLOY_COIL, MATERIALS_ENTRIES);
        register("annihilation_alloy_coil", ANNIHILATION_ALLOY_COIL, MATERIALS_ENTRIES);
        register("forging_hammer", FORGING_HAMMER, TOOLS_ENTRIES);
        register("file", FILE, TOOLS_ENTRIES);
        register("pliers",PLIERS,TOOLS_ENTRIES);
        register("annihilation_boots", ANNIHILATION_BOOTS, COMBAT_ENTRIES);
        register("annihilation_leggings", ANNIHILATION_LEGGINGS, COMBAT_ENTRIES);
        register("annihilation_chestplate", ANNIHILATION_CHESTPLATE, COMBAT_ENTRIES);
        register("annihilation_helmet", ANNIHILATION_HELMET, COMBAT_ENTRIES);
    }

    private static void register(String name, Item item, List<Item> creativeEntries) {
        Registry.register(Registries.ITEM, Annihilation.id(name), item);
        ITEMS.add(item);
        creativeEntries.add(item);
    }

    private ModItems() {
    }
}
