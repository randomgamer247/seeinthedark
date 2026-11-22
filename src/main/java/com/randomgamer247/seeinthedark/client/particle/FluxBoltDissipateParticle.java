package com.randomgamer247.seeinthedark.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class FluxBoltDissipateParticle extends TextureSheetParticle {
    private final SpriteSet spriteSet;


    public FluxBoltDissipateParticle(ClientLevel level, double x, double y, double z, SpriteSet spriteSet) {
        super(level, x, y, z);
        this.spriteSet = spriteSet;
        this.gravity = 0;
        this.quadSize = 0.5f;
        this.setSize(0.5f, 0.5f);
        this.setLifetime(4);

        this.setSpriteFromAge(spriteSet);
    }


    @Override
    public void tick() {
        super.tick();
        this.setSpriteFromAge(spriteSet);
    }


    @Override
    protected int getLightColor(float partialTick) {
        return 240;
    }


    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }
}
