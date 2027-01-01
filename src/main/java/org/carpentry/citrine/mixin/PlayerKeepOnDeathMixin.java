package org.carpentry.citrine.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import org.carpentry.citrine.api.item.KeepOnDeathItem;
import org.carpentry.citrine.api.util.KeptStacksHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.Map;

@Mixin(PlayerEntity.class)
public abstract class PlayerKeepOnDeathMixin implements KeptStacksHolder {

    @Unique
    private Map<Integer, ItemStack> citrine$keptStacks = new HashMap<>();

    @Override
    public Map<Integer, ItemStack> citrine$getKeptStacks() {
        return citrine$keptStacks;
    }

    @Inject(method = "dropInventory", at = @At("HEAD"))
    private void citrine$sortKeepOnDeath(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        if (player.getWorld().isClient) return;

        PlayerInventory inv = player.getInventory();
        for (int slot = 0; slot < inv.size(); slot++) {
            ItemStack stack = inv.getStack(slot);
            if (stack.isEmpty() || !(stack.getItem() instanceof KeepOnDeathItem item)) continue;

            if (item.canBeKeptOnDeath(stack)) {
                citrine$keptStacks.put(slot, stack);
                inv.setStack(slot, ItemStack.EMPTY);
            } else if (item.shouldDestroyDeadStack(stack)) {
                inv.setStack(slot, ItemStack.EMPTY);
            }
        }
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void citrine$writeKept(NbtCompound nbt, CallbackInfo ci) {
        if (citrine$keptStacks.isEmpty()) return;

        NbtList list = new NbtList();
        citrine$keptStacks.forEach((slot, stack) -> {
            NbtCompound entry = new NbtCompound();
            entry.putInt("Slot", slot);
            entry.put("Stack", stack.writeNbt(new NbtCompound()));
            list.add(entry);
        });
        nbt.put("CitrineKeptOnDeath", list);
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    private void citrine$readKept(NbtCompound nbt, CallbackInfo ci) {
        citrine$keptStacks.clear();

        NbtList list = nbt.getList("CitrineKeptOnDeath", NbtElement.COMPOUND_TYPE);
        for (int i = 0; i < list.size(); i++) {
            NbtCompound entry = list.getCompound(i);
            citrine$keptStacks.put(entry.getInt("Slot"), ItemStack.fromNbt(entry.getCompound("Stack")));
        }
    }
}
