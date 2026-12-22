package com.randomgamer247.seeinthedark.entity;

import com.randomgamer247.seeinthedark.SeeintheDark;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public class FluxBoltEntity extends AbstractArrow {
    public FluxBoltEntity(EntityType<? extends FluxBoltEntity> entityType, Level level) {
        super(entityType, level);
    }


    public FluxBoltEntity(Level level, LivingEntity owner, @Nullable ItemStack firedFromWeapon) {
        super(SeeintheDark.FLUX_BOLT_ENTITY_TYPE.get(), owner, level, new ItemStack(SeeintheDark.FLUX_BOLT_ITEM.get()), firedFromWeapon);
    }


    @Override
    protected @NotNull ItemStack getDefaultPickupItem() {
        return new ItemStack(SeeintheDark.FLUX_BOLT_ITEM.get());
    }


    protected float getWaterInertia() {
        return 0.8F;
    }


    @Override
    public void playerTouch(@NotNull Player entity) {
        // Do nothing
    }


    @Override
    protected void onHitBlock(BlockHitResult result) {
        BlockState blockstate = this.level().getBlockState(result.getBlockPos());
        blockstate.onProjectileHit(this.level(), blockstate, result, this);
        ItemStack itemstack = this.getWeaponItem();
        if (this.level() instanceof ServerLevel serverlevel) {
            if (itemstack != null) this.hitBlockEnchantmentEffects(serverlevel, result, itemstack);
            this.discard();
        }
    }


    @Override
    public void remove(@NotNull RemovalReason reason)
    {
        ((ServerLevel)(this.level())).sendParticles(
                SeeintheDark.FLUX_BOLT_DISSIPATE_PARTICLE.get(),
                this.getX(),
                this.getY(),
                this.getZ(),
                1,
                0.0f,
                0.0f,
                0.0f,
                0.0f
        );
        this.level().playSound(
                null,
                this.getX(),
                this.getY(),
                this.getZ(),
                SeeintheDark.FLUX_BOLT_DISSIPATE_SOUND.get(),
                this.getSoundSource(),
                0.8f,
                1.0f
        ); // TODO: Make separate sounds for when the bolt hits the ground compared to when it hits an entity
        super.remove(reason);
    }


    // TODO: Maybe override readAdditionalSaveData and loadAdditionalSaveData to strip the unnecessary pickup item and in-ground stuff but idk
}
