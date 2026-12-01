package org.carpentry.citrine.api.registration;

import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import org.carpentry.citrine.api.registration.base.SimpleRegistry;

public class SimpleBlockRegistry extends SimpleRegistry<Block> {
    public SimpleBlockRegistry(String modId) {
        super(Registries.BLOCK, modId);
    }
}
