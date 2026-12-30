package survivors;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;

import static survivors.Survivors.MOD_ID;

public class Abilities {
    //Define abilities here
    public static final Ability BLOODSCENT = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "bloodscent"), "You can see people's health above their heads, and hitting a player gives them glowing for 10 seconds", AbilityClass.PASSIVE);
    public static final Ability AGILE = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "agile"), "+ 20% movement speed, +2 blocks safe fall distance, +20% water swim speed (Does not stack with the 20% movement)", AbilityClass.PASSIVE);
    public static final Ability HASTE = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "haste"), "+ 20% mining speed (aka permanent haste 1)", AbilityClass.PASSIVE);

    //And then add them to this list
    public static final List<Ability> ABILITIES = List.of(
            BLOODSCENT,
            AGILE,
            HASTE,
            new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "example"), "This is an example ability!", AbilityClass.PASSIVE)

    );

    public static final AttributeModifier AGILITY_BONUS =
            new AttributeModifier(
                    Identifier.fromNamespaceAndPath(MOD_ID, "agility_bonus"),
                    0.2, //20% increase
                    AttributeModifier.Operation.ADD_MULTIPLIED_BASE
            );

    public static final AttributeModifier AGILITY_FALL_DAMAGE_BONUS =
            new AttributeModifier(
                    Identifier.fromNamespaceAndPath(MOD_ID, "agility_fall_damage_bonus"),
                    2, //+ 2 blocks
                    AttributeModifier.Operation.ADD_VALUE
            );
}