package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.item.custom.FleshArmorItem;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class FleshArmorModel extends GeoModel<FleshArmorItem> {
    @Override
    public Identifier getModelResource(FleshArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/flesh_armor.geo.json");
    }

    @Override
    public Identifier getTextureResource(FleshArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/armor/flesh_armor.png");
    }

    @Override
    public Identifier getAnimationResource(FleshArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/flesh_armor.animation.json");
    }
}
