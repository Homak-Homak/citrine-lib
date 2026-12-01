package org.carpentry.citrine.api.registration;

import net.minecraft.entity.EntityType;
import net.minecraft.registry.Registries;
import org.carpentry.citrine.api.registration.base.SimpleRegistry;

public class SimpleEntityTypeRegistry extends SimpleRegistry<EntityType<?>> {
    public SimpleEntityTypeRegistry(String modId) {
        super(Registries.ENTITY_TYPE, modId);
    }
}
