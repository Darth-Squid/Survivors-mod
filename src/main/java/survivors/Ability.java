package survivors;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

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

    public Ability(Identifier name, Component description, AbilityClass abilityClass){
        this.name = name;
        this.description = description;
        this.abilityClass = abilityClass;
    }

    public Ability(Identifier name, String description, AbilityClass abilityClass){
        this.name = name;
        this.description = Component.literal(description);
        this.abilityClass = abilityClass;
    }
}
