package com.annihilation.datagen;

import com.annihilation.registry.ModBlocks;
import com.annihilation.registry.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.ModelIds;
import net.minecraft.data.client.Models;
import net.minecraft.item.Item;

/**
 * 方块与物品模型：
 * - 方块：cube_all 模型 + blockstate，物品模型挂在方块模型上；
 * - 物品：全部使用 item/generated，贴图沿用 assets/annihilation/textures/item。
 */
public class ModModelsProvider extends FabricModelProvider {

    public ModModelsProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        for (Block block : ModBlocks.BLOCKS) {
            blockStateModelGenerator.registerSimpleCubeAll(block);
            blockStateModelGenerator.registerParentedItemModel(block, ModelIds.getBlockModelId(block));
        }
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        for (Item item : ModItems.ITEMS) {
            itemModelGenerator.register(item, Models.GENERATED);
        }
    }
}
