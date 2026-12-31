package id.usamah.survivalledger;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import com.mojang.serialization.Codec;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static net.minecraft.commands.Commands.literal;

public final class SurvivalLedger implements ModInitializer {
	private static final AttachmentType<Long> PLAY_TIME_SECONDS = AttachmentRegistry.create(
		Identifier.parse("survival-ledger:play_time_seconds"),
		builder -> builder.persistent(Codec.LONG).copyOnDeath()
	);
	private static final Map<UUID, Long> LAST_UPDATE_NANOS = new HashMap<>();
	private static final Map<UUID, Long> REMAINDER_NANOS = new HashMap<>();

	@Override
	public void onInitialize() {
		ServerTickEvents.END_SERVER_TICK.register(SurvivalLedger::trackPlayTime);
		ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
			UUID playerId = handler.player.getUUID();
			LAST_UPDATE_NANOS.remove(playerId);
			REMAINDER_NANOS.remove(playerId);
		});
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
			dispatcher.register(literal("ledger").executes(context -> {
				ServerPlayer player = context.getSource().getPlayerOrException();
				long seconds = getPlayTimeSeconds(player);
				context.getSource().sendSuccess(
					() -> Component.literal("Survival time: " + formatDuration(seconds)), false);
				return 1;
			}))
		);
	}

	private static void trackPlayTime(MinecraftServer server) {
		long now = System.nanoTime();
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			UUID playerId = player.getUUID();
			Long previous = LAST_UPDATE_NANOS.put(playerId, now);
			if (previous == null) {
				continue;
			}

			long elapsedNanos = Math.max(0, now - previous) + REMAINDER_NANOS.getOrDefault(playerId, 0L);
			long elapsedSeconds = elapsedNanos / 1_000_000_000L;
			REMAINDER_NANOS.put(playerId, elapsedNanos % 1_000_000_000L);
			if (elapsedSeconds > 0) {
				player.setAttached(PLAY_TIME_SECONDS, getPlayTimeSeconds(player) + elapsedSeconds);
			}
		}
	}

	private static long getPlayTimeSeconds(ServerPlayer player) {
		return Math.max(0, player.getAttachedOrElse(PLAY_TIME_SECONDS, 0L));
	}

	private static String formatDuration(long totalSeconds) {
		long hours = totalSeconds / 3600;
		long minutes = (totalSeconds % 3600) / 60;
		long seconds = totalSeconds % 60;
		return "%d:%02d:%02d".formatted(hours, minutes, seconds);
	}
}
