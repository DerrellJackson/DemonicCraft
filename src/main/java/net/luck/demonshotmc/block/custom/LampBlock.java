package net.luck.demonshotmc.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class LampBlock extends Block {
    public static final BooleanProperty Clicked = BooleanProperty.of("clicked");
    public LampBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getDefaultState().with(Clicked, false));
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos,
                              PlayerEntity player, Hand hand, BlockHitResult hit)
    {
        if(!world.isClient() && hand == Hand.MAIN_HAND)
        {
            boolean clicked = state.get(Clicked);
            world.setBlockState(pos, state.with(Clicked, !clicked), 3);

        }
        return ActionResult.PASS;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder)
    {
        builder.add(Clicked);
    }
}
