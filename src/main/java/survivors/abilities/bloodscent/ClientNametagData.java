package survivors.abilities.bloodscent;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.chat.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ClientNametagData {

    private static final Map<UUID, List<Component>> NAMETAGS = new HashMap<>();

    public static void register() {

        ClientPlayNetworking.registerGlobalReceiver(
                NametagPayload.TYPE,
                (payload, context) -> {

                    NAMETAGS.put(
                            payload.player(),
                            List.copyOf(payload.lines())
                    );

                }
        );
    }

    public static List<Component> get(UUID player) {
        return NAMETAGS.getOrDefault(player, List.of());
    }

    public static void clear(UUID player) {
        NAMETAGS.remove(player);
    }

    public static void clearAll() {
        NAMETAGS.clear();
    }
}