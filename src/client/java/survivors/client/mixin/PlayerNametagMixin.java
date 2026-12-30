package survivors.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import survivors.client.CustomNametagRenderer;

@Mixin(AvatarRenderer.class)
public class PlayerNametagMixin {

    @Inject(
            method = "submitNameDisplay*",
            at = @At("TAIL")
    )
    private void bliss$renderExtraNametag(
            AvatarRenderState state,
            PoseStack poseStack,
            SubmitNodeCollector collector,
            CameraRenderState camera,
            CallbackInfo ci
    ) {
        CustomNametagRenderer.render(
                state,
                poseStack,
                collector,
                camera
        );
    }
}