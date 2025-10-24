package net.luck.demonshotmc.entity.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.CrawlerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class CrawlerEntityRenderer extends GeoEntityRenderer<CrawlerEntity> {
    public CrawlerEntityRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new CrawlerEntityModel());
    }

    @Override
    public Identifier getTextureLocation(CrawlerEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/entity/crawler_entity.png");
    }

    @Override
    public void render(CrawlerEntity entity, float entityYaw, float partialTick, MatrixStack poseStack,
                       VertexConsumerProvider bufferSource, int packedLight) {
        poseStack.scale(1.25f, 1.25f, 1.25f);
        if(entity.isBaby()) {
            poseStack.scale(0.4f, 0.4f, 0.4f);
        }


        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}
