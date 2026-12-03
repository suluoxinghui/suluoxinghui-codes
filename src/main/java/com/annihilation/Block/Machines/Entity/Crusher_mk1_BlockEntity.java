package com.annihilation.Block.Machines.Entity;

import com.annihilation.Block.ScreenHandler.Crusher_mk1ScreenHandler;
import com.annihilation.Block.data.Crusher_mk1_Data;
import com.annihilation.inventory.ImplementedInventory;
import com.annihilation.registry.ModBlockEntities;
import com.annihilation.registry.ModBlocks;
import com.annihilation.registry.ModItems;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public class Crusher_mk1_BlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory<Crusher_mk1_Data>, ImplementedInventory {

    /** 矿石 → 粉碎产物（原型栈，产出时 copy）。红石矿直接产红石，青金石矿产 8 粉。 */
    private static final Map<Item, ItemStack> CRUSHING = createCrushingMap();

    private static Map<Item, ItemStack> createCrushingMap() {
        Map<Item, ItemStack> map = new HashMap<>();

        // 10 种模组矿
        map.put(ModBlocks.COPPER_ORE.asItem(), new ItemStack(ModItems.COPPER_DUST, 2));
        map.put(ModBlocks.TIN_ORE.asItem(), new ItemStack(ModItems.TIN_DUST, 2));
        map.put(ModBlocks.SILVER_ORE.asItem(), new ItemStack(ModItems.SILVER_DUST, 2));
        map.put(ModBlocks.ALUMINIUM_ORE.asItem(), new ItemStack(ModItems.ALUMINIUM_DUST, 2));
        map.put(ModBlocks.LEAD_ORE.asItem(), new ItemStack(ModItems.LEAD_DUST, 2));
        map.put(ModBlocks.NICKEL_ORE.asItem(), new ItemStack(ModItems.NICKEL_DUST, 2));
        map.put(ModBlocks.CHROMIUM_ORE.asItem(), new ItemStack(ModItems.CHROMIUM_DUST, 2));
        map.put(ModBlocks.TUNGSTEN_ORE.asItem(), new ItemStack(ModItems.TUNGSTEN_DUST, 2));
        map.put(ModBlocks.URANIUM_ORE.asItem(), new ItemStack(ModItems.URANIUM_DUST, 2));
        map.put(ModBlocks.LITHIUM_ORE.asItem(), new ItemStack(ModItems.LITHIUM_DUST, 2));

        // 原版矿
        map.put(Items.IRON_ORE, new ItemStack(ModItems.IRON_DUST, 2));
        map.put(Items.DEEPSLATE_IRON_ORE, new ItemStack(ModItems.IRON_DUST, 2));
        map.put(Items.GOLD_ORE, new ItemStack(ModItems.GOLD_DUST, 2));
        map.put(Items.DEEPSLATE_GOLD_ORE, new ItemStack(ModItems.GOLD_DUST, 2));
        map.put(Items.NETHER_GOLD_ORE, new ItemStack(ModItems.GOLD_DUST, 2));
        map.put(Items.COAL_ORE, new ItemStack(ModItems.COAL_DUST, 2));
        map.put(Items.DEEPSLATE_COAL_ORE, new ItemStack(ModItems.COAL_DUST, 2));
        map.put(Items.DIAMOND_ORE, new ItemStack(ModItems.DIAMOND_DUST, 2));
        map.put(Items.DEEPSLATE_DIAMOND_ORE, new ItemStack(ModItems.DIAMOND_DUST, 2));
        map.put(Items.EMERALD_ORE, new ItemStack(ModItems.EMERALD_DUST, 2));
        map.put(Items.DEEPSLATE_EMERALD_ORE, new ItemStack(ModItems.EMERALD_DUST, 2));
        map.put(Items.LAPIS_ORE, new ItemStack(ModItems.LAPIS_DUST, 8));
        map.put(Items.DEEPSLATE_LAPIS_ORE, new ItemStack(ModItems.LAPIS_DUST, 8));
        map.put(Items.NETHER_QUARTZ_ORE, new ItemStack(ModItems.QUARTZ_DUST, 2));
        map.put(Items.REDSTONE_ORE, new ItemStack(Items.REDSTONE, 6));
        map.put(Items.DEEPSLATE_REDSTONE_ORE, new ItemStack(Items.REDSTONE, 6));

        return map;
    }

    public Crusher_mk1_BlockEntity(BlockPos pos, BlockState state){
        super(ModBlockEntities.CRUSHER_MK1_BLOCK_ENTITY, pos, state);
        this.propertyDelegate = new PropertyDelegate() {
            @Override//获取数据
            public int get(int index) {
                return switch (index){
                    case 0 -> Crusher_mk1_BlockEntity.this.progress;
                    case 1 -> Crusher_mk1_BlockEntity.this.maxProgress;
                    default -> 0;
                };
            }

            @Override//设置数据
            public void set(int index, int value) {
                switch (index){
                    case 0 -> Crusher_mk1_BlockEntity.this.progress = value;
                    case 1 -> Crusher_mk1_BlockEntity.this.maxProgress = value;
                }
            }

            @Override//设置数据的数量
            public int size() {
                return 2;
            }
        };
    }

    @Override
    public DefaultedList<ItemStack> getItems() {
        return this.inventory;//返回物品槽列表
    }

    @Override
    public Text getDisplayName() {
        return Text.translatable("container.crusher_mk1");//显示在GUI上的名字
    }

    @Nullable
    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new Crusher_mk1ScreenHandler(syncId, playerInventory, this);
    }

    @Override
    public Crusher_mk1_Data getScreenOpeningData(ServerPlayerEntity player) {
        return new Crusher_mk1_Data(pos);//返回数据类
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup){
        super.writeNbt(nbt,registryLookup);
        Inventories.writeNbt(nbt,this.inventory,registryLookup);
        nbt.putInt("crusher_mk1", progress);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        Inventories.readNbt(nbt, this.inventory, registryLookup);
        progress = nbt.getInt("crusher_mk1");
    }

    @Override
    public int getMaxCountPerStack(){
        return 64;//物品槽中物品最大数量
    }

    public void tick(World world,BlockPos pos,BlockState state){
        if (world.isClient()){
            return;
        }
        if (hasRecipe()) {
            increaseCraftProgress();
            markDirty(world, pos, state);

            if (hasCraftingFinished()) {
                craftItem();
                resetProgress();
            }
        } else {
            resetProgress();
        }
    }

    /** 输入槽有可粉碎的矿石，且产物能放进输出槽。 */
    private boolean hasRecipe() {
        ItemStack input = getStack(INPUT_SLOT);
        if (input.isEmpty()) {
            return false;
        }

        ItemStack result = CRUSHING.get(input.getItem());
        if (result == null) {
            return false;
        }

        ItemStack output = getStack(OUTPUT_SLOT);
        return output.isEmpty()
                || (ItemStack.areItemsAndComponentsEqual(output, result)
                && output.getCount() + result.getCount() <= getMaxCountPerStack());
    }

    //增加加工进度
    private void increaseCraftProgress() {
        this.progress++;
    }
    //判断加工进度
    private boolean hasCraftingFinished() {
        return this.progress >= this.maxProgress;
    }

    private void craftItem() {
        ItemStack input = getStack(INPUT_SLOT);
        ItemStack result = CRUSHING.get(input.getItem()).copy();

        ItemStack output = getStack(OUTPUT_SLOT);
        if (output.isEmpty()) {
            setStack(OUTPUT_SLOT, result);
        } else {
            output.increment(result.getCount());
        }
        removeStack(INPUT_SLOT, 1);
    }
    //重置加工进度
    private void resetProgress() {
        this.progress = 0;
    }

    //创建物品槽，数字代表槽位数
    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(2,ItemStack.EMPTY);
    //两个槽位的索引
    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;
    //设置加工进度
    protected final PropertyDelegate propertyDelegate;
    private int progress = 0;
    private int maxProgress = 100;

    public PropertyDelegate getPropertyDelegate() {
        return this.propertyDelegate;
    }

    @Override
    public boolean canPlayerUse(PlayerEntity player) {
        return player.getBlockPos().isWithinDistance(getPos(), 8.0);
    }
}
