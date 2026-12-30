
package survivors;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.resources.Identifier;

import java.util.Objects;

public class Ability {

    public static final Codec<Ability> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    Identifier.CODEC.fieldOf("name")
                            .forGetter(ability -> ability.name),

                    ComponentSerialization.CODEC.fieldOf("description")
                            .forGetter(ability -> ability.description),

                    AbilityClass.CODEC.fieldOf("ability_class")
                            .forGetter(ability -> ability.abilityClass)
            ).apply(instance, Ability::new));

    public final Identifier name;
    public final Component description;
    public final AbilityClass abilityClass;

    public Ability(Identifier name, Component description, AbilityClass abilityClass) {
        this.name = name;
        this.description = description;
        this.abilityClass = abilityClass;
    }

    public Ability(Identifier name, String description, AbilityClass abilityClass) {
        this(name, Component.literal(description), abilityClass);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Ability other)) return false;

        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    public static boolean equals(Ability ability1, Ability ability2){
        return (ability1.name.toString().equals(ability2.name.toString()));
    }

    public boolean equals(Ability ability){
        return (this.name.toString().equals(ability.name.toString()));
    }
}
