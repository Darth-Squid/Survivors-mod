package survivors.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import survivors.abilities.bloodscent.ClientNametagData;

import java.util.List;
import java.util.UUID;

public class CustomNametagRenderer {

    public static void render(
            AvatarRenderState state,
            PoseStack poseStack,
            SubmitNodeCollector collector,
            CameraRenderState camera
    ) {

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.level == null) return;
        if (!(minecraft.level.getEntity(state.id) instanceof Player player))
            return;

        UUID uuid = player.getUUID();

        List<Component> lines = ClientNametagData.get(uuid);

        if (lines.isEmpty()) return;

        for (int i = 0; i < lines.size(); i++) {

            Component line = lines.get(i);

            collector.submitNameTag(
                    poseStack,
                    state.nameTagAttachment,
                    10 * (i + 1),
                    line,
                    state.isDiscrete,
                    state.lightCoords,
                    camera
            );
        }
    }
}