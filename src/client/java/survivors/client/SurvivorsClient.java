package survivors.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import survivors.abilities.bloodscent.ClientNametagData;
import survivors.Ability;
import survivors.Survivors;
import survivors.client.gui.AbilityChoiceMenu;
import survivors.client.gui.DisplayAbilitiesMenu;
import survivors.networking.OpenAbilityMenuPacket;
import survivors.networking.RequestAbilitiesPacket;
import survivors.networking.SendAbilitiesPacket;

public class SurvivorsClient implements ClientModInitializer {
	public static final KeyMapping.Category KEYMAPPING_CATEGORY = KeyMapping.Category.register(
			Survivors.id("survivors")
	);

	@Override
	public void onInitializeClient() {
		KeyMapping openMenuKey = KeyMappingHelper.registerKeyMapping(
				new KeyMapping(
						"key.survivors.open_menu",
						InputConstants.Type.KEYBOARD,
						InputConstants.KEY_NUMPAD0,
						KEYMAPPING_CATEGORY
				));

		ClientNametagData.register();
		ClientPlayConnectionEvents.DISCONNECT.register((listener, client) -> {
			ClientNametagData.clear(client.player.getUUID());
		});

		ClientPlayNetworking.registerGlobalReceiver(OpenAbilityMenuPacket.ID, (payload, context) -> {
			ClientLevel level = context.client().level;

			if (level == null) {
				return;
			}

			Ability ability1 = payload.choice1();
			Ability ability2 = payload.choice2();

			Minecraft.getInstance().gui.setScreen(
					new AbilityChoiceMenu(Component.empty(), ability1, ability2)
			);
		});

		ClientPlayNetworking.registerGlobalReceiver(SendAbilitiesPacket.TYPE, (payload, context) -> {
			ClientLevel level = context.client().level;

			if (level == null) {
				return;
			}

			Minecraft.getInstance().gui.setScreen(
					new DisplayAbilitiesMenu(Component.empty(), payload.abilities())
			);
		});

		ClientTickEvents.START_CLIENT_TICK.register(client -> {
			if (openMenuKey.consumeClick()){
				ClientPlayNetworking.send(new RequestAbilitiesPacket());
			}
		});
	}
}