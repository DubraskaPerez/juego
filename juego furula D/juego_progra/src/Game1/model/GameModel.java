package Game1.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class GameModel {
    private final List<Level> levels;
    private final Random random = new Random();

    private int levelIndex;
    private Resources resources;
    private Player player;
    private GameStatus status;

    private RepairZone emergencyZone;
    private int emergencyTicksRemaining;
    private int emergencyCooldownTicks;
    private int emergencyPenaltyTickCounter;

    private int secondsTickCounter;
    private int reputationTickCounter;

    public GameModel(List<Level> levels) {
        this.levels = levels;
        restart();
    }

    public void restart() {
        status = GameStatus.PLAYING;
        loadLevel(0);
    }

    public void loadNextLevelOrWin() {
        if (levelIndex < levels.size() - 1) {
            loadLevel(levelIndex + 1);
            return;
        }
        status = GameStatus.VICTORY;
    }

    public void fail() {
        status = GameStatus.DEFEAT;
    }

    public void tickTimeAndReputation() {
        secondsTickCounter++;
        reputationTickCounter++;

        if (secondsTickCounter >= GameConfig.FPS) {
            secondsTickCounter = 0;
            resources.reduceTime();
        }

        if (reputationTickCounter >= GameConfig.REPUTATION_LOSS_INTERVAL_TICKS) {
            reputationTickCounter = 0;
            resources.loseReputation(1);
        }
    }

    public void tickEmergencyEvent() {
        if (status != GameStatus.PLAYING) {
            return;
        }

        if (emergencyZone == null) {
            emergencyCooldownTicks--;
            if (emergencyCooldownTicks <= 0) {
                spawnEmergencyZone();
            }
            return;
        }

        emergencyTicksRemaining--;
        emergencyPenaltyTickCounter++;

        if (emergencyPenaltyTickCounter >= GameConfig.EMERGENCY_ACTIVE_PENALTY_INTERVAL) {
            emergencyPenaltyTickCounter = 0;
            resources.loseReputation(1);
        }

        if (emergencyTicksRemaining > 0) {
            return;
        }

        resources.loseReputation(GameConfig.EMERGENCY_TIMEOUT_PENALTY);
        clearEmergencyZone();
        resetEmergencyCooldown();
    }

    public boolean shouldFail() {
        return resources.getReputation() <= 0 || resources.isTimeOver();
    }

    public boolean areAllZonesRepaired() {
        return getCurrentLevel().getZones().stream().allMatch(RepairZone::isRepaired);
    }

    public Level getCurrentLevel() {
        return levels.get(levelIndex);
    }

    public List<RepairZone> getVisibleZones() {
        List<RepairZone> zones = new ArrayList<>(getCurrentLevel().getZones());
        if (emergencyZone != null) {
            zones.add(emergencyZone);
        }
        return zones;
    }

    public boolean isZoneUnlocked(RepairZone zone) {
        if (zone.isEmergency() || zone.getRequiredZoneNames().isEmpty()) {
            return true;
        }
        Set<String> repaired = repairedZoneNames();
        return zone.getRequiredZoneNames().stream().allMatch(repaired::contains);
    }

    public int getCurrentLevelInitialTime() {
        return getCurrentLevel().getInitialTime();
    }

    public RepairZone getEmergencyZone() {
        return emergencyZone;
    }

    public int getEmergencySecondsRemaining() {
        return emergencyZone == null ? 0 : Math.max(0, emergencyTicksRemaining / GameConfig.FPS);
    }

    public void resolveEmergencyIfNeeded(RepairZone zone) {
        if (zone == null || zone != emergencyZone || !zone.isRepaired()) {
            return;
        }
        clearEmergencyZone();
        resetEmergencyCooldown();
    }

    public List<Level> getLevels() {
        return levels;
    }

    public int getLevelIndex() {
        return levelIndex;
    }

    public Resources getResources() {
        return resources;
    }

    public Player getPlayer() {
        return player;
    }

    public GameStatus getStatus() {
        return status;
    }

    private void loadLevel(int nextLevelIndex) {
        levelIndex = nextLevelIndex;
        Level level = levels.get(levelIndex);

        resources = new Resources(
                level.getInitialBudget(),
                level.getInitialMaterials(),
                level.getInitialTime(),
                level.getInitialReputation()
        );

        int x = GameConfig.WIDTH / 2 - GameConfig.PLAYER_WIDTH / 2;
        int y = GameConfig.HEIGHT - GameConfig.PLAYER_HEIGHT - 50;
        player = new Player(x, y);

        secondsTickCounter = 0;
        reputationTickCounter = 0;
        clearEmergencyZone();
        resetEmergencyCooldown();
    }

    private void spawnEmergencyZone() {
        int zoneWidth = 70;
        int zoneHeight = 70;
        int x = 80 + random.nextInt(Math.max(1, GameConfig.WIDTH - zoneWidth - 160));
        int y = 120 + random.nextInt(Math.max(1, GameConfig.HEIGHT - zoneHeight - 220));

        emergencyZone = RepairZone.emergency("Emergencia", x, y, zoneWidth, zoneHeight, 90, 12);
        emergencyTicksRemaining = GameConfig.EMERGENCY_DURATION_TICKS;
        emergencyPenaltyTickCounter = 0;
    }

    private void clearEmergencyZone() {
        emergencyZone = null;
        emergencyTicksRemaining = 0;
        emergencyPenaltyTickCounter = 0;
    }

    private void resetEmergencyCooldown() {
        int range = GameConfig.EMERGENCY_MAX_COOLDOWN_TICKS - GameConfig.EMERGENCY_MIN_COOLDOWN_TICKS + 1;
        emergencyCooldownTicks = GameConfig.EMERGENCY_MIN_COOLDOWN_TICKS + random.nextInt(range);
    }

    private Set<String> repairedZoneNames() {
        Set<String> names = new HashSet<>();
        for (RepairZone zone : getCurrentLevel().getZones()) {
            if (zone.isRepaired()) {
                names.add(zone.getName());
            }
        }
        return names;
    }
}
