package Game1.model;

public class Resources {
    private int budget;
    private int materials;
    private int time;
    private int reputation;

    public Resources(int budget, int materials, int time, int reputation) {
        this.budget = budget;
        this.materials = materials;
        this.time = time;
        this.reputation = reputation;
    }

    public int getBudget() {
        return budget;
    }

    public int getMaterials() {
        return materials;
    }

    public int getTime() {
        return time;
    }

    public int getReputation() {
        return reputation;
    }

    public void reduceTime() {
        if (time > 0) {
            time--;
        }
    }

    public boolean hasEnough(int budgetCost, int materialCost) {
        return budget >= budgetCost && materials >= materialCost;
    }

    public boolean consumeForRepair(int budgetCost, int materialCost) {
        if (!hasEnough(budgetCost, materialCost)) {
            return false;
        }
        budget -= budgetCost;
        materials -= materialCost;
        return true;
    }

    public void gainReputation(int amount) {
        reputation = Math.min(100, reputation + amount);
    }

    public void loseReputation(int amount) {
        reputation = Math.max(0, reputation - amount);
    }

    public boolean isTimeOver() {
        return time <= 0;
    }
    public void consumePenalty(int budgetLoss, int materialsLoss) {
        budget    = Math.max(0, budget    - budgetLoss);
        materials = Math.max(0, materials - materialsLoss);
    }

}
