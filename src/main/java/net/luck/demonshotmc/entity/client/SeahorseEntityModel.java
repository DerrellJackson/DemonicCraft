package net.luck.demonshotmc.entity.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.SeahorseEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class SeahorseEntityModel extends GeoModel<SeahorseEntity> {
    @Override
    public Identifier getModelResource(SeahorseEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/seahorse_entity.geo.json");
    }

    @Override
    public Identifier getTextureResource(SeahorseEntity entity) {
        return SeahorseEntityRenderer.LOCATION_BY_VARIANT.get(entity.getVariant());
    }

    @Override
    public Identifier getAnimationResource(SeahorseEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/seahorse_entity.animation.json");
    }


    @Override
    public void setCustomAnimations(SeahorseEntity animatable, long instanceId, AnimationState<SeahorseEntity> animationState) {
        CoreGeoBone head = getAnimationProcessor().getBone("head");

        if (head != null) {
            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(entityData.headPitch() * MathHelper.RADIANS_PER_DEGREE);
            head.setRotY(entityData.netHeadYaw() * MathHelper.RADIANS_PER_DEGREE);
        }
    }
}
