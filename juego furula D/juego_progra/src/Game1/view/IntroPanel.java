package Game1.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.Timer;

public class IntroPanel extends JPanel {
    private static final int PANEL_WIDTH = 1366;
    private static final int PANEL_HEIGHT = 768;
    private static final String IMAGE_PATH = "Sprites/Imagen menu principal.png";
    private static final int BLINK_INTERVAL_MS = 900;

    private BufferedImage backgroundImage;

    public IntroPanel(Runnable onNextPanel) {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setLayout(null);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        loadBackgroundImage();

      
        // JButton titleButton = createArcadeButton("RENOVACION EDIFICIO C", 370, 155, 625, 92, 38);
        JButton titleButton = createArcadeButton("OPERACION", 328, 330, 710, 70, 52);
        JButton subtitleButton = createArcadeButton("EDIFICIO C", 328, 375, 710, 70, 52);
        add(subtitleButton);
        JButton misionButton = createArcadeButton("MISION ESPECIAL", 433, 448, 500, 45, 22);
        misionButton.setVisible(true);
        add(misionButton);
        titleButton.setVisible(true);
        add(titleButton);

        JButton startButton = createArcadeButton("PRESIONA SPACE", 485, 615, 395, 74, 30);
        add(startButton);

        Timer blinkTimer = new Timer(BLINK_INTERVAL_MS, event -> startButton.setVisible(!startButton.isVisible()));
        blinkTimer.start();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent event) {
                if (event.getKeyCode() == KeyEvent.VK_SPACE) {
                    blinkTimer.stop();
                    onNextPanel.run();
                }
            }
        });

        addHierarchyListener(event -> {
            if ((event.getChangeFlags() & java.awt.event.HierarchyEvent.SHOWING_CHANGED) != 0 && isShowing()) {
                requestFocusInWindow();
            }
        });
    }
    // añadi este
private JButton createArcadeButton(String text, int x, int y, int width, int height, int fontSize) {
    JButton button = new JButton(text) {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
            FontMetrics fm = g2.getFontMetrics(getFont());
            int tx = (getWidth() - fm.stringWidth(getText())) / 2;
            int ty = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;

            // sombra negra
            g2.setFont(getFont());
            g2.setColor(Color.BLACK);
            g2.drawString(getText(), tx + 3, ty + 3);

            // texto blanco
            g2.setColor(Color.WHITE);
            g2.drawString(getText(), tx, ty);
            g2.dispose();
        }
    };
    button.setBounds(x, y, width, height);
    button.setEnabled(false);
    button.setFocusable(false);
    button.setFont(new Font(Font.MONOSPACED, Font.BOLD, fontSize));
    button.setForeground(Color.WHITE);
    button.setBackground(new Color(0, 0, 0, 0));
    button.setOpaque(false);
    button.setBorderPainted(false);
    button.setContentAreaFilled(false);
    return button;
}
        // private JButton createArcadeButton(String text, int x, int y, int width, int height, int fontSize) {
        // JButton button = new JButton(text);
        // button.setBounds(x, y, width, height);
        // button.setEnabled(false);
        // button.setFocusable(false);
        // button.setFont(new Font("Arial", Font.BOLD, fontSize));
        // button.setForeground(Color.WHITE);
        // button.setBackground(new Color(24, 36, 60, 220));
        // button.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(255, 208, 106), 3));
        // return button;

    

    private void loadBackgroundImage() {
        try {
            File file = new File(IMAGE_PATH);
            if (file.exists()) {
                backgroundImage = ImageIO.read(file);
            }
        } catch (Exception exception) {
            backgroundImage = null;
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g2 = (Graphics2D) graphics.create();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        if (backgroundImage != null) {
            g2.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
        } else {
            g2.setColor(new Color(8, 14, 26));
            g2.fillRect(0, 0, getWidth(), getHeight());
        }

        g2.setColor(new Color(0, 0, 0, 75));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
    }
}