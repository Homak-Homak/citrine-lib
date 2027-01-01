package org.carpentry.citrine.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.carpentry.citrine.api.item.SimpleBurningItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class ItemMixin {

    @Inject(method = "postHit", at = @At("HEAD"), cancellable = true)
    public void citrine$burnItem(ItemStack stack, LivingEntity target, LivingEntity attacker, CallbackInfoReturnable<Boolean> cir){
        if (stack.getItem() instanceof SimpleBurningItem item && item.canApplyBurn()){
            target.setOnFireFor(item.getBurnDuration());
            cir.setReturnValue(true);
        }
    }
}
