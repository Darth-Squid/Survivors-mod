package survivors.abilities.bloodscent;

import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static survivors.Survivors.MOD_ID;

public record NametagPayload(
        UUID player,
        List<Component> lines
) implements CustomPacketPayload {

    public static final Type<NametagPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(
                    MOD_ID, "nametag_info"
            ));

    public static final StreamCodec<RegistryFriendlyByteBuf, NametagPayload> CODEC =
            StreamCodec.composite(
                    UUIDUtil.STREAM_CODEC,
                    NametagPayload::player,

                    ByteBufCodecs.collection(
                            ArrayList::new,
                            ComponentSerialization.STREAM_CODEC,
                            8
                    ),
                    NametagPayload::lines,

                    NametagPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}