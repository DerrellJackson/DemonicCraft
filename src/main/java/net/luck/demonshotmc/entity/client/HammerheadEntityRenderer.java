package net.luck.demonshotmc.entity.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.HammerheadEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class HammerheadEntityRenderer extends GeoEntityRenderer<HammerheadEntity> {
    public HammerheadEntityRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new HammerheadEntityModel());
    }

    @Override
    public Identifier getTextureLocation(HammerheadEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/entity/hammerhead_entity.png");
    }

    @Override
    public void render(HammerheadEntity entity, float entityYaw, float partialTick, MatrixStack poseStack,
                       VertexConsumerProvider bufferSource, int packedLight) {

        poseStack.scale(5.5f, 5.5f, 5.5f);
        if(entity.isBaby()) {
            poseStack.scale(2.4f, 2.4f, 2.4f);
        }
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}
