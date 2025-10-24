package net.luck.demonshotmc.world.biome.surface;

import net.luck.demonshotmc.block.ModBlock;
import net.luck.demonshotmc.world.biome.ModBiomes;
import net.minecraft.block.Block;
import net.minecraft.world.gen.surfacebuilder.MaterialRules;

public class ModMaterialRules {
    private static final MaterialRules.MaterialRule Demonic_Dirt_Block = makeStateRule(ModBlock.Demonic_Dirt_Block);
    private static final MaterialRules.MaterialRule Demonic_Grass_Block = makeStateRule(ModBlock.Demonic_Grass_Block);
    private static final MaterialRules.MaterialRule Demonic_Deepslate = makeStateRule(ModBlock.Demonic_Deepslate_Block);
    private static final MaterialRules.MaterialRule Demonic_Stone = makeStateRule(ModBlock.Demonic_Stone_Block);

    public static MaterialRules.MaterialRule makeRules() {
        MaterialRules.MaterialCondition isAtOrAboveWaterLevel = MaterialRules.water(-1, 0);

        MaterialRules.MaterialRule grassSurface = MaterialRules.sequence(MaterialRules.condition(isAtOrAboveWaterLevel, Demonic_Grass_Block), Demonic_Dirt_Block);

        return MaterialRules.sequence(
                MaterialRules.sequence(MaterialRules.condition(MaterialRules.biome(ModBiomes.TEST_BIOME),
                                MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, Demonic_Deepslate)),
                        MaterialRules.condition(MaterialRules.STONE_DEPTH_CEILING, Demonic_Stone)),

//                MaterialRules.sequence(MaterialRules.condition(MaterialRules.biome(ModBiomes.TEST_BIOME_2),
//                                MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, RAW_PINK_GARNET)),
//                        MaterialRules.condition(MaterialRules.STONE_DEPTH_CEILING, PINK_GARNET)),


                // Default to a grass and dirt surface
                MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, grassSurface)
        );
    }

    private static MaterialRules.MaterialRule makeStateRule(Block block) {
        return MaterialRules.block(block.getDefaultState());
    }
}
