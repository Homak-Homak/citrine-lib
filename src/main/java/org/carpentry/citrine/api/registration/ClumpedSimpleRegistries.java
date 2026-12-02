package org.carpentry.citrine.api.registration;

public class ClumpedSimpleRegistries {

    public final SimpleItemRegistry ITEM;
    public final SimpleBlockRegistry BLOCK;
    public final SimpleBlockEntityRegistry BLOCK_ENTITY;
    public final SimpleEntityTypeRegistry ENTITY_TYPE;
    public final SimpleEnchantmentRegistry ENCHANTMENT;
    public final SimpleFluidRegistry FLUID;
    public final SimpleSoundRegistry SOUND;
    public final SimpleStatusEffectRegistry STATUS_EFFECT;
    public final SimpleGroupRegistry GROUP;

    public ClumpedSimpleRegistries(String modId) {
        this.ITEM = new SimpleItemRegistry(modId);
        this.BLOCK = new SimpleBlockRegistry(modId);
        this.BLOCK_ENTITY = new SimpleBlockEntityRegistry(modId);
        this.ENTITY_TYPE = new SimpleEntityTypeRegistry(modId);
        this.ENCHANTMENT = new SimpleEnchantmentRegistry(modId);
        this.FLUID = new SimpleFluidRegistry(modId);
        this.SOUND = new SimpleSoundRegistry(modId);
        this.STATUS_EFFECT = new SimpleStatusEffectRegistry(modId);
        this.GROUP = new SimpleGroupRegistry(modId);
    }
}
