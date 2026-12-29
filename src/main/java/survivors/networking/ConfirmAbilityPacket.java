package survivors.networking;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import survivors.Ability;
import survivors.Survivors;

public record ConfirmAbilityPacket (Ability ability) implements CustomPacketPayload {
    public static final StreamCodec<RegistryFriendlyByteBuf, Ability> ABILITY_CODEC =
            ByteBufCodecs.fromCodecWithRegistries(Ability.CODEC);

    public static final Identifier CONFIRM_ABILITY_PACKET = Survivors.id("confirm_ability");
    public static final CustomPacketPayload.Type<ConfirmAbilityPacket> TYPE = new CustomPacketPayload.Type<>(CONFIRM_ABILITY_PACKET);
    public static final StreamCodec<RegistryFriendlyByteBuf, ConfirmAbilityPacket> CODEC = StreamCodec.composite(ABILITY_CODEC, ConfirmAbilityPacket::ability, ConfirmAbilityPacket::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}