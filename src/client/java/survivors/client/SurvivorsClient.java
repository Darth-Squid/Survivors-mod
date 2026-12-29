package survivors.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import survivors.Ability;
import survivors.client.gui.AbilityChoiceMenu;
import survivors.networking.OpenAbilityMenuPacket;

public class SurvivorsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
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
	}
}