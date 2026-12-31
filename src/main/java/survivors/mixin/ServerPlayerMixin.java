package survivors.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import survivors.SaveDataManager;

import static survivors.Abilities.BLOODSCENT;
import static survivors.abilities.bloodscent.NametagManager.updateNametag;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {

    @Shadow
    @Final
    private static Logger LOGGER;

    @Inject(method="hurtServer", at=@At("RETURN"))
    public void hurtServer(ServerLevel level, DamageSource source, float damage, CallbackInfoReturnable<Boolean> cir){
        ServerPlayer self = (ServerPlayer) (Object) this;

        for (ServerPlayer viewer :
                self.level().players()) {

            updateNametag(viewer, self);
        }

        Entity attacker = source.getEntity();
        if (attacker instanceof ServerPlayer player){
            SaveDataManager data = SaveDataManager.get(level.getServer());
            data.getAbilities(player.getUUID()).forEach(ability -> {
                if (ability.name.toString().equals(BLOODSCENT.name.toString())){
                    self.addEffect(new MobEffectInstance(MobEffects.GLOWING, 200, 0, true, true, true));
                }
            });
        }
    }
}
