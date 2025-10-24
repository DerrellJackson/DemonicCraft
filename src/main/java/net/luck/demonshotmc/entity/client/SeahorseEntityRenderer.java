package net.luck.demonshotmc.entity.client;

import com.google.common.collect.Maps;
import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.SeahorseEntity;
import net.luck.demonshotmc.entity.variants.SeahorseVariant;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

import java.util.Map;

public class SeahorseEntityRenderer extends GeoEntityRenderer<SeahorseEntity> {
    public SeahorseEntityRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new SeahorseEntityModel());
    }

    @Override
    public Identifier getTextureLocation(SeahorseEntity entity) {
        return LOCATION_BY_VARIANT.get(entity.getVariant());
    }

    @Override
    public void render(SeahorseEntity entity, float entityYaw, float partialTick, MatrixStack poseStack,
                       VertexConsumerProvider bufferSource, int packedLight) {
        poseStack.scale(0.75f, 0.75f, 0.75f);
        if(entity.isBaby()) {
            poseStack.scale(0.4f, 0.4f, 0.4f);
        }

        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    public static final Map<SeahorseVariant, Identifier> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(SeahorseVariant.class), (map) -> {
                map.put(SeahorseVariant.Tan,
                        new Identifier(DemonshotMod.MOD_ID, "textures/entity/seahorse_entity_tan.png"));
                map.put(SeahorseVariant.Blue,
                        new Identifier(DemonshotMod.MOD_ID, "textures/entity/seahorse_entity_blue.png"));
                map.put(SeahorseVariant.Yellow,
                        new Identifier(DemonshotMod.MOD_ID, "textures/entity/seahorse_entity_yellow.png"));
                map.put(SeahorseVariant.Purple,
                        new Identifier(DemonshotMod.MOD_ID, "textures/entity/seahorse_entity_purple.png"));
                map.put(SeahorseVariant.Red,
                        new Identifier(DemonshotMod.MOD_ID, "textures/entity/seahorse_entity_red.png"));
            });
}
