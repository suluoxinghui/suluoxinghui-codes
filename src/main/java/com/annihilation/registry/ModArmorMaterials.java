package com.annihilation.registry;

import com.annihilation.Annihilation;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * 护甲材料。
 *
 * 1.16.5 里 ArmorMaterial 是一个接口，可以直接用枚举实现；
 * 1.21.1 里它变成了 record，而且必须先作为独立注册项注册到 Registries.ARMOR_MATERIAL，
 * 再用 RegistryEntry 交给 ArmorItem 引用。
 *
 * 数值沿用 1.16.5 的设计：
 * - 每件护甲值 10、附魔倍率 10000、韧性 1.0、击退抗性 1.0；
 * - 耐久倍率 0（ArmorItem.Type.getMaxDamage(0)）＝ 不可破坏。
 */
public final class ModArmorMaterials {

    public static final RegistryEntry<ArmorMaterial> ANNIHILATION_INGOT = Registry.registerReference(
            Registries.ARMOR_MATERIAL,
            Annihilation.id("annihilation_ingot"),
            new ArmorMaterial(
                    defenseMap(),
                    10000,
                    SoundEvents.ITEM_ARMOR_EQUIP_LEATHER,
                    () -> Ingredient.ofItems(ModItems.ANNIHILATION_NUGGET),
                    List.of(new ArmorMaterial.Layer(Annihilation.id("annihilation_ingot"))),
                    1.0F,
                    1.0F));

    private static Map<ArmorItem.Type, Integer> defenseMap() {
        Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
        defense.put(ArmorItem.Type.BOOTS, 10);
        defense.put(ArmorItem.Type.LEGGINGS, 10);
        defense.put(ArmorItem.Type.CHESTPLATE, 10);
        defense.put(ArmorItem.Type.HELMET, 10);
        return defense;
    }

    private ModArmorMaterials() {
    }
}
