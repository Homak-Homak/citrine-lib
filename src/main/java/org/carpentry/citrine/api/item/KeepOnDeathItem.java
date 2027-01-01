package org.carpentry.citrine.api.item;

import net.minecraft.item.ItemStack;

public interface KeepOnDeathItem {

    // true = the holder keeps this stack through death, even with keepInventory off.
    default boolean canBeKeptOnDeath(ItemStack stack) {
        return false;
    }

    // true = the stack is deleted on death instead of dropping. Ignored if canBeKeptOnDeath is true
    default boolean shouldDestroyDeadStack(ItemStack stack) {
        return false;
    }
}
