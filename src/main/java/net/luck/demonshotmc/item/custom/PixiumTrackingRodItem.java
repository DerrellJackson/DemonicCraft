package net.luck.demonshotmc.item.custom;

import net.luck.demonshotmc.block.ModBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class PixiumTrackingRodItem extends Item {
    public PixiumTrackingRodItem(Settings settings) { super(settings); }
    @Override
    public ActionResult useOnBlock(ItemUsageContext context)
    {
        if(context.getWorld().isClient())
        {
            BlockPos positionClicked = context.getBlockPos();
            PlayerEntity player = context.getPlayer();
            boolean foundBlock = false;

            for(int i = 0; i <= positionClicked.getY(); i++)
            {
                Block blockBelow = context.getWorld().getBlockState(positionClicked.down(i)).getBlock();
                if(isValuableBlock(blockBelow))
                {
                    outputValuableCoordinates(positionClicked, player, blockBelow);
                    foundBlock = true;
                    break;
                }

            }
            if(!foundBlock)
            {
                player.sendMessage(Text.translatable("item.demonshotmc.tracking_rod.no_valuables", false));
            }
        }
        context.getStack().damage(1, context.getPlayer(),
                (playerEntity -> playerEntity.sendToolBreakStatus(playerEntity.getActiveHand())));
        return super.useOnBlock(context);
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        if(Screen.hasShiftDown())
        {
            tooltip.add(Text.translatable("item.demonshotmc.pixium_tracking_rod.tooltip.shift"));
        }
        else
        {
            tooltip.add(Text.translatable("item.demonshotmc.more.info"));
        }
    }

    private static void outputValuableCoordinates(BlockPos positionClicked, PlayerEntity player, Block blockBelow) {
        player.sendMessage(Text.of("Found " + blockBelow.asItem().getName().getString() + " in the current path!"), false);
    }

    private boolean isValuableBlock(Block block)
    {
        return block == Blocks.DIAMOND_ORE || block == Blocks.EMERALD_ORE
                || block == Blocks.DEEPSLATE_DIAMOND_ORE || block == Blocks.DEEPSLATE_EMERALD_ORE
                || block == Blocks.DEEPSLATE_REDSTONE_ORE || block == Blocks.REDSTONE_ORE
                || block == Blocks.NETHER_QUARTZ_ORE || block == Blocks.SPAWNER
                || block == Blocks.END_PORTAL_FRAME || block == Blocks.ANCIENT_DEBRIS
                || block == ModBlock.PURPLE_PIXIUM_ORE_BLOCK || block == ModBlock.PIXIUM_ORE_BLOCK;
    }
}
