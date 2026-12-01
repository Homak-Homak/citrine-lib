package org.carpentry.citrine.api.registration;

public class ClumpedSimpleRegistries {

    public final SimpleItemRegistry ITEMS;
    public final SimpleBlockRegistry BLOCKS;
    public final SimpleBlockEntityRegistry BLOCK_ENTITIES;
    public final SimpleEntityTypeRegistry ENTITY_TYPES;
    public final SimpleEnchantmentRegistry ENCHANTMENTS;
    public final SimpleFluidRegistry FLUIDS;
    public final SimpleSoundRegistry SOUNDS;
    public final SimpleStatusEffectRegistry STATUS_EFFECTS;
    public final SimpleGroupRegistry GROUPS;

    public ClumpedSimpleRegistries(String modId) {
        this.ITEMS = new SimpleItemRegistry(modId);
        this.BLOCKS = new SimpleBlockRegistry(modId);
        this.BLOCK_ENTITIES = new SimpleBlockEntityRegistry(modId);
        this.ENTITY_TYPES = new SimpleEntityTypeRegistry(modId);
        this.ENCHANTMENTS = new SimpleEnchantmentRegistry(modId);
        this.FLUIDS = new SimpleFluidRegistry(modId);
        this.SOUNDS = new SimpleSoundRegistry(modId);
        this.STATUS_EFFECTS = new SimpleStatusEffectRegistry(modId);
        this.GROUPS = new SimpleGroupRegistry(modId);
    }
}
