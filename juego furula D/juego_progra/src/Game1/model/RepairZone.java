package Game1.model;

import java.util.List;

public class RepairZone {
    private final String name;
    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final int materialsCost;
    private final int budgetCost;
    private final List<String> requiredZoneNames;
    private final boolean emergency;

    private boolean repaired;
    private int repairTicks;

    public RepairZone(String name, int x, int y, int width, int height, int materialsCost, int budgetCost) {
        this(name, x, y, width, height, materialsCost, budgetCost, List.of(), false);
    }

    public RepairZone(String name, int x, int y, int width, int height, int materialsCost, int budgetCost, List<String> requiredZoneNames) {
        this(name, x, y, width, height, materialsCost, budgetCost, requiredZoneNames, false);
    }

    private RepairZone(String name, int x, int y, int width, int height, int materialsCost, int budgetCost, List<String> requiredZoneNames, boolean emergency) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.materialsCost = materialsCost;
        this.budgetCost = budgetCost;
        this.requiredZoneNames = List.copyOf(requiredZoneNames);
        this.emergency = emergency;
    }

    public static RepairZone emergency(String name, int x, int y, int width, int height, int materialsCost, int budgetCost) {
        return new RepairZone(name, x, y, width, height, materialsCost, budgetCost, List.of(), true);
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getMaterialsCost() {
        return materialsCost;
    }

    public int getBudgetCost() {
        return budgetCost;
    }

    public boolean isRepaired() {
        return repaired;
    }

    public List<String> getRequiredZoneNames() {
        return requiredZoneNames;
    }

    public boolean isEmergency() {
        return emergency;
    }

    public int getProgressPercent() {
        return Math.min(100, (repairTicks * 100) / GameConfig.REPAIR_TICKS);
    }

    public boolean overlaps(int px, int py, int pWidth, int pHeight) {
        return px + pWidth > x && px < x + width && py + pHeight > y && py < y + height;
    }

    public void resetRepairProgress() {
        repairTicks = 0;
    }

    public boolean advanceRepair() {
        if (repaired) {
            return false;
        }
        repairTicks++;
        if (repairTicks >= GameConfig.REPAIR_TICKS) {
            repaired = true;
            repairTicks = GameConfig.REPAIR_TICKS;
            return true;
        }
        return false;
    }
}
