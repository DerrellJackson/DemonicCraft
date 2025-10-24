package net.luck.demonshotmc.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.luck.demonshotmc.util.IEntityDataSaver;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;

public class ReturnHomeCommand {
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher, boolean dedicated)
    {
        dispatcher.register(CommandManager.literal("temptp").executes(ReturnHomeCommand::run));
    }

    private static int run(CommandContext<ServerCommandSource> context) throws CommandSyntaxException{
        IEntityDataSaver player = (IEntityDataSaver) context.getSource().getPlayer();

        //if 0 it contains nothing
        int[] temptppos = player.getPersistentData().getIntArray("temptppos");

        if(temptppos.length != 0){
            int[] playerPos = player.getPersistentData().getIntArray("temptppos");
            context.getSource().getPlayer().requestTeleport(playerPos[0], playerPos[1], playerPos[2]);

            context.getSource().sendFeedback(Text.of("§2You are at a temporary TP."), true);
            return 1;
        }
        else {
            context.getSource().sendFeedback(Text.of("§cUse /temptp set first! NOTE: The TP removes when leaving game!"), true);
            return -1;
        }
    }
}
