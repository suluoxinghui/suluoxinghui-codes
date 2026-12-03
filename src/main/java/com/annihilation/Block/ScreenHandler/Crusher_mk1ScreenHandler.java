package com.annihilation.Block.ScreenHandler;

import com.annihilation.Block.Machines.Entity.Crusher_mk1_BlockEntity;
import com.annihilation.Block.data.Crusher_mk1_Data;
import com.annihilation.registry.ModBlockEntities;
import com.annihilation.registry.ModScreenHandlers;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public class Crusher_mk1ScreenHandler extends ScreenHandler {
    public Crusher_mk1ScreenHandler(int syncId, PlayerInventory playerInventory, Crusher_mk1_Data data) {
        this(syncId, playerInventory,
                data.getBlockEntity(ModBlockEntities.CRUSHER_MK1_BLOCK_ENTITY, playerInventory.player));
    }

    private final Inventory inventory;//物品栏
    private final PropertyDelegate propertyDelegate;//加工进度同步
    public final Crusher_mk1_BlockEntity blockEntity;//方块实体

    public Crusher_mk1ScreenHandler(int syncId, PlayerInventory playerInventory, Crusher_mk1_BlockEntity blockEntity) {
        super(ModScreenHandlers.CRUSHER_MK_1_SCREEN_HANDLER, syncId);
        checkSize(blockEntity, 2);
        this.inventory = blockEntity;
        inventory.onOpen(playerInventory.player);

        this.propertyDelegate = blockEntity.getPropertyDelegate();
        this.blockEntity = blockEntity;

        this.addSlot(new Slot(inventory, 0, 80, 11));//两个槽位，第二个参数是索引值，后面两个起始坐标
        this.addSlot(new Slot(inventory, 1, 80, 59));

        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);

        addProperties(propertyDelegate);
    }

    private void addPlayerHotbar(PlayerInventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }

    private void addPlayerInventory(PlayerInventory playerInventory) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.addSlot(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int slot) {
        ItemStack newStack = ItemStack.EMPTY;
        Slot invSlot = this.slots.get(slot);
        if (invSlot != null && invSlot.hasStack()) {
            ItemStack originalStack = invSlot.getStack();
            newStack = originalStack.copy();
            if (slot < this.inventory.size()) {
                if (!this.insertItem(originalStack, this.inventory.size(), this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.insertItem(originalStack, 0, this.inventory.size(), false)) {
                return ItemStack.EMPTY;
            }

            if (originalStack.isEmpty()) {
                invSlot.setStack(ItemStack.EMPTY);
            } else {
                invSlot.markDirty();
            }
        }
        return newStack;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return this.inventory.canPlayerUse(player);
    }

    public boolean isCrafting() {
        return propertyDelegate.get(0) > 0;
    }

    public boolean isRaining() {
        return blockEntity.getWorld().isRaining();
    }

    public int getScaledProgress() {
        int progress = propertyDelegate.get(0);
        int maxProgress = propertyDelegate.get(1);
        int progressArrowSize = 26;
        return maxProgress != 0 && progress != 0 ? progress * progressArrowSize / maxProgress : 0;
    }
}
