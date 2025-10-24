package net.luck.demonshotmc.block;

import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;

public class ModStrippableBlockRegistry {

    public static void RegisterStrippableBlocks()
    {
        StrippableBlockRegistry.register(ModBlock.Coconut_Wood, ModBlock.Stripped_Coconut_Wood);
        StrippableBlockRegistry.register(ModBlock.Coconut_Wood_Block, ModBlock.Stripped_Coconut_Log);
    }
}
