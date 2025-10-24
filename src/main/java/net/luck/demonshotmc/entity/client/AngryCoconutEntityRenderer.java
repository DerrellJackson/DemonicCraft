package net.luck.demonshotmc.entity.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.AngryCoconutEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AngryCoconutEntityRenderer extends GeoEntityRenderer<AngryCoconutEntity> {
    public AngryCoconutEntityRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new AngryCoconutEntityModel());
    }

    @Override
    public Identifier getTextureLocation(AngryCoconutEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/entity/angry_coconut_entity.png");
    }

    @Override
    public void render(AngryCoconutEntity entity, float entityYaw, float partialTick, MatrixStack poseStack,
                       VertexConsumerProvider bufferSource, int packedLight) {
        if(entity.isBaby()) {
            poseStack.scale(0.4f, 0.4f, 0.4f);
        }

        poseStack.scale(1.25f, 1.25f, 1.25f);
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}
