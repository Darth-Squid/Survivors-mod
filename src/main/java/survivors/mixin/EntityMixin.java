package survivors.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import survivors.SaveDataManager;

import java.util.concurrent.atomic.AtomicBoolean;

import static com.mojang.text2speech.Narrator.LOGGER;
import static survivors.Abilities.STALKER;

@Mixin(Player.class)
public class EntityMixin {
    @Inject(
            method = "playSound",
            at = @At("HEAD"),
            cancellable = true
    )
    private void bliss$preventPlayerSounds(
            SoundEvent sound,
            float volume,
            float pitch,
            CallbackInfo ci
    ) {
        Entity self = (Entity) (Object) this;

        if (!(self instanceof Player player)) return;

        SaveDataManager data = SaveDataManager.get(player.level().getServer());

        AtomicBoolean isSilenced = new AtomicBoolean(false);
        data.getAbilities(player.getUUID()).forEach(action -> {
            if (action.equals(STALKER)){
                isSilenced.set(true);
            }
        });

        if (isSilenced.get()) {
            ci.cancel();
        }
    }

    @Inject(
            method = "playSound",
            at = @At("HEAD"),
            cancellable = true
    )
    private void survivors$preventPlayerSounds(
            SoundEvent sound,
            float volume,
            float pitch,
            CallbackInfo ci
    ) {
        Entity self = (Entity) (Object) this;

        if (!(self instanceof Player player)) return;

        SaveDataManager data = SaveDataManager.get(player.level().getServer());

        AtomicBoolean isSilenced = new AtomicBoolean(false);
        data.getAbilities(player.getUUID()).forEach(action -> {
            if (action.equals(STALKER)){
                isSilenced.set(true);
            }
        });

        if (isSilenced.get()) {
            ci.cancel();
        }
    }
}
