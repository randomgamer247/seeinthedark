package com.randomgamer247.seeinthedark.client.particle;

import com.randomgamer247.seeinthedark.SeeintheDark;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class FluxBoltDissipateParticleProvider implements ParticleProvider<SimpleParticleType> {
    private final SpriteSet spriteSet;


    public FluxBoltDissipateParticleProvider(SpriteSet spriteSet) {
        this.spriteSet = spriteSet;
    }


    @Override
    public Particle createParticle(
            @NotNull SimpleParticleType type,
            @NotNull ClientLevel level,
            double x,
            double y,
            double z,
            double xSpeed,
            double ySpeed,
            double zSpeed
    ) {
        return new FluxBoltDissipateParticle(level, x, y, z, this.spriteSet);
    }
}
