package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.item.custom.FleshArmorItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class FleshArmorRenderer extends GeoArmorRenderer<FleshArmorItem> {
    public FleshArmorRenderer() {
        super(new FleshArmorModel());
    }
}
