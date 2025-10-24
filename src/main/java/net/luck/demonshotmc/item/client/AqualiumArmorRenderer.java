package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.item.custom.AqualiumArmorItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class AqualiumArmorRenderer extends GeoArmorRenderer<AqualiumArmorItem> {
    public AqualiumArmorRenderer() {
        super(new AqualiumArmorModel());
    }
}
