package net.luck.demonshotmc.entity.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.CrawlerEntity;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class CrawlerEntityModel extends GeoModel<CrawlerEntity> {
    @Override
    public Identifier getModelResource(CrawlerEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/crawler_entity.geo.json");
    }

    @Override
    public Identifier getTextureResource(CrawlerEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/entity/crawler_entity.png");
    }

    @Override
    public Identifier getAnimationResource(CrawlerEntity animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/crawler_entity.animation.json");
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
