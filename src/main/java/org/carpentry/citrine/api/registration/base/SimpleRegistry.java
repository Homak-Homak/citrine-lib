package org.carpentry.citrine.api.registration.base;

import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.spongepowered.include.com.google.common.base.Supplier;

public class SimpleRegistry<T> {

    protected final Registry<T> registry;
    protected final String modId;

    public SimpleRegistry(Registry<T> registry, String modId) {
        this.registry = registry;
        this.modId = modId;
    }

    public T register(Identifier id, T entry) {
        return Registry.register(this.registry, id, entry);
    }

    public T register(String path, T entry) {
        return register(new Identifier(this.modId, path), entry);
    }

    public T register(String path, Supplier<T> supplier) {
        return register(path, supplier.get());
    }

    public T register(Identifier id, Supplier<T> supplier) {
        return register(id, supplier.get());
    }
}
