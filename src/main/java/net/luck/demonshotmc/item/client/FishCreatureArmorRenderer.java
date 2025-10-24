package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.item.custom.FishCreatureArmorItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class FishCreatureArmorRenderer extends GeoArmorRenderer<FishCreatureArmorItem> {
    public FishCreatureArmorRenderer() {
        super(new FishCreatureArmorModel());
    }
}
