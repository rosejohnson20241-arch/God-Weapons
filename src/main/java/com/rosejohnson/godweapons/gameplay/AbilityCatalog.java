package com.rosejohnson.godweapons.gameplay;

import java.util.List;

public final class AbilityCatalog {
    public record Ability(String name, int staff, int index) {}
    public static final List<Ability> ALL = List.of(
        new Ability("Fuga",0,0), new Ability("Inferno Domain",0,1), new Ability("Solar Rupture",0,2), new Ability("Dragon's Wrath",0,3),
        new Ability("Blue",1,4), new Ability("Red",1,5), new Ability("Purple",1,6), new Ability("Singularity",1,7),
        new Ability("Atomic",2,8), new Ability("Supernova",2,9), new Ability("Worldbreaker",2,10), new Ability("Void Collapse",2,11),
        new Ability("Ice Domain",3,12), new Ability("Absolute Zero",3,13), new Ability("Glacier Prison",3,14), new Ability("Frostfall",3,15),
        new Ability("Sword Rain",4,16), new Ability("Heaven's Arsenal",4,17), new Ability("Blade Storm",4,18), new Ability("Divine Execution",4,19)
    );
    private AbilityCatalog() {}
    public static int staffFor(int id) { return id / 4; }
    public static String name(int id) { return id >= 0 && id < ALL.size() ? ALL.get(id).name() : "Unknown"; }
}