package net.luck.demonshotmc.entity.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.HammerheadEntity;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class HammerheadEntityModel extends GeoModel<HammerheadEntity> {
    @Override
    public Identifier getModelResource(HammerheadEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/hammerhead_entity.geo.json");
    }

    @Override
    public Identifier getTextureResource(HammerheadEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/entity/hammerhead_entity.png");
    }

    @Override
    public Identifier getAnimationResource(HammerheadEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/hammerhead_entity.animation.json");
    }

    //This model does not contain head movement. Copy/Paste this as needed.
//    @Override
//    public void setCustomAnimations(AngryCoconutEntity animatable, long instanceId, AnimationState<AngryCoconutEntity> animationState) {
//        CoreGeoBone head = getAnimationProcessor().getBone("head");
//
//        if (head != null) {
//            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
//            head.setRotX(entityData.headPitch() * MathHelper.RADIANS_PER_DEGREE);
//            head.setRotY(entityData.netHeadYaw() * MathHelper.RADIANS_PER_DEGREE);
//        }
//    }
}
