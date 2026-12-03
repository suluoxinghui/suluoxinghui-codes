package com.annihilation.registry;

import com.annihilation.Annihilation;
import com.annihilation.Block.Machines.Entity.Crusher_mk1_BlockEntity;
import com.annihilation.Block.Machines.Entity.Furnace_generator_BlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import team.reborn.energy.api.EnergyStorage;

public final class ModBlockEntities {

    public static final BlockEntityType<Crusher_mk1_BlockEntity> CRUSHER_MK1_BLOCK_ENTITY =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Annihilation.id("crusher_mk1"),
                    FabricBlockEntityTypeBuilder.create(
                            Crusher_mk1_BlockEntity::new,
                            ModMachines.CRUSHER_MK1
                    ).build());

    public static final BlockEntityType<Furnace_generator_BlockEntity> FURNACE_GENERATOR_BLOCK_ENTITY =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Annihilation.id("furnace_generator"),
                    FabricBlockEntityTypeBuilder.create(
                            Furnace_generator_BlockEntity::new,
                            ModMachines.FURNACE_GENERATOR
                    ).build());

    public static void register() {
        EnergyStorage.SIDED.registerForBlockEntity(
                (blockEntity, direction) -> blockEntity,
                FURNACE_GENERATOR_BLOCK_ENTITY);
    }

    private ModBlockEntities() {
    }
}