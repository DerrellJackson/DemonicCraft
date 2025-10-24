package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.item.custom.RedveinArmorItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class RedveinArmorRenderer extends GeoArmorRenderer<RedveinArmorItem> {
    public RedveinArmorRenderer() {
        super(new RedveinArmorModel());
    }
}
