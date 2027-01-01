package org.carpentry.citrine.api.util;

import net.minecraft.item.ItemStack;

import java.util.Map;

public interface KeptStacksHolder {
    Map<Integer, ItemStack> citrine$getKeptStacks();
}
