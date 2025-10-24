package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.item.custom.PixiumArmorItem;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class PixiumArmorModel extends GeoModel<PixiumArmorItem> {
    @Override
    public Identifier getModelResource(PixiumArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/pixium_armor.geo.json");
    }

    @Override
    public Identifier getTextureResource(PixiumArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/armor/pixium_armor.png");
    }

    @Override
    public Identifier getAnimationResource(PixiumArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/pixium_armor.animation.json");
    }
}
