package Game1.controller;

import Game1.model.GameConfig;
import Game1.model.GameModel;
import Game1.model.GameStatus;
import Game1.model.Player;
import Game1.model.PlayerState;
import Game1.model.QuizB;
import Game1.model.QuizQuestion;
import Game1.model.RepairZone;
import Game1.model.Resources;
import Game1.view.GamePanel;
import Game1.view.RepairDialog;
import java.awt.Frame;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.SwingUtilities;

public class GameController implements Runnable {
    private static final long FRAME_NS = 1_000_000_000L / GameConfig.FPS;

    private static final int WRONG_BUDGET_PENALTY   = 30;
    private static final int WRONG_MATERIAL_PENALTY = 5;

    private final GameModel model;
    private final GamePanel view;
    private final InputController input;

    private Thread gameThread;
    private boolean running;

    public GameController(GameModel model, GamePanel view) {
        this.model = model;
        this.view = view;
        this.input = new InputController();
    }

    public void start() {
        if (running) {
            return;
        }
        view.attachInput(input);
        view.requestGameFocus();

        running = true;
        gameThread = new Thread(this, "game-loop");
        gameThread.start();
    }

    @Override
    public void run() {
        while (running) {
            long frameStart = System.nanoTime();

            update();
            view.repaint();

            sleepRemainingTime(frameStart);
        }
    }

    private void update() {
        if (model.getStatus() != GameStatus.PLAYING) {
            if (input.consumePress(KeyEvent.VK_R)) {
                model.restart();
            }
            return;
        }

        Player player = model.getPlayer();

        if (player.isRepairing()) {
            processRepairTick(player);
        } else {
            processMovement(player);
            processRepairStart(player);
            player.tickCelebration();
        }

        player.tickAnimation();
        model.tickTimeAndReputation();
        model.tickEmergencyEvent();

        if (model.areAllZonesRepaired()) {
            model.loadNextLevelOrWin();
            return;
        }

        if (model.shouldFail()) {
            model.fail();
        }
    }

    private void processRepairTick(Player player) {
        RepairZone zone = player.getRepairingZone();
        if (zone == null) {
            player.stopRepair();
            return;
        }

        if (isMoving()) {
            zone.resetRepairProgress();
            player.stopRepair();
            return;
        }

        boolean completed = zone.advanceRepair();
        if (!completed) {
            return;
        }

        model.getResources().gainReputation(10);
        model.resolveEmergencyIfNeeded(zone);
        player.celebrate();
    }

    private void processMovement(Player player) {
        boolean movingLeft = input.isDown(KeyEvent.VK_LEFT) || input.isDown(KeyEvent.VK_A);
        boolean movingRight = input.isDown(KeyEvent.VK_RIGHT) || input.isDown(KeyEvent.VK_D);

        if (movingLeft) {
            player.moveLeft();
        }
        if (movingRight) {
            player.moveRight();
        }
        if (!movingLeft && !movingRight && player.getState() != PlayerState.CELEBRATING) {
            player.stayIdle();
        }
    }
private void processRepairStart(Player player) {
    if (!input.consumePress(KeyEvent.VK_E)) return;

    List<RepairZone> zones = model.getVisibleZones();
    Resources res = model.getResources();

    for (RepairZone zone : zones) {
        boolean touching = zone.overlaps(player.getX(), player.getY(),
                                         GameConfig.PLAYER_WIDTH, GameConfig.PLAYER_HEIGHT);
        if (!touching || zone.isRepaired() || !model.isZoneUnlocked(zone)) continue;

        final boolean[] passed = {false};
        final int[]     wrong  = {0};
        try {
            SwingUtilities.invokeAndWait(() -> {
                Frame owner = (Frame) SwingUtilities.getWindowAncestor(view);
                List<QuizQuestion> questions = QuizB.getQuestionsForZone(zone.getName());
                RepairDialog dlg = new RepairDialog(owner, zone.getName(), questions);
                dlg.setVisible(true);
                passed[0] = dlg.isAllCorrect();
                wrong[0]  = dlg.getWrongAnswers();
            });
        } catch (Exception ex) {
            Thread.currentThread().interrupt();
            return;
        }

        if (passed[0]) {
            if (!res.consumeForRepair(zone.getBudgetCost(), zone.getMaterialsCost())) return;
            zone.resetRepairProgress();
            player.startRepair(zone);
        } else {
            res.consumePenalty(wrong[0] * WRONG_BUDGET_PENALTY, wrong[0] * WRONG_MATERIAL_PENALTY);
        }
        return;
    }
    // private void processRepairStart(Player player) {
    //     if (!input.consumePress(KeyEvent.VK_E)) {
    //         return;
    //     }

    //     List<RepairZone> zones = model.getVisibleZones();
    //     Resources resources = model.getResources();

    //     for (RepairZone zone : zones) {
    //         boolean touchingZone = zone.overlaps(
    //                 player.getX(),
    //                 player.getY(),
    //                 GameConfig.PLAYER_WIDTH,
    //                 GameConfig.PLAYER_HEIGHT
    //         );

    //         if (!touchingZone || zone.isRepaired() || !model.isZoneUnlocked(zone)) {
    //             continue;
    //         }

    //         if (!resources.consumeForRepair(zone.getBudgetCost(), zone.getMaterialsCost())) {
    //             return;
    //         }

    //         zone.resetRepairProgress();
    //         player.startRepair(zone);
    //         return;
    //     }
    }

    private boolean isMoving() {
        return input.isDown(KeyEvent.VK_LEFT)
                || input.isDown(KeyEvent.VK_A)
                || input.isDown(KeyEvent.VK_RIGHT)
                || input.isDown(KeyEvent.VK_D);
    }

    private void sleepRemainingTime(long frameStart) {
        long used = System.nanoTime() - frameStart;
        long remaining = FRAME_NS - used;

        if (remaining <= 0) {
            return;
        }

        try {
            Thread.sleep(remaining / 1_000_000L);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            running = false;
        }
    }
}
