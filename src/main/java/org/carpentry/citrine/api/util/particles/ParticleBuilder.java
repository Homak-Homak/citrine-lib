package org.carpentry.citrine.api.util.particles;

import net.minecraft.particle.ParticleType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.carpentry.citrine.particle.CitrineParticleEffect;

import java.util.ArrayList;
import java.util.List;

public final class ParticleBuilder {
    private final ParticleType<CitrineParticleEffect> type;
    private int lifetime = 20;
    private float startScale = 0.1f, endScale = 0.1f;
    private int startColor = 0xFFFFFF, endColor = 0xFFFFFF;
    private float startAlpha = 1f, endAlpha = 1f;
    private float rotation, spin, gravity, drag = 0.98f;
    private boolean fullBright, collision = true;
    private boolean additive;
    private double viewDistance = 32.0;


    private double mx, my, mz, randomMotion;

    private ParticleBuilder(ParticleType<CitrineParticleEffect> type) { this.type = type; }

    public static ParticleBuilder create(ParticleType<CitrineParticleEffect> type) { return new ParticleBuilder(type); }

    public ParticleBuilder lifetime(int ticks)              { this.lifetime = ticks; return this; }
    public ParticleBuilder scale(float s)                   { return scale(s, s); }
    public ParticleBuilder scale(float start, float end)    { startScale = start; endScale = end; return this; }
    public ParticleBuilder color(int rgb)                   { return color(rgb, rgb); }
    public ParticleBuilder color(int start, int end)        { startColor = start; endColor = end; return this; }
    public ParticleBuilder alpha(float a)                   { return alpha(a, a); }
    public ParticleBuilder alpha(float start, float end)    { startAlpha = start; endAlpha = end; return this; }
    public ParticleBuilder rotation(float radians)          { this.rotation = radians; return this; }
    public ParticleBuilder spin(float radiansPerTick)       { this.spin = radiansPerTick; return this; }
    public ParticleBuilder gravity(float g)                 { this.gravity = g; return this; }
    public ParticleBuilder drag(float multiplier)           { this.drag = multiplier; return this; }
    public ParticleBuilder fullBright()                     { this.fullBright = true; return this; }
    public ParticleBuilder additive()                       { this.additive = true; return this; }
    public ParticleBuilder noCollision()                    { this.collision = false; return this; }
    public ParticleBuilder motion(double x, double y, double z) { mx = x; my = y; mz = z; return this; }
    public ParticleBuilder viewDistance(double blocks)      {this.viewDistance = Math.min(blocks, 512.0);return this;}
    public ParticleBuilder randomMotion(double amount)      { this.randomMotion = amount; return this; }

    // The effect only. motion isnt part of it, it's a spawn argument.
    public CitrineParticleEffect build() {
        return new CitrineParticleEffect(type, new ParticleProperties(
                lifetime, startScale, endScale, startColor, endColor, startAlpha, endAlpha,
                rotation, spin, gravity, drag, fullBright, collision, additive));
    }

    public void spawn(World world, double x, double y, double z) { spawn(world, x, y, z, 1); }

    public void spawn(World world, double x, double y, double z, int count) {
        CitrineParticleEffect effect = build();

        ServerWorld serverWorld = world instanceof ServerWorld sw ? sw : null;
        List<ServerPlayerEntity> viewers = null;

        if (serverWorld != null) {
            viewers = new ArrayList<>();
            double maxSq = viewDistance * viewDistance;
            for (ServerPlayerEntity player : serverWorld.getPlayers()) {
                if (player.squaredDistanceTo(x, y, z) <= maxSq) viewers.add(player);
            }
            if (viewers.isEmpty()) return; // nobody in range, skip the work
        }

        for (int i = 0; i < count; i++) {
            double vx = mx + (world.random.nextDouble() * 2 - 1) * randomMotion;
            double vy = my + (world.random.nextDouble() * 2 - 1) * randomMotion;
            double vz = mz + (world.random.nextDouble() * 2 - 1) * randomMotion;

            if (serverWorld != null) {
                for (ServerPlayerEntity player : viewers) {
                    // force = true: lets vanilla send up to 512 blocks and flags it as long-distance
                    serverWorld.spawnParticles(player, effect, true, x, y, z, 0, vx, vy, vz, 1.0);
                }
            } else if (viewDistance > 32) {
                // client: vanilla drops particles over 32 blocks away unless forced
                world.addImportantParticle(effect, true, x, y, z, vx, vy, vz);
            } else {
                world.addParticle(effect, x, y, z, vx, vy, vz);
            }
        }
    }
}