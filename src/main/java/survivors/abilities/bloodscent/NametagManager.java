package survivors.abilities.bloodscent;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import survivors.SaveDataManager;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

import static com.mojang.text2speech.Narrator.LOGGER;
import static survivors.Abilities.BLOODSCENT;

public class NametagManager {

    public static void updateNametag(
            ServerPlayer viewer,
            ServerPlayer target
    ) {
        if (viewer.level().isClientSide()) return;
        SaveDataManager data = SaveDataManager.get(viewer.level().getServer());
        AtomicBoolean canSeeExtraInfo = new AtomicBoolean(false); //No clue what an atomic boolean is, intelliJ told me to do it
        data.getAbilities(viewer.getUUID()).forEach(ability -> {
            if (ability.name.toString().equals(BLOODSCENT.name.toString())){
                canSeeExtraInfo.set(true);
            }
        });

        if (!canSeeExtraInfo.get()) {
            ServerPlayNetworking.send(
                    viewer,
                    new NametagPayload(
                            target.getUUID(),
                            List.of()
                    )
            );
            return;
        }

        List<Component> lines = List.of(
                Component.literal("♥")
                        .withStyle(style -> style.withColor(ChatFormatting.RED))
                        .append(
                                Component.literal(String.format(": %s", target.getHealth()))
                                        .withStyle(style -> style.withColor(ChatFormatting.WHITE))
                        )
        );

        ServerPlayNetworking.send(
                viewer,
                new NametagPayload(
                        target.getUUID(),
                        lines
                )
        );
    }
}