package net.luck.demonshotmc.painting;

import net.luck.demonshotmc.DemonshotMod;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModPaintings {

    public static final PaintingVariant Slime = registerPainting("slime", new PaintingVariant(16, 16));
    public static final PaintingVariant Moon_Painting = registerPainting("moon_painting", new PaintingVariant(16, 16));
    public static final PaintingVariant Long_Moon_Painting = registerPainting("long_moon_painting", new PaintingVariant(16, 32));
    public static final PaintingVariant Ocean_Sunset_Painting = registerPainting("ocean_sunset_painting", new PaintingVariant(32, 16));
    public static final PaintingVariant Hooked_Painting = registerPainting("hooked_painting", new PaintingVariant(32, 16));
    public static final PaintingVariant Portal_Painting = registerPainting("portal_painting", new PaintingVariant(32, 32));
    public static final PaintingVariant Swim_Painting = registerPainting("swim_painting", new PaintingVariant(32, 32));
    public static final PaintingVariant Indecent_Painting = registerPainting("indecent_painting", new PaintingVariant(64, 64));
    public static final PaintingVariant Spode_Painting = registerPainting("spode_painting", new PaintingVariant(64, 64));

    private static PaintingVariant registerPainting(String name, PaintingVariant paintingVariant)
    {
        return Registry.register(Registries.PAINTING_VARIANT, new Identifier(DemonshotMod.MOD_ID, name), paintingVariant);
    }

    public static void registerPaintings()
    {
        DemonshotMod.LOGGER.debug("Registering Paintings for " + DemonshotMod.MOD_ID);
    }

}
