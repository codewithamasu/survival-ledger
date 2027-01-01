package id.usamah.survivalledger.storage;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import com.mojang.serialization.Codec;

public final class PlayerStatsAttachments {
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
	public static final AttachmentType<Long> CRAFTING_ACTIONS = AttachmentRegistry.create(
		Identifier.parse("survival-ledger:crafting_actions"),
		builder -> builder.persistent(Codec.LONG).copyOnDeath()
			.syncWith(ByteBufCodecs.VAR_LONG, AttachmentSyncPredicate.targetOnly())
	);

	private PlayerStatsAttachments() {}
}
