package org.carpentry.citrine.api.registration;

import net.minecraft.fluid.Fluid;
import net.minecraft.registry.Registries;
import org.carpentry.citrine.api.registration.base.SimpleRegistry;

public class SimpleFluidRegistry extends SimpleRegistry<Fluid> {
    public SimpleFluidRegistry(String modId) {
        super(Registries.FLUID, modId);
    }
}
