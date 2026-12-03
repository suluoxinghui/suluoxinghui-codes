package com.annihilation.item;

import net.minecraft.item.Item;

/**
 * 合成用工具（锻造锤）。
 *
 * 和 1.16.5 一样：物品本身只是个普通 Item，真正的“每次合成消耗耐久”
 * 由 mixin/CraftingResultSlotMixin 在取出合成结果时处理。
 */
public class CraftingToolItem extends Item {

    private final int damagePerUse;

    public CraftingToolItem(int damagePerUse, Item.Settings settings) {
        super(settings);
        this.damagePerUse = damagePerUse;
    }

    public int getDamagePerUse() {
        return this.damagePerUse;
    }
}
