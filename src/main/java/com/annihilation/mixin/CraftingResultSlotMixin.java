package com.annihilation.mixin;

import com.annihilation.item.CraftingToolItem;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.screen.slot.CraftingResultSlot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 合成工具（锻造锤）耐久消耗。
 *
 * 行为与 1.16.5 版一致：
 * - HEAD：在配方材料被消耗前，找出“确实被这条配方用到的” CraftingToolItem；
 * - TAIL：把这些工具按 damagePerUse 扣耐久，然后放回合成格；
 *   耐久耗尽则播放下界物品破碎音效并让工具消失（不返还）；
 *   创造模式不扣耐久，直接放回。
 *
 * 1.21.1 的适配点：
 * - CraftingResultSlot.onTakeItem 改成 void，回调改成 CallbackInfo；
 * - 配方查询改用 CraftingRecipeInput（RecipeInputInventory#createRecipeInput）；
 * - player.world → player.getWorld()，player.abilities → player.getAbilities()；
 * - 配方管理器返回 RecipeEntry<CraftingRecipe>，用 value() 取配方本体。
 */
@Mixin(CraftingResultSlot.class)
public abstract class CraftingResultSlotMixin {

    @Shadow @Final private RecipeInputInventory input;
    @Shadow @Final private PlayerEntity player;

    @Unique private List<ItemStack> annihilation$tools;
    @Unique private List<Integer> annihilation$slots;

    @Inject(method = "onTakeItem", at = @At("HEAD"))
    private void annihilation$capture(PlayerEntity p, ItemStack result, CallbackInfo ci) {
        if (this.annihilation$tools == null) {
            this.annihilation$tools = new ArrayList<>();
            this.annihilation$slots = new ArrayList<>();
        }
        this.annihilation$tools.clear();
        this.annihilation$slots.clear();

        CraftingRecipeInput recipeInput = this.input.createRecipeInput();
        Optional<RecipeEntry<CraftingRecipe>> recipe = this.player.getWorld().getRecipeManager()
                .getFirstMatch(RecipeType.CRAFTING, recipeInput, this.player.getWorld());
        if (recipe.isEmpty()) {
            return;
        }

        for (int i = 0; i < this.input.size(); i++) {
            ItemStack stack = this.input.getStack(i);
            if (stack.isEmpty() || !(stack.getItem() instanceof CraftingToolItem)) {
                continue;
            }

            boolean used = recipe.get().value().getIngredients().stream()
                    .anyMatch(ingredient -> ingredient.test(stack));
            if (used) {
                this.annihilation$tools.add(stack.copy());
                this.annihilation$slots.add(i);
            }
        }
    }

    @Inject(method = "onTakeItem", at = @At("TAIL"))
    private void annihilation$damage(PlayerEntity p, ItemStack result, CallbackInfo ci) {
        if (this.annihilation$tools == null || this.annihilation$tools.isEmpty()) {
            return;
        }

        for (int k = 0; k < this.annihilation$tools.size(); k++) {
            ItemStack tool = this.annihilation$tools.get(k);
            int slot = this.annihilation$slots.get(k);
            int perUse = ((CraftingToolItem) tool.getItem()).getDamagePerUse();

            if (this.player.getAbilities().creativeMode) {
                this.input.setStack(slot, tool);
                continue;
            }

            int damage = tool.getDamage() + perUse;
            if (damage >= tool.getMaxDamage()) {
                this.player.getWorld().playSound(
                        this.player,
                        this.player.getBlockPos(),
                        SoundEvents.ENTITY_ITEM_BREAK,
                        SoundCategory.PLAYERS,
                        0.8F,
                        1.0F);
            } else {
                tool.setDamage(damage);
                this.input.setStack(slot, tool);
            }
        }
    }
}
