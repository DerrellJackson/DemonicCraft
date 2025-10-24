package net.luck.demonshotmc.block;

import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;

public class ModFlammableBlockRegistry {
    public static void RegisterFlammableBlocks()
    {
        FlammableBlockRegistry registry = FlammableBlockRegistry.getDefaultInstance();

        //Coconut Tree
        registry.add(ModBlock.Stripped_Coconut_Plank, 5, 20);
        registry.add(ModBlock.Stripped_Coconut_Log, 5, 20);
        registry.add(ModBlock.Stripped_Coconut_Wood, 5, 20);
        registry.add(ModBlock.Coconut_Wood_Block, 5, 20);
        registry.add(ModBlock.Coconut_Leaf_With_Coconut_Block, 5, 20);
        registry.add(ModBlock.Coconut_Leaf_Block, 5, 20);
        registry.add(ModBlock.Coconut_Wood, 5, 20);
        registry.add(ModBlock.Coconut_Wood_Planks_Block, 5, 20);
        registry.add(ModBlock.Coconut_Trapdoor, 5, 20);
        registry.add(ModBlock.Coconut_Door, 5, 20);
        //registry.add(ModBlock.Coconut_Bar_Door, 5, 20);


    }
}
