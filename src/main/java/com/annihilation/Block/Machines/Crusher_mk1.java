package com.annihilation.Block.Machines;

import com.annihilation.Block.Machines.Entity.Crusher_mk1_BlockEntity;
import com.annihilation.registry.ModBlockEntities;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.util.ActionResult;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class Crusher_mk1 extends BlockWithEntity implements BlockEntityProvider {

    public Crusher_mk1(Settings settings){
        super(settings);
    }
    /* 设置解编码器 */
    public static final MapCodec<Crusher_mk1> CODEC = createCodec(Crusher_mk1::new);

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }
    //设置碰撞箱
    public static final VoxelShape SHAPE = Block.createCuboidShape(0,0,0,16,16,16);

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context){
        return SHAPE;
    }
    //设置渲染
    @Override
    protected BlockRenderType getRenderType(BlockState state){
        return BlockRenderType.MODEL;
    }
    //设置状态改变
    @Override
    protected void onStateReplaced(BlockState state, World world,BlockPos pos,BlockState newState,boolean moved){
        if (state.getBlock() != newState.getBlock()) {
            BlockEntity blockEntity = world.getBlockEntity(pos);
            if (blockEntity instanceof Crusher_mk1_BlockEntity) {
                ItemScatterer.spawn(world, pos, (Crusher_mk1_BlockEntity) blockEntity);
                world.updateComparators(pos, this);
            }
        }
        super.onStateReplaced(state, world, pos, newState, moved);
    }
    //设置使用方法
    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit){
        if (!world.isClient()){
            NamedScreenHandlerFactory screenHandlerFactory = (Crusher_mk1_BlockEntity) world.getBlockEntity(pos);
            if (screenHandlerFactory != null) {
                player.openHandledScreen(screenHandlerFactory);
            }
        }
        return ActionResult.SUCCESS;
    }
    //设置Ticker
    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type){
        return validateTicker(type, ModBlockEntities.CRUSHER_MK1_BLOCK_ENTITY,
                (world1, pos, state1, blockEntity) -> blockEntity.tick(world1, pos, state1));
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new Crusher_mk1_BlockEntity(pos, state);
    }
}
