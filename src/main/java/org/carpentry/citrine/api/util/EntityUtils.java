package org.carpentry.citrine.api.util;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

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

    public static void applyRiptide(PlayerEntity player, float strength, int riptideTicks) {
        float yaw = player.getYaw();
        float pitch = player.getPitch();

        float h = -MathHelper.sin(yaw * ((float) Math.PI / 180f)) * MathHelper.cos(pitch * ((float) Math.PI / 180f));
        float k = -MathHelper.sin(pitch * ((float) Math.PI / 180f));
        float l = MathHelper.cos(yaw * ((float) Math.PI / 180f)) * MathHelper.cos(pitch * ((float) Math.PI / 180f));
        float m = MathHelper.sqrt(h * h + k * k + l * l);

        float n = 3.0f * ((1.0f + strength) / 4.0f);
        h *= n / m;
        k *= n / m;
        l *= n / m;
        player.addVelocity(h, k, l);
        player.velocityModified = true;
        player.useRiptide(riptideTicks);
        if (player.isOnGround()) {
            player.move(MovementType.SELF, new Vec3d(0.0f, 1.1999999f, 0.0f));
        }
    }
}
