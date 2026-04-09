package Game1.model;

public class Player {
    private int x;
    private int y;
    private PlayerState state = PlayerState.IDLE;
    private int animationFrame;
    private int animationTick;
    private int celebrationTicks;

    private boolean repairing;
    private RepairZone repairingZone;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public PlayerState getState() {
        return state;
    }

    public int getAnimationFrame() {
        return animationFrame;
    }

    public boolean isRepairing() {
        return repairing;
    }

    public RepairZone getRepairingZone() {
        return repairingZone;
    }

    public void moveLeft() {
        x = Math.max(0, x - GameConfig.PLAYER_SPEED);
        setState(PlayerState.WALKING_LEFT);
    }

    public void moveRight() {
        int maxX = GameConfig.WIDTH - GameConfig.PLAYER_WIDTH;
        x = Math.min(maxX, x + GameConfig.PLAYER_SPEED);
        setState(PlayerState.WALKING_RIGHT);
    }

    public void stayIdle() {
        if (state == PlayerState.WALKING_LEFT || state == PlayerState.WALKING_RIGHT) {
            setState(PlayerState.IDLE);
        }
    }

    public void startRepair(RepairZone zone) {
        repairing = true;
        repairingZone = zone;
        setState(PlayerState.WORKING);
    }

    public void stopRepair() {
        repairing = false;
        repairingZone = null;
        setState(PlayerState.IDLE);
    }

    public void celebrate() {
        repairing = false;
        repairingZone = null;
        celebrationTicks = 0;
        setState(PlayerState.CELEBRATING);
    }

    public void tickCelebration() {
        if (state != PlayerState.CELEBRATING) {
            return;
        }
        celebrationTicks++;
        if (celebrationTicks >= 60) {
            setState(PlayerState.IDLE);
            celebrationTicks = 0;
        }
    }

    public void tickAnimation() {
        animationTick++;
        if (animationTick < 10) {
            return;
        }
        animationTick = 0;
        animationFrame = (animationFrame + 1) % frameCountForState();
    }

    private int frameCountForState() {
        return switch (state) {
            case IDLE -> 2;
            case WALKING_LEFT, WALKING_RIGHT -> 3;
            case WORKING -> 2;
            case CELEBRATING -> 1;
        };
    }

    private void setState(PlayerState newState) {
        if (state == newState) {
            return;
        }
        state = newState;
        animationFrame = 0;
        animationTick = 0;
    }
}
