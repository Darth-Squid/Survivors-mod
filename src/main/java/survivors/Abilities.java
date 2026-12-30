package survivors;

import net.minecraft.resources.Identifier;

import java.util.List;

import static survivors.Survivors.MOD_ID;

public class Abilities {
    //Define abilities here
    public static final Ability BLOODSCENT = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "bloodscent"), "You can see people's health above their heads, and hitting a player gives them glowing for 10 seconds", AbilityClass.PASSIVE);

    //And then add them to this list
    public static final List<Ability> ABILITIES = List.of(
            BLOODSCENT,
            new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "example"), "This is an example ability!", AbilityClass.PASSIVE),
            new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "example"), "This is an example ability!", AbilityClass.PASSIVE),
            new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "example"), "This is an example ability!", AbilityClass.PASSIVE),
            new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "example"), "This is an example ability!", AbilityClass.PASSIVE),
            new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "example"), "This is an example ability!", AbilityClass.PASSIVE)

    );
}
