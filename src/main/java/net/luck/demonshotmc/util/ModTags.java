package net.luck.demonshotmc.util;

import net.luck.demonshotmc.DemonshotMod;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {

    public static class Blocks
    {
        public static final TagKey<Block> MineableByPickAndAxe = createTag("mineable/paxel");
        private static TagKey<Block> createTag(String name)
        {
            return TagKey.of(RegistryKeys.BLOCK, new Identifier(DemonshotMod.MOD_ID, name));
        }
    }

    public static class Items
    {
        private static TagKey<Item> createTag(String name)
        {
            return TagKey.of(RegistryKeys.ITEM, new Identifier(DemonshotMod.MOD_ID, name));
        }
    }

}
