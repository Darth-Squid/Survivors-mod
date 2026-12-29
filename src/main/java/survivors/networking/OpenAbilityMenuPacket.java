package survivors.networking;

import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import survivors.Survivors;

public class OpenAbilityMenuPacket implements CustomPacketPayload {
    public static final Identifier SUMMON_LIGHTNING_PAYLOAD_ID = Identifier.fromNamespaceAndPath(Survivors.MOD_ID, "summon_lightning");
    public static final CustomPacketPayload.Type<OpenAbilityMenuPacket> ID = new CustomPacketPayload.Type<>(SUMMON_LIGHTNING_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, OpenAbilityMenuPacket> CODEC = StreamCodec.unit(OpenAbilityMenuPacket::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}