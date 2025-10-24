package net.luck.demonshotmc.util;

import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeRegistry;
import net.luck.demonshotmc.DemonshotMod;
import net.minecraft.block.BlockSetType;
import net.minecraft.block.WoodType;
import net.minecraft.util.Identifier;

public class ModWoodTypes {
    public static final WoodType coconut_wood = WoodTypeRegistry.register(new Identifier(DemonshotMod.MOD_ID, "coconut"), BlockSetType.OAK);
}
