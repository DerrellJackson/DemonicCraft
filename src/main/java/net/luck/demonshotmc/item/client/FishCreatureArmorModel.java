package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.item.custom.FishCreatureArmorItem;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class FishCreatureArmorModel extends GeoModel<FishCreatureArmorItem> {
    @Override
    public Identifier getModelResource(FishCreatureArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "geo/fish_creature_armor.geo.json");
    }

    @Override
    public Identifier getTextureResource(FishCreatureArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "textures/armor/fish_creature_armor.png");
    }

    @Override
    public Identifier getAnimationResource(FishCreatureArmorItem animatable) {
        return new Identifier(DemonshotMod.MOD_ID, "animations/fish_creature_armor.animation.json");
    }
}
