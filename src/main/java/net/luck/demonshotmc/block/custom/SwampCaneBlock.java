package net.luck.demonshotmc.block.custom;

import net.luck.demonshotmc.item.ModItem;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemConvertible;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;

public class SwampCaneBlock extends CropBlock {
    public static final IntProperty AGE = IntProperty.of("age", 0, 7);
    public SwampCaneBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected ItemConvertible getSeedsItem() {
        return ModItem.SwampCaneSeeds;
    }

    @Override
    public int getMaxAge()
    {
        return 6;
    }
    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder)
    {
        builder.add(AGE);
    }
}
