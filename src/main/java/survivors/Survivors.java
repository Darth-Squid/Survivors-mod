package survivors;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import survivors.abilities.bloodscent.NametagPayload;
import survivors.networking.ConfirmAbilityPacket;
import survivors.networking.OpenAbilityMenuPacket;
import survivors.networking.RequestAbilitiesPacket;
import survivors.networking.SendAbilitiesPacket;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

import static survivors.Abilities.*;

public class Survivors implements ModInitializer {
	public static final String MOD_ID = "survivors";
	public static Map<ServerPlayer, Boolean> SAFE_FALL = new HashMap<>();

	public static int PVP_IMMUNITY_TIME = 0;

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final Map<UUID, List<Ability>> PEOPLE_WHO_NEED_ABILITIES = new HashMap<>();
	private static final Map<UUID, Integer> LAST_ABILITY_MILESTONE = new HashMap<>();

	@Override
	public void onInitialize() {
		PayloadTypeRegistry.clientboundPlay().register(OpenAbilityMenuPacket.ID, OpenAbilityMenuPacket.CODEC);
		PayloadTypeRegistry.clientboundPlay().register(SendAbilitiesPacket.TYPE, SendAbilitiesPacket.CODEC);
		PayloadTypeRegistry.clientboundPlay().register(NametagPayload.TYPE, NametagPayload.CODEC);

		PayloadTypeRegistry.serverboundPlay().register(ConfirmAbilityPacket.TYPE, ConfirmAbilityPacket.CODEC);
		PayloadTypeRegistry.serverboundPlay().register(RequestAbilitiesPacket.TYPE, RequestAbilitiesPacket.CODEC);

		SurvivorsCommand.register();

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			SaveDataManager data = SaveDataManager.get(server);
			ServerLevel ow = server.getLevel(Level.OVERWORLD);

			if (PVP_IMMUNITY_TIME > 0){
				ow.getGameRules().set(GameRules.PVP, true, ow.getServer());
				PVP_IMMUNITY_TIME--;
			}
			else if (ow.getGameRules().get(GameRules.PVP)){
				ow.getGameRules().set(GameRules.PVP, false, ow.getServer());
			}

			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				ServerLevel level = player.level();

				if (Ability.hasAbility(player, LUCK)){
					player.addEffect(new MobEffectInstance(MobEffects.LUCK, 10, 0, true, true, true));
				}

				ChatFormatting color;

				if (PVP_IMMUNITY_TIME > 30 * 60 * 20){
					color = ChatFormatting.DARK_GREEN;
				} else if (PVP_IMMUNITY_TIME > 20 * 60 * 20) {
					color = ChatFormatting.GREEN;
				} else if (PVP_IMMUNITY_TIME > 10 * 60 * 20) {
					color = ChatFormatting.YELLOW;
				} else if (PVP_IMMUNITY_TIME > 5 * 60 * 20) {
					color = ChatFormatting.RED;
				}
				else {
					color = ChatFormatting.DARK_RED;
				}

				if (PVP_IMMUNITY_TIME > 0) {
					player.sendSystemMessage(
							Component.literal("Grace period: ").withStyle(style -> style.withColor(ChatFormatting.GREEN))
									.append(ticksToTime(PVP_IMMUNITY_TIME, color))
							, true);
				}


				//PUT OTHER TICK CODE ABOVE THIS BIT
				UUID uuid = player.getUUID();
				List<Ability> abilities = data.getAbilities(uuid);

				AtomicBoolean hasHaste = new AtomicBoolean(false);
				abilities.forEach(ability -> {
					if (ability.equals(HASTE)) {
						hasHaste.set(true);
					}
				});

				if (hasHaste.get()) player.addEffect(new MobEffectInstance(MobEffects.HASTE, 1, 0, true, true, true));

				if (PEOPLE_WHO_NEED_ABILITIES.containsKey(uuid)) {
					continue;
				}

				int milestone = player.experienceLevel / 10;

				if (milestone <= 0) {
					continue;
				}

				if (milestone <= LAST_ABILITY_MILESTONE.getOrDefault(uuid, 0)) {
					continue;
				}

				rollAbilities(player);
			}
		});

		ServerPlayNetworking.registerGlobalReceiver(ConfirmAbilityPacket.TYPE, (payload, context) -> {context.server().execute(() -> {
						ServerPlayer player = context.player();
						UUID uuid = player.getUUID();

						List<Ability> offered = PEOPLE_WHO_NEED_ABILITIES.get(uuid);

						if (offered == null || !offered.contains(payload.ability())) {
							return;
						}

						SaveDataManager data = SaveDataManager.get(context.server());

						if (data.getAbilities(uuid).contains(payload.ability())) {
							return;
						}

						data.addAbility(uuid, payload.ability());
						LAST_ABILITY_MILESTONE.put(uuid, player.experienceLevel / 10);
						PEOPLE_WHO_NEED_ABILITIES.remove(uuid);

						//If ability gives attribute modifiers apply them here

						if (payload.ability().equals(AGILE)){
							player.getAttribute(Attributes.WATER_MOVEMENT_EFFICIENCY).addTransientModifier(AGILITY_BONUS);
							player.getAttribute(Attributes.SAFE_FALL_DISTANCE).addTransientModifier(AGILITY_FALL_DAMAGE_BONUS);
						}

						if (payload.ability().equals(RESILIENCE)){
							player.getAttribute(Attributes.ARMOR).addTransientModifier(RESILIENCE_ARMOUR_BONUS);
							player.getAttribute(Attributes.ARMOR_TOUGHNESS).addTransientModifier(RESILIENCE_ARMOUR_TOUGHNESS_BONUS);
						}

						if (payload.ability().equals(STRENGTH)){
							player.getAttribute(Attributes.ATTACK_DAMAGE).addTransientModifier(STRENGTH_BONUS);
						}

						if (payload.ability().equals(STURDY)){
							player.getAttribute(Attributes.KNOCKBACK_RESISTANCE).addTransientModifier(STURDY_BONUS);
						}

						if (payload.ability().equals(HEARTY)){
							player.getAttribute(Attributes.MAX_HEALTH).addTransientModifier(HEARTY_BONUS);
						}
					});
				}
		);

		ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
			PEOPLE_WHO_NEED_ABILITIES.remove(handler.player.getUUID());
		});

		ServerPlayNetworking.registerGlobalReceiver(RequestAbilitiesPacket.TYPE, (payload, context) -> {
			SaveDataManager data = SaveDataManager.get(context.server());

			ServerPlayNetworking.send(context.player(), new SendAbilitiesPacket(data.getAbilities(context.player().getUUID())));
		});
	}

	public static void rollAbilities(ServerPlayer player){
		SaveDataManager data = SaveDataManager.get(player.level().getServer());

		UUID uuid = player.getUUID();
		List<Ability> abilities = data.getAbilities(uuid);

		List<Ability> missing = ABILITIES.stream().filter(ability -> !abilities.contains(ability)).toList();

		if (missing.size() < 2) {
			return;
		}

		RandomSource random = player.level().getRandom();

		Ability choice1 = missing.get(random.nextInt(missing.size()));
		missing = missing.stream().filter(ability -> !ability.equals(choice1)).toList();
		Ability choice2 = missing.get(random.nextInt(missing.size()));
		PEOPLE_WHO_NEED_ABILITIES.put(uuid, List.of(choice1, choice2));

		ServerPlayNetworking.send(player, new OpenAbilityMenuPacket(choice1, choice2));
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static Component ticksToTime(int ticks, ChatFormatting colour){
		int totalSeconds = ticks / 20;

		int hours = totalSeconds / 3600;
		int mins = (totalSeconds % 3600) / 60;
		int seconds = totalSeconds % 60;

		String text = "";
		if (hours > 0){
			text += String.format("%dh ", hours);
		}
		if (mins > 0){
			text += String.format("%dm ", mins);
		}
		text += String.format("%ds", seconds);

		return Component.literal(text).withStyle(style -> style.withColor(colour));
	}

	public static Component ticksToTime(int ticks) {
		int totalSeconds = ticks / 20;

		int hours = totalSeconds / 3600;
		int mins = (totalSeconds % 3600) / 60;
		int seconds = totalSeconds % 60;

		String text = "";
		if (hours > 0){
			text += String.format("%dh ", hours);
		}
		if (mins > 0){
			text += String.format("%dm ", mins);
		}
		text += String.format("%ds", seconds);

		return Component.literal(text);
	}
}
