package com.annihilation.Block.data;

import com.annihilation.Block.BlockPosPayload;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.math.BlockPos;

public record Crusher_mk1_Data(BlockPos pos) implements BlockPosPayload {
    public static final PacketCodec<RegistryByteBuf,Crusher_mk1_Data> CODEC=
            PacketCodec.tuple(BlockPos.PACKET_CODEC,Crusher_mk1_Data::pos,Crusher_mk1_Data::new);
}
