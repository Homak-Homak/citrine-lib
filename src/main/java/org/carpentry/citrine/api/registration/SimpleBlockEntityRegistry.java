package org.carpentry.citrine.api.registration;

import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import org.carpentry.citrine.api.registration.base.SimpleRegistry;

public class SimpleBlockEntityRegistry extends SimpleRegistry<BlockEntityType<?>> {
    public SimpleBlockEntityRegistry(String modId) {
        super(Registries.BLOCK_ENTITY_TYPE, modId);
    }
}
