package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.item.custom.PixiumArmorItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class PixiumArmorRenderer extends GeoArmorRenderer<PixiumArmorItem> {
    public PixiumArmorRenderer() {
        super(new PixiumArmorModel());
    }
}
