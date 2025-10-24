package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.item.custom.ApatiteArmorItem;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class ApatiteArmorModel extends GeoModel<ApatiteArmorItem> {
    @Override
    public Identifier getModelResource(ApatiteArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/apatite_armor.geo.json");
    }

    @Override
    public Identifier getTextureResource(ApatiteArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/armor/apatite_armor.png");
    }

    @Override
    public Identifier getAnimationResource(ApatiteArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/apatite_armor.animation.json");
    }
}
