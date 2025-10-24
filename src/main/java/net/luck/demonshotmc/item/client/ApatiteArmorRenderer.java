package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.item.custom.ApatiteArmorItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class ApatiteArmorRenderer extends GeoArmorRenderer<ApatiteArmorItem> {
    public ApatiteArmorRenderer() {
        super(new ApatiteArmorModel());
    }
}
