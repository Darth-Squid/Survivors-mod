package survivors;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.resources.Identifier;

import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class Survivors implements ModInitializer {
	public static final String MOD_ID = "survivors";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final List<Ability> ABILITIES = List.of(
			new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "double_jump"), "Lets you double jump", AbilityClass.MOVEMENT) //Example ability
	);
	public static List<ServerPlayer> PEOPLE_WHO_NEED_ABILITIES = new ArrayList<>();


	@Override
	public void onInitialize() {
		ServerLifecycleEvents.SERVER_STARTING.register(server -> {
			SaveDataManager data = SaveDataManager.get(server);

			for (ServerPlayer player : server.getPlayerList().getPlayers()){
				List<Ability> abilities = data.getAbilities(player.getUUID());

				if (player.experienceLevel % 10 == 0 && !PEOPLE_WHO_NEED_ABILITIES.contains(player)){
					PEOPLE_WHO_NEED_ABILITIES.add(player);

				}
			}
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
