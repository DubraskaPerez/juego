package Game1.model;

import java.util.List;

public class Level {
    private final List<RepairZone> zones;
    private final int initialBudget;
    private final int initialMaterials;
    private final int initialTime;
    private final int initialReputation;
    private final String name;

    public Level(List<RepairZone> zones, int initialBudget, int initialMaterials, int initialTime, int initialReputation, String name) {
        this.zones = zones;
        this.initialBudget = initialBudget;
        this.initialMaterials = initialMaterials;
        this.initialTime = initialTime;
        this.initialReputation = initialReputation;
        this.name = name;
    }

    public List<RepairZone> getZones() {
        return zones;
    }

    public int getInitialBudget() {
        return initialBudget;
    }

    public int getInitialMaterials() {
        return initialMaterials;
    }

    public int getInitialTime() {
        return initialTime;
    }

    public int getInitialReputation() {
        return initialReputation;
    }

    public String getName() {
        return name;
    }
}
