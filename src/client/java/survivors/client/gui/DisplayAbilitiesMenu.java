package survivors.client.gui;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import survivors.Ability;

import java.util.List;

public class DisplayAbilitiesMenu extends Screen {
    public final List<Ability> abilities;

    public DisplayAbilitiesMenu(Component title, List<Ability> abilities) {
        super(title);
        this.abilities = abilities;
    }

    //This gui should display all the player's abilities/buffs. Feel free to colour them by category or smth.
}
