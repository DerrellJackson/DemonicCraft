package net.luck.demonshotmc.entity.client;

import com.google.common.collect.Maps;
import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.SnailEntity;
import net.luck.demonshotmc.entity.variants.SnailVariant;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

import java.util.Map;

public class SnailEntityRenderer extends GeoEntityRenderer<SnailEntity> {
    public SnailEntityRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new SnailEntityModel());
    }

    @Override
    public Identifier getTextureLocation(SnailEntity entity) {
        return LOCATION_BY_VARIANT.get(entity.getVariant());
    }

    @Override
    public void render(SnailEntity entity, float entityYaw, float partialTick, MatrixStack poseStack,
                       VertexConsumerProvider bufferSource, int packedLight) {
        poseStack.scale(0.5f, 0.5f, 0.5f);
        if(entity.isBaby()) {
            poseStack.scale(0.4f, 0.4f, 0.4f);
        }

        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    public static final Map<SnailVariant, Identifier> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(SnailVariant.class), (map) -> {
                map.put(SnailVariant.Default,
                        new Identifier(DemonshotMod.MOD_ID, "textures/entity/snail_entity_default.png"));
            });
}
