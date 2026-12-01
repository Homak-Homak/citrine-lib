package org.carpentry.citrine.api.registration;

import net.minecraft.item.ItemGroup;
import net.minecraft.registry.Registries;
import org.carpentry.citrine.api.registration.base.SimpleRegistry;

public class SimpleGroupRegistry extends SimpleRegistry<ItemGroup> {
    public SimpleGroupRegistry(String modId) {
        super(Registries.ITEM_GROUP, modId);
    }
}
