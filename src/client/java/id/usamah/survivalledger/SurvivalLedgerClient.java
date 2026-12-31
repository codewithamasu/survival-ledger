package id.usamah.survivalledger;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class SurvivalLedgerClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		HudElementRegistry.addLast(Identifier.parse("survival-ledger:ledger_panel"), graphics -> {
			Minecraft minecraft = Minecraft.getInstance();
			if (minecraft.player == null) {
				return;
			}

			long playTime = Math.max(0, minecraft.player.getAttachedOrElse(SurvivalLedger.PLAY_TIME_MILLIS, 0L)) / 1_000;
			int deaths = Math.max(0, minecraft.player.getAttachedOrElse(SurvivalLedger.DEATHS, 0));
			int x = 8;
			int y = 8;
			int width = 126;
			graphics.fill(x - 4, y - 4, x + width, y + 35, 0x99000000);
			graphics.text(minecraft.font, Component.literal("SURVIVAL LEDGER"), x, y, 0xFFFFFFFF);
			graphics.text(minecraft.font, Component.literal("Time  " + formatDuration(playTime)), x, y + 12, 0xFFE0E0E0);
			graphics.text(minecraft.font, Component.literal("Deaths  " + deaths), x, y + 23, 0xFFE0E0E0);
		});
	}

	private static String formatDuration(long totalSeconds) {
		return "%d:%02d:%02d".formatted(totalSeconds / 3600, (totalSeconds % 3600) / 60, totalSeconds % 60);
	}
}
