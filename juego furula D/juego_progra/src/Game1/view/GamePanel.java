package Game1.view;

import Game1.controller.InputController;
import Game1.model.GameConfig;
import Game1.model.GameModel;
import Game1.model.Player;
import Game1.model.RepairZone;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;

public class GamePanel extends JPanel {
    private final GameModel model;
    private final SpriteCatalog sprites;
    private final BufferedImage background;

    public GamePanel(GameModel model) {
        this.model = model;
        this.sprites = new SpriteCatalog();
        try{
            background = javax.imageio.ImageIO.read(new java.io.File("Sprites/laboratorio_1.png"));
        } catch (java.io.IOException e) {
            throw new IllegalStateException("no se pudo cargar el fondo", e);
        }
        setFocusable(true);
        setBackground(Color.DARK_GRAY);
    }

    public void attachInput(InputController inputController) {
        for (KeyListener listener : getKeyListeners()) {
            removeKeyListener(listener);
        }
        addKeyListener(inputController);
    }

    public void requestGameFocus() {
        requestFocusInWindow();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g2d = (Graphics2D) graphics;
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        switch (model.getStatus()) {
            case PLAYING -> drawPlaying(g2d);
            case VICTORY -> drawVictory(g2d);
            case DEFEAT -> drawDefeat(g2d);
        }
    }

    private void drawPlaying(Graphics2D g2d) {
        g2d.drawImage(background, 0, 0, getWidth(), getHeight(), null);
        for (RepairZone zone : model.getVisibleZones()) {
            drawZone(g2d, zone);
        }
        drawPlayer(g2d, model.getPlayer());
        drawHud(g2d);
    }

    private void drawPlayer(Graphics2D g2d, Player player) {
        BufferedImage image = switch (player.getState()) {
            case IDLE -> sprites.idle()[player.getAnimationFrame() % sprites.idle().length];
            case WALKING_LEFT -> sprites.walkLeft()[player.getAnimationFrame() % sprites.walkLeft().length];
            case WALKING_RIGHT -> sprites.walkRight()[player.getAnimationFrame() % sprites.walkRight().length];
            case WORKING -> sprites.working()[player.getAnimationFrame() % sprites.working().length];
            case CELEBRATING -> sprites.celebration();
        };

        g2d.drawImage(
                image,
                player.getX(),
                player.getY(),
                GameConfig.PLAYER_WIDTH,
                GameConfig.PLAYER_HEIGHT,
                null
        );
    }

    private void drawZone(Graphics2D g2d, RepairZone zone) {
        boolean unlocked = model.isZoneUnlocked(zone);

        if (zone.isRepaired()) {
            g2d.setColor(new Color(80, 180, 80, 150));
            g2d.fillRect(zone.getX(), zone.getY(), zone.getWidth(), zone.getHeight());
            g2d.setColor(new Color(50, 140, 50));
            g2d.drawRect(zone.getX(), zone.getY(), zone.getWidth(), zone.getHeight());
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 11));
            g2d.drawString("OK", zone.getX() + zone.getWidth() / 2 - 8, zone.getY() + zone.getHeight() / 2 + 4);
            return;
        }

        Color fill = zone.isEmergency() ? new Color(255, 130, 30, 180) : new Color(200, 60, 60, 150);
        Color border = zone.isEmergency() ? new Color(255, 190, 80) : new Color(180, 40, 40);
        g2d.setColor(fill);
        g2d.fillRect(zone.getX(), zone.getY(), zone.getWidth(), zone.getHeight());
        g2d.setColor(border);
        g2d.drawRect(zone.getX(), zone.getY(), zone.getWidth(), zone.getHeight());

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 10));
        String zoneLabel = zone.isEmergency() ? "EMERGENCIA" : zone.getName();
        g2d.drawString(zoneLabel, zone.getX() + 2, zone.getY() - 4);
        g2d.setFont(new Font("Arial", Font.PLAIN, 9));
        g2d.drawString(
                "$" + zone.getBudgetCost() + " M" + zone.getMaterialsCost(),
                zone.getX() + 2,
                zone.getY() - 16
        );

        if (!unlocked) {
            g2d.setColor(new Color(0, 0, 0, 130));
            g2d.fillRect(zone.getX(), zone.getY(), zone.getWidth(), zone.getHeight());
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 11));
            g2d.drawString("BLOQ", zone.getX() + 12, zone.getY() + zone.getHeight() / 2 + 4);
        }

        int progress = zone.getProgressPercent();
        if (progress <= 0) {
            return;
        }

        int barX = zone.getX();
        int barY = zone.getY() + zone.getHeight() + 4;
        int barWidth = zone.getWidth();
        int barHeight = 8;

        g2d.setColor(new Color(60, 60, 60));
        g2d.fillRect(barX, barY, barWidth, barHeight);
        g2d.setColor(new Color(80, 200, 80));
        g2d.fillRect(barX, barY, (barWidth * progress) / 100, barHeight);
        g2d.setColor(Color.WHITE);
        g2d.drawRect(barX, barY, barWidth, barHeight);
    }

    private void drawHud(Graphics2D g2d) {
        int reputation = model.getResources().getReputation();
        int time = model.getResources().getTime();
        int initialTime = Math.max(1, model.getCurrentLevelInitialTime());
        int timePercent = Math.max(0, Math.min(100, (time * 100) / initialTime));

        g2d.setColor(new Color(0, 0, 0, 150));
        g2d.fillRoundRect(8, 88, 220, 110, 10, 10);
        
        g2d.setFont(new Font("Arial", Font.BOLD, 11));
        g2d.setColor(Color.YELLOW);
        g2d.drawString("Presupuesto: $" + model.getResources().getBudget(), 16  , 24);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 10));
        g2d.drawString("Materiales: " + model.getResources().getMaterials(), 16, 40);

        g2d.setColor(Color.WHITE);
        g2d.drawString("Nivel: " + model.getCurrentLevel().getName(), 20, 70);

        g2d.setColor(Color.ORANGE);
        g2d.drawString("Tiempo: " + time + "s", 20, 95);

        int timeBarX = 120;
        int timeBarY = 85;
        int timeBarHeight = 14;
        int timeBarWidth = 170;

        g2d.setColor(new Color(60, 60, 60));
        g2d.fillRect(timeBarX, timeBarY, timeBarWidth, timeBarHeight);

        g2d.setColor(timeColor(timePercent));
        g2d.fillRect(timeBarX, timeBarY, (timeBarWidth * timePercent) / 100, timeBarHeight);
        g2d.setColor(Color.WHITE);
        g2d.drawRect(timeBarX, timeBarY, timeBarWidth, timeBarHeight);

        if (timePercent <= 25) {
            g2d.setColor(new Color(255, 120, 120));
            g2d.drawString("URGENTE", timeBarX + timeBarWidth + 8, timeBarY + 12);
        }

        g2d.setColor(Color.ORANGE);
        g2d.drawString("Reputacion:", 20, 125);

        int barX = 120;
        int barY = 115;
        int barHeight = 12;
        int barWidth = 170;

        g2d.setColor(new Color(60, 60, 60));
        g2d.fillRect(barX, barY, barWidth, barHeight);

        g2d.setColor(reputationColor(reputation));
        g2d.fillRect(barX, barY, (barWidth * reputation) / 100, barHeight);

        g2d.setColor(Color.WHITE);
        g2d.drawRect(barX, barY, barWidth, barHeight);

        g2d.setFont(new Font("Arial", Font.PLAIN, 10));
        g2d.drawString(reputation + "%", barX + barWidth + 5, barY + 10);

        if (model.getEmergencyZone() != null) {
            g2d.setColor(new Color(255, 130, 30));
            g2d.setFont(new Font("Arial", Font.BOLD, 13));
            g2d.drawString("EMERGENCIA: " + model.getEmergencySecondsRemaining() + "s", 20, 150);
        }
    }

    private Color timeColor(int percent) {
        if (percent >= 60) {
            return new Color(70, 190, 90);
        }
        if (percent >= 30) {
            return new Color(240, 190, 60);
        }
        return new Color(220, 70, 70);
    }

    private Color reputationColor(int reputation) {
        if (reputation >= 70) {
            return new Color(80, 200, 80);
        }
        if (reputation >= 40) {
            return new Color(200, 200, 80);
        }
        return new Color(200, 80, 80);
    }

    private void drawVictory(Graphics2D g2d) {
        drawOverlay(g2d, new Color(0, 0, 0, 200));
        drawCentered(g2d, "VICTORIA! Enhorabuena", 48, Font.BOLD, new Color(100, 255, 100), 200);
        drawCentered(g2d, "Recuperaste todas las zonas del edificio", 20, Font.PLAIN, Color.WHITE, 270);

        String stats = "Tiempo restante: " + model.getResources().getTime() + "s | Reputacion: " + model.getResources().getReputation() + "%";
        drawCentered(g2d, stats, 18, Font.BOLD, Color.YELLOW, 320);
        drawCentered(g2d, "Presiona R para jugar nuevamente", 16, Font.PLAIN, Color.LIGHT_GRAY, 400);
    }

    private void drawDefeat(Graphics2D g2d) {
        drawOverlay(g2d, new Color(0, 0, 0, 200));
        drawCentered(g2d, "GAME OVER", 48, Font.BOLD, new Color(255, 100, 100), 200);

        String cause = model.getResources().isTimeOver() ? "Se acabo el tiempo" : "Tu reputacion llego a 0";
        drawCentered(g2d, cause, 20, Font.PLAIN, Color.WHITE, 270);

        long repaired = model.getCurrentLevel().getZones().stream().filter(RepairZone::isRepaired).count();
        String stats = "Zonas reparadas: " + repaired + "/" + model.getCurrentLevel().getZones().size();
        drawCentered(g2d, stats, 18, Font.BOLD, Color.YELLOW, 320);
        drawCentered(g2d, "Presiona R para intentar nuevamente", 16, Font.PLAIN, Color.LIGHT_GRAY, 400);
    }

    private void drawOverlay(Graphics2D g2d, Color color) {
        g2d.setColor(color);
        g2d.fillRect(0, 0, GameConfig.WIDTH, GameConfig.HEIGHT);
    }

    private void drawCentered(Graphics2D g2d, String text, int size, int style, Color color, int y) {
        g2d.setFont(new Font("Arial", style, size));
        g2d.setColor(color);
        FontMetrics metrics = g2d.getFontMetrics();
        int x = (GameConfig.WIDTH - metrics.stringWidth(text)) / 2;
        g2d.drawString(text, x, y);
    }
}
