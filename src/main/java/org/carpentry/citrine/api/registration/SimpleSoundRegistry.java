package org.carpentry.citrine.api.registration;

import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import org.carpentry.citrine.api.registration.base.SimpleRegistry;

public class SimpleSoundRegistry extends SimpleRegistry<SoundEvent> {
    public SimpleSoundRegistry(String modId) {
        super(Registries.SOUND_EVENT, modId);
    }
}
