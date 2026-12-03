package com.annihilation.Block.ScreenHandler;

import com.annihilation.Block.Machines.Entity.Furnace_generator_BlockEntity;
import com.annihilation.Block.data.Furnace_generator_Data;
import com.annihilation.registry.ModBlockEntities;
import com.annihilation.registry.ModScreenHandlers;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.PropertyDelegate;

public class Furnace_generatorScreenHandler extends ScreenHandler {
    public Furnace_generatorScreenHandler(int syncId, PlayerInventory playerInventory, Furnace_generator_Data data) {
        this(syncId, playerInventory,
                data.getBlockEntity(ModBlockEntities.FURNACE_GENERATOR_BLOCK_ENTITY, playerInventory.player));
    }

    private final Inventory inventory;
    private final PropertyDelegate propertyDelegate;
    public final Furnace_generator_BlockEntity blockEntity;

    public Furnace_generatorScreenHandler(int syncId, PlayerInventory playerInventory, Furnace_generator_BlockEntity blockEntity) {
        super(ModScreenHandlers.FURNACE_GENERATOR_SCREEN_HANDLER, syncId);
        checkSize(blockEntity, 1);
        this.inventory = blockEntity;
        inventory.onOpen(playerInventory.player);

        this.blockEntity = blockEntity;

        // 3 个同步字段：0 电量、1 剩余燃烧、2 总燃烧
        final int[] synced = new int[3];
        final boolean clientSide = playerInventory.player.getWorld().isClient();
        this.propertyDelegate = new PropertyDelegate() {
            @Override
            public int get(int index) {
                // 客户端读同步值，服务端读方块实体
                if (clientSide) {
                    return synced[index];
                }
                return switch (index) {
                    case 0 -> (int) blockEntity.getEnergy();
                    case 1 -> blockEntity.getBurnTime();
                    case 2 -> blockEntity.getBurnTimeTotal();
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                // 客户端收到服务端同步值
                synced[index] = value;
            }

            @Override
            public int size() {
                return 3;
            }
        };

        // 注册同步字段，客户端才收得到
        addProperties(propertyDelegate);

        // 燃料槽：对齐贴图槽位中心
        this.addSlot(new Slot(inventory, 0, 47, 33) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return FuelRegistry.INSTANCE.get(stack.getItem()) != null;
            }
        });

        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);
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

    // 当前电量（同步值）
    public int getEnergy() {
        return propertyDelegate.get(0);
    }

    // 容量上限
    public int getCapacity() {
        return (int) blockEntity.getCapacity();
    }

    // 把电量映射到 0~scale，画能量条用
    public int getEnergyScaled(int scale) {
        int amount = propertyDelegate.get(0);
        long capacity = blockEntity.getCapacity();
        return capacity == 0 ? 0 : (int) (amount * scale / capacity);
    }

    // 把燃烧进度映射到 0~scale，箭头从左到右填充
    public int getBurnProgress(int scale) {
        int total = propertyDelegate.get(2);
        int burn = propertyDelegate.get(1);
        if (total <= 0) {
            return 0;
        }
        // 已燃烧时间 = 总时长 - 剩余时长
        int elapsed = total - burn;
        return elapsed * scale / total;
    }

    // 界面读剩余燃烧
    public int getBurnTime() {
        return propertyDelegate.get(1);
    }

    // 界面读总燃烧
    public int getBurnTimeTotal() {
        return propertyDelegate.get(2);
    }
}
