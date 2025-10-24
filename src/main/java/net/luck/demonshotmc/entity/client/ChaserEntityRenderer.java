package net.luck.demonshotmc.entity.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.ChaserEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class ChaserEntityRenderer extends GeoEntityRenderer<ChaserEntity> {
    public ChaserEntityRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new ChaserEntityModel());
    }

    @Override
    public Identifier getTextureLocation(ChaserEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/entity/melee_skeleton_entity.png");
    }

    @Override
    public void render(ChaserEntity entity, float entityYaw, float partialTick, MatrixStack poseStack,
                       VertexConsumerProvider bufferSource, int packedLight) {
        poseStack.scale(1f, 1f, 1f);

        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}
