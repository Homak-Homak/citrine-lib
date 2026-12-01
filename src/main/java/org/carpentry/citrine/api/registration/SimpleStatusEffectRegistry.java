package org.carpentry.citrine.api.registration;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import org.carpentry.citrine.api.registration.base.SimpleRegistry;

public class SimpleStatusEffectRegistry extends SimpleRegistry<StatusEffect> {
    public SimpleStatusEffectRegistry( String modId) {
        super(Registries.STATUS_EFFECT, modId);
    }
}
