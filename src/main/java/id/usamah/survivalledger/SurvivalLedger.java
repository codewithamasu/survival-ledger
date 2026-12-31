package id.usamah.survivalledger;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import com.mojang.serialization.Codec;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static net.minecraft.commands.Commands.literal;

public final class SurvivalLedger implements ModInitializer {
	public static final AttachmentType<Long> PLAY_TIME_MILLIS = AttachmentRegistry.create(
		Identifier.parse("survival-ledger:play_time_millis"),
		builder -> builder.persistent(Codec.LONG).copyOnDeath()
			.syncWith(ByteBufCodecs.VAR_LONG, AttachmentSyncPredicate.targetOnly())
	);
	public static final AttachmentType<Integer> DEATHS = AttachmentRegistry.create(
		Identifier.parse("survival-ledger:deaths"),
		builder -> builder.persistent(Codec.INT).copyOnDeath()
			.syncWith(ByteBufCodecs.VAR_INT, AttachmentSyncPredicate.targetOnly())
	);
	private static final Map<UUID, Long> LAST_UPDATE_NANOS = new HashMap<>();

	@Override
	public void onInitialize() {
		ServerTickEvents.END_SERVER_TICK.register(SurvivalLedger::trackPlayTime);
		ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> {
			if (entity instanceof ServerPlayer player) {
				int deaths = Math.max(0, player.getAttachedOrElse(DEATHS, 0));
				player.setAttached(DEATHS, deaths + 1);
			}
		});
		ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
			UUID playerId = handler.player.getUUID();
			LAST_UPDATE_NANOS.remove(playerId);
		});
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
			dispatcher.register(literal("ledger").executes(context -> {
				ServerPlayer player = context.getSource().getPlayerOrException();
				long seconds = getPlayTimeMillis(player) / 1_000;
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

			long elapsedMillis = Math.max(0, now - previous) / 1_000_000L;
			if (elapsedMillis > 0) {
				player.setAttached(PLAY_TIME_MILLIS, getPlayTimeMillis(player) + elapsedMillis);
			}
		}
	}

	private static long getPlayTimeMillis(ServerPlayer player) {
		return Math.max(0, player.getAttachedOrElse(PLAY_TIME_MILLIS, 0L));
	}

	private static String formatDuration(long totalSeconds) {
		long hours = totalSeconds / 3600;
		long minutes = (totalSeconds % 3600) / 60;
		long seconds = totalSeconds % 60;
		return "%d:%02d:%02d".formatted(hours, minutes, seconds);
	}
}
