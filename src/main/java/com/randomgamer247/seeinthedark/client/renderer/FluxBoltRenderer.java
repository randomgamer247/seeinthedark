package com.randomgamer247.seeinthedark.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.randomgamer247.seeinthedark.SeeintheDark;
import com.randomgamer247.seeinthedark.entity.FluxBoltEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class FluxBoltRenderer extends EntityRenderer<FluxBoltEntity> {


    public FluxBoltRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull FluxBoltEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(SeeintheDark.MODID, "textures/entity/flux_bolt.png");
    }

    @Override
    public void render(FluxBoltEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entity.yRotO, entity.getYRot()) - 90.0f));
        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTicks, entity.xRotO, entity.getXRot())));
        float f9 = (float)entity.shakeTime - partialTicks;
        if (f9 > 0.0f) {
            float f10 = -Mth.sin(f9 * 3.0f) * f9;
            poseStack.mulPose(Axis.ZP.rotationDegrees(f10));
        }

        poseStack.mulPose(Axis.XP.rotationDegrees(45.0f));
        poseStack.scale(0.05625f, 0.05625f, 0.05625f);
        poseStack.translate(-4.0f, 0.0f, 0.0f);
        VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutout(this.getTextureLocation(entity)));
        PoseStack.Pose posestack$pose = poseStack.last();
        // Because of some translucency sorting shenanigans the eyes render type will always be rendered behind
        // clouds. Rendering an opaque version of the bolt under the glowing one seems to fix it.
        this.vertex(posestack$pose, vertexconsumer, -7, -2, -2, 0.0f, 0.15625f, -1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -7, -2, 2, 0.15625f, 0.15625f, -1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -7, 2, 2, 0.15625f, 0.3125f, -1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -7, 2, -2, 0.0f, 0.3125f, -1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -7, 2, -2, 0.0f, 0.15625f, 1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -7, 2, 2, 0.15625f, 0.15625f, 1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -7, -2, 2, 0.15625f, 0.3125f, 1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -7, -2, -2, 0.0f, 0.3125f, 1, 0, 0);

        for (int j = 0; j < 4; j++) {
            poseStack.mulPose(Axis.XP.rotationDegrees(90.0f));
            this.vertex(posestack$pose, vertexconsumer, -8, -2, 0, 0.0f, 0.0f, 0, 1, 0);
            this.vertex(posestack$pose, vertexconsumer, 8, -2, 0, 0.5f, 0.0f, 0, 1, 0);
            this.vertex(posestack$pose, vertexconsumer, 8, 2, 0, 0.5f, 0.15625f, 0, 1, 0);
            this.vertex(posestack$pose, vertexconsumer, -8, 2, 0, 0.0f, 0.15625f, 0, 1, 0);
        }

        vertexconsumer = buffer.getBuffer(RenderType.EYES.apply(this.getTextureLocation(entity), RenderStateShard.TRANSLUCENT_TRANSPARENCY));
        this.vertex(posestack$pose, vertexconsumer, -7.1f, -2, -2, 0.0f, 0.15625f, -1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -7.1f, -2, 2, 0.15625f, 0.15625f, -1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -7.1f, 2, 2, 0.15625f, 0.3125f, -1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -7.1f, 2, -2, 0.0f, 0.3125f, -1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -6.9f, 2, -2, 0.0f, 0.15625f, 1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -6.9f, 2, 2, 0.15625f, 0.15625f, 1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -6.9f, -2, 2, 0.15625f, 0.3125f, 1, 0, 0);
        this.vertex(posestack$pose, vertexconsumer, -6.9f, -2, -2, 0.0f, 0.3125f, 1, 0, 0);

        for (int j = 0; j < 4; j++) {
            poseStack.mulPose(Axis.XP.rotationDegrees(90.0f));
            this.vertex(posestack$pose, vertexconsumer, -8, -2, 0.1f, 0.0f, 0.0f, 0, 1, 0);
            this.vertex(posestack$pose, vertexconsumer, 8, -2, 0.1f, 0.5f, 0.0f, 0, 1, 0);
            this.vertex(posestack$pose, vertexconsumer, 8, 2, 0.1f, 0.5f, 0.15625f, 0, 1, 0);
            this.vertex(posestack$pose, vertexconsumer, -8, 2, 0.1f, 0.0f, 0.15625f, 0, 1, 0);
        }

        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    public void vertex(
            @NotNull Pose pose,
            VertexConsumer consumer,
            float x,
            float y,
            float z,
            float u,
            float v,
            int normalX,
            int normalY,
            int normalZ
    ) {
        consumer.addVertex(pose, x, y, z)
                .setColor(-1)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(15728640)
                .setNormal(pose, (float)normalX, (float)normalZ, (float)normalY);
    }
}
