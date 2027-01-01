package org.carpentry.citrine.mixin;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import org.carpentry.citrine.api.util.KeptStacksHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityKeepMixin {

    @Inject(method = "copyFrom", at = @At("TAIL"))
    private void citrine$restoreKept(ServerPlayerEntity oldPlayer, boolean alive, CallbackInfo ci) {
        Map<Integer, ItemStack> kept = ((KeptStacksHolder) oldPlayer).citrine$getKeptStacks();
        if (kept.isEmpty()) return;

        PlayerInventory inv = ((ServerPlayerEntity) (Object) this).getInventory();
        for (Map.Entry<Integer, ItemStack> e : kept.entrySet()) {
            if (inv.getStack(e.getKey()).isEmpty()) {
                inv.setStack(e.getKey(), e.getValue());
            } else {
                inv.offerOrDrop(e.getValue());
            }
        }
        kept.clear();
    }
}
