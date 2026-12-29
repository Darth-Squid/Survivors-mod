package survivors;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

public enum AbilityClass implements StringRepresentable {
    OFFENSIVE,
    DEFENSIVE,
    PASSIVE,
    MOVEMENT;

    public static final Codec<AbilityClass> CODEC =
            StringRepresentable.fromEnum(AbilityClass::values);

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public @NonNull String getSerializedName() {
       return this.toString();
    }
}
