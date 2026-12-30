package survivors;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import static survivors.Survivors.PVP_IMMUNITY_TIME;
import static survivors.Survivors.rollAbilities;


public class SurvivorsCommand {
    public static void register(){
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("survivors")
                    .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS))
                    .then(Commands.literal("start")
                            .executes(SurvivorsCommand::start)
                    )
            );
        });
    }

    public static int start(CommandContext<CommandSourceStack> ctx){
        MinecraftServer server = ctx.getSource().getServer();

        PVP_IMMUNITY_TIME = 10; //30 * 60 * 20;

        server.getCommands().performPrefixedCommand(
                server.createCommandSourceStack(),
                "function survivors_core:x_start"
        );

        for (ServerPlayer player : ctx.getSource().getServer().getPlayerList().getPlayers()){
            rollAbilities(player);
        }

        return 1;
    }
}
