package survivors.networking;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import static survivors.Survivors.MOD_ID;

public record RequestAbilitiesPacket() implements CustomPacketPayload {

    public static final Type<RequestAbilitiesPacket> TYPE = new Type<>(Identifier.fromNamespaceAndPath(MOD_ID, "request_abilities"));
    public static final StreamCodec<RegistryFriendlyByteBuf, RequestAbilitiesPacket> CODEC = StreamCodec.unit(new RequestAbilitiesPacket());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}