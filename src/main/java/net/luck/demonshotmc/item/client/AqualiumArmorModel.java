package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.item.custom.AqualiumArmorItem;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class AqualiumArmorModel extends GeoModel<AqualiumArmorItem> {
    @Override
    public Identifier getModelResource(AqualiumArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/aqualium_armor.geo.json");
    }

    @Override
    public Identifier getTextureResource(AqualiumArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/armor/aqualium_armor.png");
    }

    @Override
    public Identifier getAnimationResource(AqualiumArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/aqualium_armor.animation.json");
    }
}
