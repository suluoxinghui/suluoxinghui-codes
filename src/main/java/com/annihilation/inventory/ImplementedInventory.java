package com.annihilation.inventory;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.Nullable;

/**
 * A simple {@code Container} implementation with only default methods + an item list getter.
 *
 * @author Juuz
 */
public interface ImplementedInventory extends SidedInventory {

    /**
     * Retrieves the item list of this container.
     * Must return the same instance every time it's called.
     */
    DefaultedList<ItemStack> getItems();
    
    /**
     * Creates a container from the item list.
     */
    static ImplementedInventory of(DefaultedList<ItemStack> items) {
        return () -> items;
    }
    
    /**
     * Creates a new container with the specified size.
     */
    static ImplementedInventory ofSize(int size) {
        return of(DefaultedList.ofSize(size, ItemStack.EMPTY));
    }
    
    /**
     * Returns the container size.
     */
    @Override
    default int[] getAvailableSlots(Direction side){
        int[] result = new int[getItems().size()];
        for (int i = 0; i < result.length; i++){
            result[i] = i;
        }
        return result;
    }

    @Override
    default boolean canInsert(int slot, ItemStack stack, @Nullable Direction side){
        return true;
    }

    @Override
    default boolean canExtract(int slot,ItemStack stack,Direction side){
        return true;
    }

    @Override
    default int size(){
        return getItems().size();
    }
    /**
     * Checks if the container is empty.
     * @return true if this container has only empty stacks, false otherwise.
     */
    @Override
    default boolean isEmpty() {
        for (int i = 0; i < size(); i++) {
            ItemStack stack = getStack(i);
            if (!stack.isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Retrieves the item in the slot.
     */
    @Override
    default ItemStack getStack(int slot) {
        return getItems().get(slot);
    }
    
    /**
     * Removes items from a container slot.
     * @param slot  The slot to remove from.
     * @param count How many items to remove. If there are less items in the slot than what are requested,
     *              takes all items in that slot.
     */
    @Override
    default ItemStack removeStack(int slot, int count) {
        ItemStack result = Inventories.splitStack(getItems(), slot, count);
        if (!result.isEmpty()) {
            markDirty();
        }
        return result;
    }
    
    /**
     * Removes all items from a container slot.
     * @param slot The slot to remove from.
     */
    @Override
    default ItemStack removeStack(int slot) {
        return Inventories.removeStack(getItems(), slot);
    }
    
    /**
     * Replaces the current stack in a container slot with the provided stack.
     * @param slot  The container slot of which to replace the itemstack.
     * @param stack The replacing itemstack. If the stack is too big for
     *              this container ({@link Inventory#getMaxCountPerStack()}),
     *              it gets resized to this container's maximum amount.
     */
    @Override
    default void setStack(int slot, ItemStack stack) {
        int max = getMaxCountPerStack();
        if (stack.getCount() > max) {
            stack.setCount(max);
        }
        getItems().set(slot, stack);
        markDirty();
    }
    
    /**
     * Clears the container.
     */
    @Override
    default void clear() {
        getItems().clear();
    }
    
    /**
     * Marks the state as dirty.
     * Must be called after changes in the container, so that the game can properly save
     * the container contents and notify neighboring blocks of container changes.
     */ 
    @Override
    default void markDirty() {
        // Override if you want behavior.
    }
    
    /**
     * @return true if the player can use the container, false otherwise.
     */
    @Override
    default boolean canPlayerUse(PlayerEntity player) {
        return true;
    }
}