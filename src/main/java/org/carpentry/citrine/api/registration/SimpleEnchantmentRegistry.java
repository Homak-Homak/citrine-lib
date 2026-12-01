package org.carpentry.citrine.api.registration;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.registry.Registries;
import org.carpentry.citrine.api.registration.base.SimpleRegistry;

public class SimpleEnchantmentRegistry extends SimpleRegistry<Enchantment> {
    public SimpleEnchantmentRegistry(String modId) {
        super(Registries.ENCHANTMENT, modId);
    }
}
