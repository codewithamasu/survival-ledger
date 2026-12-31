package id.usamah.survivalledger;

import id.usamah.survivalledger.command.LedgerCommand;
import id.usamah.survivalledger.event.SurvivalStatsEvents;
import net.fabricmc.api.ModInitializer;

public final class SurvivalLedger implements ModInitializer {
	@Override
	public void onInitialize() {
		SurvivalStatsEvents.register();
		LedgerCommand.register();
	}
}
