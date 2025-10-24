package net.luck.demonshotmc.entity.layer;

import net.luck.demonshotmc.DemonshotMod;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ModModelLayers {
    public static final EntityModelLayer Flying_Abomination =
            new EntityModelLayer(new Identifier(DemonshotMod.MOD_ID, "flying_abomination"), "main");
}
