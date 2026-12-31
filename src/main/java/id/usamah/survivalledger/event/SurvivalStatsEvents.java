package id.usamah.survivalledger.event;

import id.usamah.survivalledger.statistics.SurvivalStats;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

public final class SurvivalStatsEvents {
	private static final long MILLIS_PER_SERVER_TICK = 50;

	private SurvivalStatsEvents() {}

	public static void register() {
		ServerTickEvents.END_SERVER_TICK.register(SurvivalStatsEvents::trackPlayTime);
		ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> {
			if (entity instanceof ServerPlayer player) {
				SurvivalStats.recordDeath(player);
			}
		});
	}

	private static void trackPlayTime(MinecraftServer server) {
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			SurvivalStats.addPlayTimeMillis(player, MILLIS_PER_SERVER_TICK);
		}
	}
}
