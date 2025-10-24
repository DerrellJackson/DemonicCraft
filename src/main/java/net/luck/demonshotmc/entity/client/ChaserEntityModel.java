package net.luck.demonshotmc.entity.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.ChaserEntity;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class ChaserEntityModel extends GeoModel<ChaserEntity> {
    @Override
    public Identifier getModelResource(ChaserEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/melee_skeleton_entity.geo.json");
    }

    @Override
    public Identifier getTextureResource(ChaserEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/entity/melee_skeleton_entity.png");
    }

    @Override
    public Identifier getAnimationResource(ChaserEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/melee_skeleton_entity.animation.json");
    }


    //DISABLE IT MESSES WITH MOVEMENT ANIMATION
//    @Override
//    public void setCustomAnimations(CrawlerEntity animatable, long instanceId, AnimationState<CrawlerEntity> animationState) {
//        CoreGeoBone head = getAnimationProcessor().getBone("head");
//
//        if (head != null) {
//            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
//            head.setRotX(entityData.headPitch() * MathHelper.RADIANS_PER_DEGREE);
//            head.setRotY(entityData.netHeadYaw() * MathHelper.RADIANS_PER_DEGREE);
//        }
//    }
}
