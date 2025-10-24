package net.luck.demonshotmc.entity.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.SnailEntity;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class SnailEntityModel extends GeoModel<SnailEntity> {
    @Override
    public Identifier getModelResource(SnailEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/snail_entity.geo.json");
    }

    @Override
    public Identifier getTextureResource(SnailEntity entity) {
        return SnailEntityRenderer.LOCATION_BY_VARIANT.get(entity.getVariant());
    }

    @Override
    public Identifier getAnimationResource(SnailEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/snail_entity.animation.json");
    }


    //Not needed, as entity does not have a head
//    @Override
//    public void setCustomAnimations(SeahorseEntity animatable, long instanceId, AnimationState<SeahorseEntity> animationState) {
//        CoreGeoBone head = getAnimationProcessor().getBone("head");
//
//        if (head != null) {
//            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
//            head.setRotX(entityData.headPitch() * MathHelper.RADIANS_PER_DEGREE);
//            head.setRotY(entityData.netHeadYaw() * MathHelper.RADIANS_PER_DEGREE);
//        }
//    }
}
