package survivors;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.resources.Identifier;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.util.RandomSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import survivors.networking.ConfirmAbilityPacket;
import survivors.networking.OpenAbilityMenuPacket;
import survivors.networking.RequestAbilitiesPacket;
import survivors.networking.SendAbilitiesPacket;

import java.util.*;

public class Survivors implements ModInitializer {
	public static final String MOD_ID = "survivors";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final List<Ability> ABILITIES = List.of(
			new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "double_jump"), "Lets you double jump", AbilityClass.MOVEMENT), //Example ability
			new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "knockback_resistance"), "+ 10% less knockback when getting hit", AbilityClass.DEFENSIVE),
			new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "bloodscent"), "You can see people's health above their heads", AbilityClass.PASSIVE)
	);
	private static final Map<UUID, List<Ability>> PEOPLE_WHO_NEED_ABILITIES = new HashMap<>();
	private static final Map<UUID, Integer> LAST_ABILITY_MILESTONE = new HashMap<>();

	@Override
	public void onInitialize() {
		PayloadTypeRegistry.clientboundPlay().register(OpenAbilityMenuPacket.ID, OpenAbilityMenuPacket.CODEC);
		PayloadTypeRegistry.clientboundPlay().register(SendAbilitiesPacket.TYPE, SendAbilitiesPacket.CODEC);

		PayloadTypeRegistry.serverboundPlay().register(ConfirmAbilityPacket.TYPE, ConfirmAbilityPacket.CODEC);
		PayloadTypeRegistry.serverboundPlay().register(RequestAbilitiesPacket.TYPE, RequestAbilitiesPacket.CODEC);

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			SaveDataManager data = SaveDataManager.get(server);

			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				UUID uuid = player.getUUID();
				List<Ability> abilities = data.getAbilities(uuid);

				if (PEOPLE_WHO_NEED_ABILITIES.containsKey(uuid)) {
					continue;
				}

				int milestone = player.experienceLevel / 10;

				if (milestone <= LAST_ABILITY_MILESTONE.getOrDefault(uuid, 0)) {
					continue;
				}

				List<Ability> missing = ABILITIES.stream().filter(ability -> !abilities.contains(ability)).toList();

				if (missing.size() < 2) {
					continue;
				}

				RandomSource random = player.level().getRandom();

				Ability choice1 = missing.get(random.nextInt(missing.size()));
				missing = missing.stream().filter(ability -> !ability.equals(choice1)).toList();
				Ability choice2 = missing.get(random.nextInt(missing.size()));
				PEOPLE_WHO_NEED_ABILITIES.put(uuid, List.of(choice1, choice2));
				LAST_ABILITY_MILESTONE.put(uuid, milestone);

				ServerPlayNetworking.send(player, new OpenAbilityMenuPacket(choice1, choice2));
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

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
