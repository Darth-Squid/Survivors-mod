package survivors.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import survivors.Ability;
import survivors.Survivors;
import survivors.client.gui.AbilityChoiceMenu;
import survivors.client.gui.DisplayAbilitiesMenu;
import survivors.networking.OpenAbilityMenuPacket;

import java.util.List;

public class SurvivorsClient implements ClientModInitializer {
	KeyMapping.Category KEYMAPPING_CATEGORY = KeyMapping.Category.register(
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

		if (openMenuKey.consumeClick()){
			Minecraft.getInstance().gui.setScreen(
					new DisplayAbilitiesMenu(Component.empty(), List.of())
			);
		}
	}
}