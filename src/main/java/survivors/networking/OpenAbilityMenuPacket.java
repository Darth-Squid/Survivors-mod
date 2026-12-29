package survivors.networking;

import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import survivors.Ability;
import survivors.Survivors;

public record OpenAbilityMenuPacket(
        Ability choice1,
        Ability choice2
) implements CustomPacketPayload {

    public static final Type<OpenAbilityMenuPacket> ID =
            new Type<>(
                    Identifier.fromNamespaceAndPath(
                            Survivors.MOD_ID,
                            "open_ability_menu"
                    )
            );

    public static final StreamCodec<RegistryFriendlyByteBuf, Ability> ABILITY_CODEC =
            ByteBufCodecs.fromCodecWithRegistries(Ability.CODEC);

    public static final StreamCodec<RegistryFriendlyByteBuf, OpenAbilityMenuPacket> CODEC =
            StreamCodec.composite(
                    ABILITY_CODEC,
                    OpenAbilityMenuPacket::choice1,

                    ABILITY_CODEC,
                    OpenAbilityMenuPacket::choice2,

                    OpenAbilityMenuPacket::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}