package survivors.networking;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import survivors.Ability;
import survivors.Survivors;

import java.util.List;

public record SendAbilitiesPacket(List<Ability> abilities) implements CustomPacketPayload {

    public static final StreamCodec<RegistryFriendlyByteBuf, Ability> ABILITY_CODEC = ByteBufCodecs.fromCodecWithRegistries(Ability.CODEC);
    public static final Type<SendAbilitiesPacket> TYPE = new Type<>(Survivors.id("send_abilities"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SendAbilitiesPacket> CODEC = StreamCodec.composite(ABILITY_CODEC.apply(ByteBufCodecs.list()), SendAbilitiesPacket::abilities, SendAbilitiesPacket::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}