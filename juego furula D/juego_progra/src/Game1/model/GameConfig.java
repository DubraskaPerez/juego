package Game1.model;

public final class GameConfig {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;
    public static final int FPS = 60;

    public static final int PLAYER_WIDTH = 60;
    public static final int PLAYER_HEIGHT = 150;
    public static final int PLAYER_SPEED = 3;

    public static final int REPAIR_TICKS = 180;
    public static final int REPUTATION_LOSS_INTERVAL_TICKS = FPS * 5;

    public static final int EMERGENCY_MIN_COOLDOWN_TICKS = FPS * 12;
    public static final int EMERGENCY_MAX_COOLDOWN_TICKS = FPS * 20;
    public static final int EMERGENCY_DURATION_TICKS = FPS * 10;
    public static final int EMERGENCY_TIMEOUT_PENALTY = 8;
    public static final int EMERGENCY_ACTIVE_PENALTY_INTERVAL = FPS;

    private GameConfig() {
    }
}
