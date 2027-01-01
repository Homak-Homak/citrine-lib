package org.carpentry.citrine.api.util;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;
// small entity util class, will be updated as needed, for now this works
@SuppressWarnings("unused")
public final class EntityUtils {
    private EntityUtils(){}

    public static boolean isHoldingItem(LivingEntity living, Item i){
        return living.getMainHandStack().isOf(i) || living.getOffHandStack().isOf(i);
    }

    public static void swingHand(PlayerEntity player, Hand hand) {
        if (player.getWorld().isClient) {
            player.swingHand(hand);
        }
    }
}
