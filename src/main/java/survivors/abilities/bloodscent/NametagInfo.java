package survivors.abilities.bloodscent;

import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.UUID;

public record NametagInfo(
        UUID player,
        List<Component> lines
) {
    public NametagInfo {
        lines = List.copyOf(lines);
    }
}