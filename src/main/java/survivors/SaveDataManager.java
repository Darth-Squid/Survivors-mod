package survivors;

import com.mojang.serialization.Codec;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class SaveDataManager extends SavedData {

    private Map<UUID, List<Ability>> ability_data = new HashMap<>();

    private static final Codec<UUID> UUID_CODEC = Codec.STRING.xmap(
            UUID::fromString,
            UUID::toString
    );

    private static final Codec<Map<UUID, List<Ability>>> ABILITY_MAP_CODEC =
            Codec.unboundedMap(
                    UUID_CODEC,
                    Ability.CODEC.listOf()
            );

    private static final Codec<SaveDataManager> CODEC =
            ABILITY_MAP_CODEC.xmap(
                    SaveDataManager::new,
                    manager -> manager.ability_data
            );

    private static final SavedDataType<SaveDataManager> TYPE =
            new SavedDataType<>(
                    Survivors.id("world_data"),
                    SaveDataManager::new,
                    CODEC,
                    null
            );

    public SaveDataManager() {}

    public SaveDataManager(Map<UUID, List<Ability>> data) {
        this.ability_data = new HashMap<>(data);
    }

    public Map<UUID, List<Ability>> getAbilityData() {
        return ability_data;
    }

    public List<Ability> getAbilities(UUID player) {
        return ability_data.getOrDefault(player, List.of());
    }

    public void setAbilities(UUID player, List<Ability> abilities) {
        ability_data.put(player, List.copyOf(abilities));
        setDirty();
    }

    public void addAbility(UUID player, Ability ability) {
        List<Ability> abilities = new java.util.ArrayList<>(
                getAbilities(player)
        );

        abilities.add(ability);
        setAbilities(player, abilities);
    }

    public static SaveDataManager get(MinecraftServer server) {
        return server.getDataStorage().computeIfAbsent(TYPE);
    }
}