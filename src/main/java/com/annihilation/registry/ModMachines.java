package com.annihilation.registry;

import com.annihilation.Annihilation;
import com.annihilation.Block.Machines.Crusher_mk1;
import com.annihilation.Block.Machines.Furnace_generator;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import java.util.ArrayList;
import java.util.List;

public final class ModMachines {

    /** 只给「机器」标签页用 */
    public static final List<Item> MACHINE_ITEMS = new ArrayList<>();

    /* ===== 机器 ===== */

    public static final Block CRUSHER_MK1 = new Crusher_mk1(
            AbstractBlock.Settings.create()
                    .strength(3.5F, 6.0F)
                    .requiresTool());

    public static final Block FURNACE_GENERATOR = new Furnace_generator(
            AbstractBlock.Settings.create()
                    .strength(3.5F, 6.0F)
                    .requiresTool());

    public static void register() {
        register("crusher_mk1", CRUSHER_MK1);
        register("furnace_generator", FURNACE_GENERATOR);
    }

    private static void register(String name, Block block) {
        Registry.register(Registries.BLOCK, Annihilation.id(name), block);

        BlockItem item = new BlockItem(block, new Item.Settings());
        Registry.register(Registries.ITEM, Annihilation.id(name), item);

        // 让 datagen 的模型 / 战利品表 / 标签仍然能遍历到机器方块
        ModBlocks.BLOCKS.add(block);
        MACHINE_ITEMS.add(item);
    }

    private ModMachines() {
    }
}
