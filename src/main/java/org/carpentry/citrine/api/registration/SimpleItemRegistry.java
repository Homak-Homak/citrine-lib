package org.carpentry.citrine.api.registration;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import org.carpentry.citrine.api.registration.base.SimpleRegistry;

public class SimpleItemRegistry extends SimpleRegistry<Item> {
    public SimpleItemRegistry(String modId) {
        super(Registries.ITEM, modId);
    }
}
