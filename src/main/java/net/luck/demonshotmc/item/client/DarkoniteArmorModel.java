package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.item.custom.DarkoniteArmorItem;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class DarkoniteArmorModel extends GeoModel<DarkoniteArmorItem> {
    @Override
    public Identifier getModelResource(DarkoniteArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/darkonite_armor.geo.json");
    }

    @Override
    public Identifier getTextureResource(DarkoniteArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/armor/darkonite_armor.png");
    }

    @Override
    public Identifier getAnimationResource(DarkoniteArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/darkonite_armor.animation.json");
    }
}
