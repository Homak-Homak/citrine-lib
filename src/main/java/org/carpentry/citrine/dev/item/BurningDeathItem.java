package org.carpentry.citrine.dev.item;

import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import org.carpentry.citrine.api.item.KeepOnDeathItem;
import org.carpentry.citrine.api.item.SimpleBurningItem;

public class BurningDeathItem extends SwordItem implements SimpleBurningItem, KeepOnDeathItem {
    public BurningDeathItem(ToolMaterial toolMaterial, Settings settings) {
        super(toolMaterial, 2, -2.5f, settings);
    }

    @Override
    public int getBurnDuration() {
        return 3;
    }

    @Override
    public boolean canApplyBurn() {
        return true;
    }

    @Override
    public boolean canBeKeptOnDeath(ItemStack stack) {
        return true;
    }

    @Override
    public boolean shouldDestroyDeadStack(ItemStack stack){
        return true;
    }
}
