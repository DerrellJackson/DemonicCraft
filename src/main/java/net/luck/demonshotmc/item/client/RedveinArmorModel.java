package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.item.custom.RedveinArmorItem;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class RedveinArmorModel extends GeoModel<RedveinArmorItem> {
    @Override
    public Identifier getModelResource(RedveinArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/redvein_armor.geo.json");
    }

    @Override
    public Identifier getTextureResource(RedveinArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/armor/redvein_armor.png");
    }

    @Override
    public Identifier getAnimationResource(RedveinArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/redvein_armor.animation.json");
    }
}
