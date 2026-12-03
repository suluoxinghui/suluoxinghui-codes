package com.annihilation.Block.data;

import com.annihilation.Block.BlockPosPayload;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.math.BlockPos;

public record Furnace_generator_Data(BlockPos pos) implements BlockPosPayload {
    public static final PacketCodec<RegistryByteBuf,Furnace_generator_Data> CODEC=
            PacketCodec.tuple(BlockPos.PACKET_CODEC,Furnace_generator_Data::pos,Furnace_generator_Data::new);
}