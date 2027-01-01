package id.usamah.survivalledger.client.hud;

import id.usamah.survivalledger.statistics.SurvivalStats;
import id.usamah.survivalledger.storage.PlayerStatsAttachments;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class SurvivalLedgerHud {
	private static final KeyMapping TOGGLE_HUD = KeyMappingHelper.registerKeyMapping(
		new KeyMapping("key.survival-ledger.toggle_hud", InputConstants.Type.KEYBOARD, 72, KeyMapping.Category.MISC)
	);
	private static boolean visible = true;

	private SurvivalLedgerHud() {}

	public static void register() {
		HudElementRegistry.addLast(Identifier.parse("survival-ledger:ledger_panel"), graphics -> {
			while (TOGGLE_HUD.consumeClick()) {
				visible = !visible;
			}
			if (!visible) {
				return;
			}

			Minecraft minecraft = Minecraft.getInstance();
			if (minecraft.player == null) {
				return;
			}

			long playTime = Math.max(0, minecraft.player.getAttachedOrElse(PlayerStatsAttachments.PLAY_TIME_MILLIS, 0L)) / 1_000;
			int deaths = Math.max(0, minecraft.player.getAttachedOrElse(PlayerStatsAttachments.DEATHS, 0));
			long craftingActions = Math.max(0, minecraft.player.getAttachedOrElse(PlayerStatsAttachments.CRAFTING_ACTIONS, 0L));
			int x = 8;
			int y = 8;
			int width = 140;
			graphics.fill(x - 4, y - 4, x + width, y + 47, 0x99000000);
			graphics.text(minecraft.font, Component.literal("SURVIVAL LEDGER"), x, y, 0xFFFFFFFF);
			graphics.text(minecraft.font,
				Component.literal("Time  " + SurvivalStats.formatDuration(playTime)), x, y + 12, 0xFFE0E0E0);
			graphics.text(minecraft.font, Component.literal("Deaths  " + deaths), x, y + 23, 0xFFE0E0E0);
			graphics.text(minecraft.font, Component.literal("Crafts  " + craftingActions), x, y + 34, 0xFFE0E0E0);
		});
	}
}
