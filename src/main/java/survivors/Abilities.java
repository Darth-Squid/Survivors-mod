package survivors;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;

import static survivors.Survivors.MOD_ID;

public class Abilities {
    //Define abilities here
    public static final Ability BLOODSCENT = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "bloodscent"), "You can see people's health above their heads, and hitting a player gives them glowing for 10 seconds", AbilityClass.PASSIVE);
    public static final Ability AGILE = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "agile"), "+2 blocks safe fall distance, +30% water swim speed", AbilityClass.MOVEMENT);
    public static final Ability HASTE = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "haste"), "+ 20% mining speed (aka permanent haste 1)", AbilityClass.PASSIVE);
    public static final Ability STALKER = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "stalker"), "You no longer make any noise (Currently broken)", AbilityClass.PASSIVE);
    public static final Ability RESILIENCE = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "resilience"), "+ 3 armour, + 2 armour toughness", AbilityClass.DEFENSIVE);
    public static final Ability STRENGTH = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "strength"), "+ 2 attack damage", AbilityClass.OFFENSIVE);
    public static final Ability FEATHER_FALL = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "feather_falling"), "- 20% fall damage", AbilityClass.DEFENSIVE);
    public static final Ability STURDY = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "sturdy"), "- 70% knockback taken", AbilityClass.DEFENSIVE);
    public static final Ability LUCK = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "luck"), "passive luck I", AbilityClass.PASSIVE);
    public static final Ability HEARTY = new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "hearty"), "+ 3 health (Not hearts)", AbilityClass.PASSIVE);

    //And then add them to this list
    public static final List<Ability> ABILITIES = List.of(
            BLOODSCENT,
            AGILE,
            HASTE,
            STALKER,
            RESILIENCE,
            STRENGTH,
            FEATHER_FALL,
            STURDY,
            LUCK,
            HEARTY,
            new Ability(Identifier.fromNamespaceAndPath(MOD_ID, "example"), "This is an example ability!", AbilityClass.PASSIVE)

    );

    public static final AttributeModifier AGILITY_BONUS =
            new AttributeModifier(
                    Identifier.fromNamespaceAndPath(MOD_ID, "agility_bonus"),
                    0.3, //20% increase
                    AttributeModifier.Operation.ADD_MULTIPLIED_BASE
            );

    public static final AttributeModifier AGILITY_FALL_DAMAGE_BONUS =
            new AttributeModifier(
                    Identifier.fromNamespaceAndPath(MOD_ID, "agility_fall_damage_bonus"),
                    2, //+ 2 blocks
                    AttributeModifier.Operation.ADD_VALUE
            );

    public static final AttributeModifier RESILIENCE_ARMOUR_BONUS =
            new AttributeModifier(
                    Identifier.fromNamespaceAndPath(MOD_ID, "resilience_armour"),
                    3,
                    AttributeModifier.Operation.ADD_VALUE
            );

    public static final AttributeModifier RESILIENCE_ARMOUR_TOUGHNESS_BONUS =
            new AttributeModifier(
                    Identifier.fromNamespaceAndPath(MOD_ID, "resilience_armour_toughness"),
                    2,
                    AttributeModifier.Operation.ADD_VALUE
            );

    public static final AttributeModifier STRENGTH_BONUS =
            new AttributeModifier(
                    Identifier.fromNamespaceAndPath(MOD_ID, "strength_bonus"),
                    2,
                    AttributeModifier.Operation.ADD_VALUE
            );

    public static final AttributeModifier STURDY_BONUS =
            new AttributeModifier(
                    Identifier.fromNamespaceAndPath(MOD_ID, "sturdy_bonus"),
                    -0.70,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
            );

    public static final AttributeModifier HEARTY_BONUS =
            new AttributeModifier(
                    Identifier.fromNamespaceAndPath(MOD_ID, "hearty_bonus"),
                    3,
                    AttributeModifier.Operation.ADD_VALUE
            );
}