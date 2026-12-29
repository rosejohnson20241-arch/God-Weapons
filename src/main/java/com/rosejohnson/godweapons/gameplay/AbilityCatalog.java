package com.rosejohnson.godweapons.gameplay;

import java.util.List;

public final class AbilityCatalog {
    public record Ability(String name, String itemId, int index) {}
    public static final List<Ability> ALL = List.of(
        new Ability("Fuga", "fuga_staff", 0),
        new Ability("Inferno Domain", "inferno_domain_staff", 1),
        new Ability("Solar Rupture", "solar_rupture_staff", 2),
        new Ability("Dragon's Wrath", "dragons_wrath_staff", 3),
        new Ability("Blue", "blue_staff", 4),
        new Ability("Red", "red_staff", 5),
        new Ability("Purple", "purple_staff", 6),
        new Ability("Singularity", "singularity_staff", 7),
        new Ability("Atomic", "atomic_staff", 8),
        new Ability("Supernova", "supernova_staff", 9),
        new Ability("Worldbreaker", "worldbreaker_staff", 10),
        new Ability("Void Collapse", "void_collapse_staff", 11),
        new Ability("Ice Domain", "ice_domain_staff", 12),
        new Ability("Absolute Zero", "absolute_zero_staff", 13),
        new Ability("Glacier Prison", "glacier_prison_staff", 14),
        new Ability("Frostfall", "frostfall_staff", 15),
        new Ability("Sword Rain", "sword_rain_staff", 16),
        new Ability("Heaven's Arsenal", "heavens_arsenal_staff", 17),
        new Ability("Blade Storm", "blade_storm_staff", 18),
        new Ability("Divine Execution", "divine_execution_staff", 19)
    );

    private AbilityCatalog() {}

    public static int staffFor(int id) {
        return id >= 0 && id < ALL.size() ? id : -1;
    }

    public static String name(int id) {
        return id >= 0 && id < ALL.size() ? ALL.get(id).name() : "Unknown";
    }

    public static String itemId(int id) {
        return id >= 0 && id < ALL.size() ? ALL.get(id).itemId() : "";
    }

    public static int idForItem(String itemId) {
        for (Ability ability : ALL) {
            if (ability.itemId().equals(itemId)) return ability.index();
        }
        return -1;
    }
}
