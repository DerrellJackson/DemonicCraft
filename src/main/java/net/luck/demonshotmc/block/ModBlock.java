package net.luck.demonshotmc.block;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.block.custom.*;
import net.luck.demonshotmc.fluid.ModFluids;
import net.luck.demonshotmc.util.ModWoodTypes;
import net.luck.demonshotmc.world.feature.tree.CoconutTreeSaplingGenerator;
import net.minecraft.block.*;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModBlock
{

    //Wood
    public static final Block Coconut_Wood_Block = registerBlock("coconut_wood_block",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.OAK_LOG).hardness(3.5f).resistance(3.0f)));
    public static final Block Stripped_Coconut_Log = registerBlock("stripped_coconut_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_OAK_LOG).hardness(3.5f).resistance(3.0f)));
    public static final Block Coconut_Wood = registerBlock("coconut_wood",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.OAK_WOOD).hardness(3.5f).resistance(3.0f)));
    public static final Block Stripped_Coconut_Wood = registerBlock("stripped_coconut_wood",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_OAK_WOOD).hardness(3.5f).resistance(3.0f)));
    public static final Block Coconut_Wood_Planks_Block = registerBlock("coconut_wood_planks_block",
            new Block(FabricBlockSettings.of(Material.WOOD).hardness(3.5f).resistance(3.0f)));
    public static final Block Stripped_Coconut_Plank = registerBlock("stripped_coconut_plank",
            new Block(FabricBlockSettings.of(Material.WOOD).hardness(3.5f).resistance(3.0f)));
    public static final Block Coconut_Leaf_Block = registerBlock("coconut_leaf_block",
            new LeavesBlock(FabricBlockSettings.copy(Blocks.OAK_LEAVES).hardness(3.5f).resistance(3.0f)));
    public static final Block Coconut_Leaf_With_Coconut_Block = registerBlock("coconut_leaf_with_coconut_block",
            new LeavesBlock(FabricBlockSettings.copy(Blocks.OAK_LEAVES).hardness(3.5f).resistance(3.0f)));
    public static final Block Coconut_Sapling_Block = registerBlock("coconut_sapling",
            new ModSaplingBlock(new CoconutTreeSaplingGenerator(),
                    FabricBlockSettings.copy(Blocks.OAK_SAPLING).hardness(3.5f).resistance(3.0f), () -> Blocks.SAND));

    public static final Block Coconut_Sign = registerBlockWithoutItem("coconut_sign",
            new ModStandingSignBlock(FabricBlockSettings.copyOf(Blocks.SPRUCE_SIGN), ModWoodTypes.coconut_wood));
    public static final Block Coconut_Wall_Sign = registerBlockWithoutItem("coconut_wall_sign",
            new ModWallSignBlock(FabricBlockSettings.copyOf(Blocks.SPRUCE_WALL_SIGN), ModWoodTypes.coconut_wood));
    public static final Block Coconut_Hanging_Sign = registerBlockWithoutItem("coconut_hanging_sign",
            new ModHangingSignBlock(FabricBlockSettings.copyOf(Blocks.SPRUCE_WALL_HANGING_SIGN), ModWoodTypes.coconut_wood));
    public static final Block Coconut_Hanging_Wall_Sign = registerBlockWithoutItem("coconut_hanging_wall_sign",
            new ModWallHangingSignBlock(FabricBlockSettings.copyOf(Blocks.SPRUCE_SIGN), ModWoodTypes.coconut_wood));


    //Grass, dirt, stone, deep stone
    public static final Block Demonic_Grass_Block = registerBlock("demonic_grass_block",
            new GrassBlock(FabricBlockSettings.of(Material.SOLID_ORGANIC).hardness(1.0f).resistance(1.0f)) {
            });
    public static final Block Demonic_Dirt_Block = registerBlock("demonic_dirt_block",
            new Block(FabricBlockSettings.of(Material.SOLID_ORGANIC).hardness(1.0f).resistance(1.0f)) {
            });

    public static final Block Demonic_Stone_Block = registerBlock("demonic_stone_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(1.75f).resistance(1.75f).requiresTool()));
    public static final Block Demonic_Deepslate_Block = registerBlock("demonic_deepslate_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(2.0f).resistance(2.0f).requiresTool()));

    //Ores
    public static final Block APATITE_ORE_BLOCK = registerBlock("apatite_ore_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool()));

    public static final Block AQUALIUM_ORE_BLOCK = registerBlock("aqualium_ore_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool()));
    public static final Block DARKONITE_ORE_BLOCK = registerBlock("darkonite_ore_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(4.0f).resistance(3.0f).requiresTool()));
    public static final Block JADE_ORE_BLOCK = registerBlock("jade_ore_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool()));
    public static final Block LIGHT_COPPER_ORE_BLOCK = registerBlock("light_copper_ore_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(2.5f).resistance(3.0f).requiresTool()));
    public static final Block LIGHT_IRON_ORE_BLOCK = registerBlock("light_iron_ore_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(2.5f).resistance(3.0f).requiresTool()));
    public static final Block LIGHT_STEEL_ORE_BLOCK = registerBlock("light_steel_ore_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(2.5f).resistance(3.0f).requiresTool()));
    public static final Block PIXIUM_ORE_BLOCK = registerBlock("pixium_ore_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(4.0f).resistance(3.0f).requiresTool()));
    public static final Block PURPLE_PIXIUM_ORE_BLOCK = registerBlock("purple_pixium_ore_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(4.0f).resistance(3.0f).requiresTool()));
    public static final Block REDVEIN_ORE_BLOCK = registerBlock("redvein_ore_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool()));
    public static final Block SULFURNIUM_ORE_BLOCK = registerBlock("sulfurnium_ore_block",
            new Block(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool()));

    //Fences and Walls
    public static final Block Apatite_Fence = registerBlock("apatite_fence",
            new FenceBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool()));
    public static final Block Apatite_Fence_Gate = registerBlock("apatite_fence_gate",
            new FenceGateBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool(),
                    new WoodType(Apatite_Fence.getTranslationKey(), new BlockSetType(Apatite_Fence.getTranslationKey()))));//I think it needs to change to apatite BLOCK when added
    public static final Block Apatite_Wall = registerBlock("apatite_wall",
            new WallBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool()));

    //Light-Up Blocks
    public static final Block Apatite_Lamp_Block = registerBlock("apatite_lamp_block",
            new LampBlock(FabricBlockSettings.of(Material.METAL).hardness(0.5f).resistance(0.5f)
                    .luminance((state) -> state.get(LampBlock.Clicked) ? 15 : 0)));
    public static final Block Aqualium_Lamp_Block = registerBlock("aqualium_lamp_block",
            new LampBlock(FabricBlockSettings.of(Material.METAL).hardness(0.5f).resistance(0.5f)
                    .luminance((state) -> state.get(LampBlock.Clicked) ? 15 : 0)));
    public static final Block Darkonite_Lamp_Block = registerBlock("darkonite_lamp_block",
            new LampBlock(FabricBlockSettings.of(Material.METAL).hardness(0.5f).resistance(0.5f)
                    .luminance((state) -> state.get(LampBlock.Clicked) ? 15 : 0)));
    public static final Block Jade_Lamp_Block = registerBlock("jade_lamp_block",
            new LampBlock(FabricBlockSettings.of(Material.METAL).hardness(0.5f).resistance(0.5f)
                    .luminance((state) -> state.get(LampBlock.Clicked) ? 15 : 0)));
    public static final Block Light_Copper_Lamp_Block = registerBlock("light_copper_lamp_block",
            new LampBlock(FabricBlockSettings.of(Material.METAL).hardness(0.5f).resistance(0.5f)
                    .luminance((state) -> state.get(LampBlock.Clicked) ? 15 : 0)));
    public static final Block Light_Iron_Lamp_Block = registerBlock("light_iron_lamp_block",
            new LampBlock(FabricBlockSettings.of(Material.METAL).hardness(0.5f).resistance(0.5f)
                    .luminance((state) -> state.get(LampBlock.Clicked) ? 15 : 0)));
    public static final Block Light_Steel_Lamp_Block = registerBlock("light_steel_lamp_block",
            new LampBlock(FabricBlockSettings.of(Material.METAL).hardness(0.5f).resistance(0.5f)
                    .luminance((state) -> state.get(LampBlock.Clicked) ? 15 : 0)));
    public static final Block Pixium_Lamp_Block = registerBlock("pixium_lamp_block",
            new LampBlock(FabricBlockSettings.of(Material.METAL).hardness(0.5f).resistance(0.5f)
                    .luminance((state) -> state.get(LampBlock.Clicked) ? 15 : 0)));
    public static final Block Purple_Pixium_Lamp_Block = registerBlock("purple_pixium_lamp_block",
            new LampBlock(FabricBlockSettings.of(Material.METAL).hardness(0.5f).resistance(0.5f)
                    .luminance((state) -> state.get(LampBlock.Clicked) ? 15 : 0)));
    public static final Block Redvein_Lamp_Block = registerBlock("redvein_lamp_block",
            new LampBlock(FabricBlockSettings.of(Material.METAL).hardness(0.5f).resistance(0.5f)
                    .luminance((state) -> state.get(LampBlock.Clicked) ? 15 : 0)));
    public static final Block Sulfurnium_Lamp_Block = registerBlock("sulfurnium_lamp_block",
            new LampBlock(FabricBlockSettings.of(Material.METAL).hardness(0.5f).resistance(0.5f)
                    .luminance((state) -> state.get(LampBlock.Clicked) ? 15 : 0)));

    //Trapdoors
    public static final Block Coconut_Trapdoor = registerBlock("coconut_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.WOOD).hardness(2.5f).resistance(3.0f).nonOpaque(), BlockSetType.OAK));
    public static final Block Apatite_Trapdoor = registerBlock("apatite_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool().nonOpaque(), BlockSetType.OAK));
    public static final Block Aqualium_Trapdoor = registerBlock("aqualium_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool().nonOpaque(), BlockSetType.OAK));
    public static final Block Darkonite_Trapdoor = registerBlock("darkonite_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool().nonOpaque(), BlockSetType.OAK));
    public static final Block Jade_Trapdoor = registerBlock("jade_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool().nonOpaque(), BlockSetType.OAK));
    public static final Block Light_Copper_Trapdoor = registerBlock("light_copper_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool().nonOpaque(), BlockSetType.OAK));
    public static final Block Light_Iron_Trapdoor = registerBlock("light_iron_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool().nonOpaque(), BlockSetType.OAK));
    public static final Block Light_Steel_Trapdoor = registerBlock("light_steel_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool().nonOpaque(), BlockSetType.OAK));
    public static final Block Pixium_Trapdoor = registerBlock("pixium_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool().nonOpaque(), BlockSetType.OAK));
    public static final Block Purple_Pixium_Trapdoor = registerBlock("purple_pixium_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool().nonOpaque(), BlockSetType.OAK));
    public static final Block Redvein_Trapdoor = registerBlock("redvein_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool().nonOpaque(), BlockSetType.OAK));
    public static final Block Sulfurnium_Trapdoor = registerBlock("sulfurnium_trapdoor",
            new ModTrapDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).requiresTool().nonOpaque(), BlockSetType.OAK));

    //Doors
    public static final Block Coconut_Door = registerBlock("coconut_door",
            new ModDoorBlock(FabricBlockSettings.of(Material.WOOD).hardness(3.5f).resistance(3.0f).nonOpaque(), BlockSetType.OAK));
    public static final Block Sulfurnium_Door = registerBlock("sulfurnium_door",
            new ModDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).nonOpaque().requiresTool(), BlockSetType.IRON));
    public static final Block Redvein_Door = registerBlock("redvein_door",
            new ModDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).nonOpaque().requiresTool(), BlockSetType.IRON));

    //Door Variations
    public static final Block Coconut_Bar_Door = registerBlock("coconut_bar_door",
            new ModDoorBlock(FabricBlockSettings.of(Material.WOOD).hardness(3.5f).resistance(3.0f).nonOpaque(), BlockSetType.OAK));
    public static final Block Coconut_Window_Door = registerBlock("coconut_window_door",
            new ModDoorBlock(FabricBlockSettings.of(Material.WOOD).hardness(3.5f).resistance(3.0f).nonOpaque(), BlockSetType.OAK));
    public static final Block Redvein_Window_Door = registerBlock("redvein_window_door",
            new ModDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).nonOpaque().requiresTool(), BlockSetType.IRON));
    public static final Block Sulfurnium_Window_Door = registerBlock("sulfurnium_window_door",
            new ModDoorBlock(FabricBlockSettings.of(Material.METAL).hardness(3.5f).resistance(3.0f).nonOpaque().requiresTool(), BlockSetType.IRON));

    //Flowers
    public static final Block Yellow_Eye_Flower = registerBlock("yellow_eye_flower",
            new FlowerBlock(StatusEffects.GLOWING, 8, FabricBlockSettings.copy(Blocks.SUNFLOWER).nonOpaque()));
    public static final Block Yellow_Thorn_Eye_Flower = registerBlock("yellow_thorn_eye_flower",
            new FlowerBlock(StatusEffects.GLOWING, 8, FabricBlockSettings.copy(Blocks.WITHER_ROSE).nonOpaque()));
    public static final Block Red_Eye_Flower = registerBlock("red_eye_flower",
            new FlowerBlock(StatusEffects.GLOWING, 8, FabricBlockSettings.copy(Blocks.SUNFLOWER).nonOpaque()));
    public static final Block Red_Thorn_Eye_Flower = registerBlock("red_thorn_eye_flower",
            new FlowerBlock(StatusEffects.GLOWING, 8, FabricBlockSettings.copy(Blocks.WITHER_ROSE).nonOpaque()));
    public static final Block Blue_Eye_Flower = registerBlock("blue_eye_flower",
            new FlowerBlock(StatusEffects.GLOWING, 8, FabricBlockSettings.copy(Blocks.SUNFLOWER).nonOpaque()));
    public static final Block Blue_Thorn_Eye_Flower = registerBlock("blue_thorn_eye_flower",
            new FlowerBlock(StatusEffects.GLOWING, 8, FabricBlockSettings.copy(Blocks.WITHER_ROSE).nonOpaque()));
    public static final Block Purple_Eye_Flower = registerBlock("purple_eye_flower",
            new FlowerBlock(StatusEffects.GLOWING, 8, FabricBlockSettings.copy(Blocks.SUNFLOWER).nonOpaque()));
    public static final Block Purple_Thorn_Eye_Flower = registerBlock("purple_thorn_eye_flower",
            new FlowerBlock(StatusEffects.GLOWING, 8, FabricBlockSettings.copy(Blocks.WITHER_ROSE).nonOpaque()));
    public static final Block White_Eye_Flower = registerBlock("white_eye_flower",
            new FlowerBlock(StatusEffects.GLOWING, 8, FabricBlockSettings.copy(Blocks.SUNFLOWER).nonOpaque()));
    public static final Block White_Thorn_Eye_Flower = registerBlock("white_thorn_eye_flower",
            new FlowerBlock(StatusEffects.GLOWING, 8, FabricBlockSettings.copy(Blocks.WITHER_ROSE).nonOpaque()));

    private static Block registerBlock(String name, Block block)
    {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, new Identifier(DemonshotMod.MOD_ID, name), block);
    }
    private static final ItemGroup ITEM_GROUP = FabricItemGroup.builder(new Identifier(DemonshotMod.MOD_ID, "blocks"))
            .icon(() -> new ItemStack(PIXIUM_ORE_BLOCK))
            .displayName(Text.translatable("Demon Shot Blocks"))
            .entries((context, entries) -> {

                //Dirt, stone, deepslate
                entries.add(Demonic_Grass_Block);
                entries.add(Demonic_Dirt_Block);
                entries.add(Demonic_Stone_Block);
                entries.add(Demonic_Deepslate_Block);

                //Wood
                entries.add(Coconut_Wood);
                entries.add(Stripped_Coconut_Wood);
                entries.add(Coconut_Wood_Block);
                entries.add(Stripped_Coconut_Log);
                entries.add(Coconut_Leaf_Block);
                entries.add(Coconut_Leaf_With_Coconut_Block);
                entries.add(Coconut_Wood_Planks_Block);
                entries.add(Stripped_Coconut_Plank);

                //Saplings
                entries.add(Coconut_Sapling_Block);

                //Ores
                entries.add(APATITE_ORE_BLOCK);
                entries.add(AQUALIUM_ORE_BLOCK);
                entries.add(DARKONITE_ORE_BLOCK);
                entries.add(JADE_ORE_BLOCK);
                entries.add(LIGHT_COPPER_ORE_BLOCK);
                entries.add(LIGHT_IRON_ORE_BLOCK);
                entries.add(LIGHT_STEEL_ORE_BLOCK);
                entries.add(PIXIUM_ORE_BLOCK);
                entries.add(PURPLE_PIXIUM_ORE_BLOCK);
                entries.add(REDVEIN_ORE_BLOCK);
                entries.add(SULFURNIUM_ORE_BLOCK);

                //Fences / Walls
                entries.add(Apatite_Fence);
                entries.add(Apatite_Fence_Gate);
                entries.add(Apatite_Wall);

                //Wood Trapdoors
                entries.add(Coconut_Trapdoor);

                //Metal Trapdoors
                entries.add(Apatite_Trapdoor);
                entries.add(Aqualium_Trapdoor);
                entries.add(Darkonite_Trapdoor);
                entries.add(Jade_Trapdoor);
                entries.add(Light_Iron_Trapdoor);
                entries.add(Light_Copper_Trapdoor);
                entries.add(Light_Steel_Trapdoor);
                entries.add(Pixium_Trapdoor);
                entries.add(Purple_Pixium_Trapdoor);
                entries.add(Redvein_Trapdoor);
                entries.add(Sulfurnium_Trapdoor);

                //Wood Doors
                entries.add(Coconut_Door);
                entries.add(Coconut_Bar_Door);
                entries.add(Coconut_Window_Door);

                //Metal Doors
                entries.add(Redvein_Door);
                entries.add(Redvein_Window_Door);
                entries.add(Sulfurnium_Door);
                entries.add(Sulfurnium_Window_Door);

                //Lamp Blocks
                entries.add(Apatite_Lamp_Block);
                entries.add(Aqualium_Lamp_Block);
                entries.add(Darkonite_Lamp_Block);
                entries.add(Jade_Lamp_Block);
                entries.add(Light_Copper_Lamp_Block);
                entries.add(Light_Iron_Lamp_Block);
                entries.add(Light_Steel_Lamp_Block);
                entries.add(Pixium_Lamp_Block);
                entries.add(Purple_Pixium_Lamp_Block);
                entries.add(Redvein_Lamp_Block);
                entries.add(Sulfurnium_Lamp_Block);

                //Flowers
                entries.add(Yellow_Eye_Flower);
                entries.add(Red_Eye_Flower);
                entries.add(White_Eye_Flower);
                entries.add(Blue_Eye_Flower);
                entries.add(Purple_Eye_Flower);
                entries.add(Yellow_Thorn_Eye_Flower);
                entries.add(Red_Thorn_Eye_Flower);
                entries.add(White_Thorn_Eye_Flower);
                entries.add(Blue_Thorn_Eye_Flower);
                entries.add(Purple_Thorn_Eye_Flower);

                })
            .build();

    //CROPS & STUFF THE PLAYER CANNOT GRAB IN CREATIVE MODE
    public static final Block Swamp_Cane = registerBlockWithoutItem("swamp_cane",
            new SwampCaneBlock(FabricBlockSettings.copy(Blocks.WHEAT)));

    //POTTED PLANTS (CANNOT GRAB IN CREATIVE)
    public static final Block Potted_Yellow_Eye_Flower = registerBlockWithoutItem("potted_yellow_eye_flower",
            new FlowerPotBlock(ModBlock.Yellow_Eye_Flower, FabricBlockSettings.copy(Blocks.POTTED_ALLIUM)));
    public static final Block Potted_Yellow_Thorn_Eye_Flower = registerBlockWithoutItem("potted_yellow_thorn_eye_flower",
            new FlowerPotBlock(ModBlock.Yellow_Thorn_Eye_Flower, FabricBlockSettings.copy(Blocks.POTTED_ALLIUM)));
    public static final Block Potted_Red_Eye_Flower = registerBlockWithoutItem("potted_red_eye_flower",
            new FlowerPotBlock(ModBlock.Red_Eye_Flower, FabricBlockSettings.copy(Blocks.POTTED_ALLIUM)));
    public static final Block Potted_Red_Thorn_Eye_Flower = registerBlockWithoutItem("potted_red_thorn_eye_flower",
            new FlowerPotBlock(ModBlock.Red_Thorn_Eye_Flower, FabricBlockSettings.copy(Blocks.POTTED_ALLIUM)));
    public static final Block Potted_Blue_Eye_Flower = registerBlockWithoutItem("potted_blue_eye_flower",
            new FlowerPotBlock(ModBlock.Blue_Eye_Flower, FabricBlockSettings.copy(Blocks.POTTED_ALLIUM)));
    public static final Block Potted_Blue_Thorn_Eye_Flower = registerBlockWithoutItem("potted_blue_thorn_eye_flower",
            new FlowerPotBlock(ModBlock.Blue_Thorn_Eye_Flower, FabricBlockSettings.copy(Blocks.POTTED_ALLIUM)));
    public static final Block Potted_Purple_Eye_Flower = registerBlockWithoutItem("potted_purple_eye_flower",
            new FlowerPotBlock(ModBlock.Purple_Eye_Flower, FabricBlockSettings.copy(Blocks.POTTED_ALLIUM)));
    public static final Block Potted_Purple_Thorn_Eye_Flower = registerBlockWithoutItem("potted_purple_thorn_eye_flower",
            new FlowerPotBlock(ModBlock.Purple_Thorn_Eye_Flower, FabricBlockSettings.copy(Blocks.POTTED_ALLIUM)));
    public static final Block Potted_White_Eye_Flower = registerBlockWithoutItem("potted_white_eye_flower",
            new FlowerPotBlock(ModBlock.White_Eye_Flower, FabricBlockSettings.copy(Blocks.POTTED_ALLIUM)));
    public static final Block Potted_White_Thorn_Eye_Flower = registerBlockWithoutItem("potted_white_thorn_eye_flower",
            new FlowerPotBlock(ModBlock.White_Thorn_Eye_Flower, FabricBlockSettings.copy(Blocks.POTTED_ALLIUM)));

    //FLUIDS
    public static final Block Blood_Fluid_Block = registerBlockWithoutItem("blood_fluid_block",
            new ModFluidBlock(ModFluids.Blood_Still, FabricBlockSettings.of(Material.WATER)
                    .noCollision().nonOpaque().dropsNothing()));
    public static final Block Sludge_Fluid_Block = registerBlockWithoutItem("sludge_fluid_block",
            new ModFluidBlock(ModFluids.Sludge_Still, FabricBlockSettings.of(Material.LAVA)
                    .noCollision().nonOpaque().dropsNothing()));

    private static Block registerBlockWithoutItem(String name, Block block)//,ItemGroup group)
    {
        return Registry.register(Registries.BLOCK, new Identifier(DemonshotMod.MOD_ID, name), block);
    }
    private static Item registerBlockItem(String name, Block block)//,ItemGroup group)
    {
        return Registry.register(Registries.ITEM, new Identifier(DemonshotMod.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    public static void registerModBlocks()
    {
        System.out.println("Adding in Demon Shot Minecraft Blocks. " + DemonshotMod.MOD_ID);
    }
}
