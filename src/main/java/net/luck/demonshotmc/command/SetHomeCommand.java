package net.luck.demonshotmc.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.luck.demonshotmc.util.IEntityDataSaver;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class SetHomeCommand
{
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher, boolean dedicated)
    {
        dispatcher.register(CommandManager.literal("temptp").then(CommandManager.literal("set").executes(SetHomeCommand::run)));
    }

    public static int run(CommandContext<ServerCommandSource> context) throws CommandSyntaxException
    {
        IEntityDataSaver player = (IEntityDataSaver) context.getSource().getPlayer();
        BlockPos playerPos = context.getSource().getPlayer().getBlockPos();
        String pos = "§l(" + playerPos.getX() + "§l, " + playerPos.getY() + "§l, " + playerPos.getZ() + "§l)";

        player.getPersistentData().putIntArray("temptppos", new int[] {playerPos.getX(), playerPos.getY(), playerPos.getZ()});

        context.getSource().sendFeedback(Text.of("§3Set TP at " + pos + "§e NOTE: Removes upon QUIT."), true);
        return 1;
    }
}
