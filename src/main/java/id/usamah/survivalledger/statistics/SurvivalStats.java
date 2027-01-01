package id.usamah.survivalledger.statistics;

import id.usamah.survivalledger.storage.PlayerStatsAttachments;
import net.minecraft.server.level.ServerPlayer;

public final class SurvivalStats {
	private SurvivalStats() {}

	public static long playTimeMillis(ServerPlayer player) {
		return Math.max(0, player.getAttachedOrCreate(PlayerStatsAttachments.PLAY_TIME_MILLIS));
	}

	public static int deaths(ServerPlayer player) {
		return Math.max(0, player.getAttachedOrCreate(PlayerStatsAttachments.DEATHS));
	}

	public static long craftingActions(ServerPlayer player) {
		return Math.max(0, player.getAttachedOrCreate(PlayerStatsAttachments.CRAFTING_ACTIONS));
	}

	public static void addPlayTimeMillis(ServerPlayer player, long elapsedMillis) {
		if (elapsedMillis > 0) {
			player.setAttached(PlayerStatsAttachments.PLAY_TIME_MILLIS, playTimeMillis(player) + elapsedMillis);
		}
	}

	public static void syncCurrentValues(ServerPlayer player) {
		player.setAttached(PlayerStatsAttachments.PLAY_TIME_MILLIS, playTimeMillis(player));
		player.setAttached(PlayerStatsAttachments.DEATHS, deaths(player));
		player.setAttached(PlayerStatsAttachments.CRAFTING_ACTIONS, craftingActions(player));
	}

	public static void recordDeath(ServerPlayer player) {
		player.setAttached(PlayerStatsAttachments.DEATHS, deaths(player) + 1);
	}

	public static void recordCraftingAction(ServerPlayer player) {
		player.setAttached(PlayerStatsAttachments.CRAFTING_ACTIONS, craftingActions(player) + 1);
	}

	public static String formatDuration(long totalSeconds) {
		return "%d:%02d:%02d".formatted(totalSeconds / 3600, (totalSeconds % 3600) / 60, totalSeconds % 60);
	}
}
