package id.usamah.survivalledger;

import id.usamah.survivalledger.client.hud.SurvivalLedgerHud;
import net.fabricmc.api.ClientModInitializer;

public final class SurvivalLedgerClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		SurvivalLedgerHud.register();
	}
}
