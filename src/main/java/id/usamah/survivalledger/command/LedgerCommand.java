package id.usamah.survivalledger.command;

import id.usamah.survivalledger.statistics.SurvivalStats;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import static net.minecraft.commands.Commands.literal;

public final class LedgerCommand {
	private LedgerCommand() {}

	public static void register() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
			dispatcher.register(literal("ledger").executes(context -> {
				ServerPlayer player = context.getSource().getPlayerOrException();
				long seconds = SurvivalStats.playTimeMillis(player) / 1_000;
				context.getSource().sendSuccess(
					() -> Component.literal("Survival time: " + SurvivalStats.formatDuration(seconds)
						+ " | Deaths: " + SurvivalStats.deaths(player)
						+ " | Crafting actions: " + SurvivalStats.craftingActions(player)), false);
				return 1;
			}))
		);
	}
}
