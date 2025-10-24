package net.luck.demonshotmc.world.dimension;

import net.luck.demonshotmc.DemonshotMod;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.World;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.dimension.DimensionTypes;

import java.util.OptionalLong;

public class ModDimensions {

    public static final RegistryKey<DimensionOptions> Demonic_Key = RegistryKey.of(RegistryKeys.DIMENSION,
            new Identifier(DemonshotMod.MOD_ID, "demonic"));
    public static final RegistryKey<World> Demonic_Level_Key = RegistryKey.of(RegistryKeys.WORLD,
            new Identifier(DemonshotMod.MOD_ID, "demonic"));
    public static final RegistryKey<DimensionType> Demonic_Dim_Type = RegistryKey.of(RegistryKeys.DIMENSION_TYPE,
            new Identifier(DemonshotMod.MOD_ID, "demonic_type"));

    public static void bootstrapType(Registerable<DimensionType> context) {
        context.register(Demonic_Dim_Type, new DimensionType(
                OptionalLong.of(12000), // fixedTime
                false, // hasSkylight
                false, // hasCeiling
                false, // ultraWarm
                false, // natural
                1.0, // coordinateScale
                true, // bedWorks
                false, // respawnAnchorWorks
                0, // minY
                256, // height
                256, // logicalHeight
                BlockTags.INFINIBURN_OVERWORLD, // infiniburn
                DimensionTypes.OVERWORLD_ID, // effectsLocation
                1.0f, // ambientLight
                new DimensionType.MonsterSettings(false, false, UniformIntProvider.create(0, 0), 0)));
    }
}
