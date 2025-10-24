package net.luck.demonshotmc.item.client;

import net.luck.demonshotmc.item.custom.DarkoniteArmorItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class DarkoniteArmorRenderer extends GeoArmorRenderer<DarkoniteArmorItem> {
    public DarkoniteArmorRenderer() {
        super(new DarkoniteArmorModel());
    }
}
