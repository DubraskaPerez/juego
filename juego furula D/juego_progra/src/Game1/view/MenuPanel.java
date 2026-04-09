package Game1.view;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class MenuPanel extends JPanel {
    private static final int PANEL_WIDTH = 1366;
    private static final int PANEL_HEIGHT = 768;
    private static final String MAP_IMAGE_PATH = "Sprites/Pasillo laboratorios (1).jpg.jpeg";

    private BufferedImage mapImage;

    public MenuPanel(Runnable onStartGame, Runnable onOpenInstructions) {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setLayout(null);
        loadMapImage();

        JPanel leftCard = createCard(20, 20, 500, 728);
        leftCard.setLayout(null);
        add(leftCard);

        JPanel rightCard = createCard(530, 20, 816, 728);
        rightCard.setLayout(null);
        add(rightCard);

        buildLeftContent(leftCard, onStartGame, onOpenInstructions);
        buildRightContent(rightCard);

        addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent event) {
                System.out.println("AA");
                SwingUtilities.invokeLater(() -> requestFocusInWindow());
            }
        });
    }

    private void buildLeftContent(JPanel leftCard, Runnable onStartGame, Runnable onOpenInstructions) {
        JLabel title = new JLabel("RENOVACION", SwingConstants.CENTER);
        title.setBounds(20, 18, 460, 48);
        title.setFont(new Font("Arial", Font.BOLD, 42));
        title.setForeground(Color.WHITE);
        leftCard.add(title);

        JLabel subtitle = new JLabel("EDIFICIO C", SwingConstants.CENTER);
        subtitle.setBounds(20, 58, 460, 30);
        subtitle.setFont(new Font("Arial", Font.BOLD, 24));
        subtitle.setForeground(new Color(255, 214, 140));
        leftCard.add(subtitle);

        leftCard.add(createPrimaryButton("JUGAR", 26, 120, 250, 86, new Color(255, 156, 0), new Color(246, 188, 54), onStartGame));
        leftCard.add(createSecondaryButton("Instrucciones", 26, 220, 250, 70, new Color(46, 91, 134), onOpenInstructions));

        leftCard.add(createIndicator("Presupuesto", "1000", "800", 26, 470, 438, 52, 0.65f, Color.YELLOW));
        leftCard.add(createIndicator("Mejoras", "", "25", 26, 532, 438, 52, 0.24f, new Color(95, 220, 255)));
        leftCard.add(createIndicator("Tiempo", "", "", 26, 594, 438, 52, 0.10f, new Color(120, 205, 255)));
        leftCard.add(createIndicator("Nivel 1", "", "", 26, 656, 438, 52, 0.18f, new Color(120, 205, 255)));
    }

    private void buildRightContent(JPanel rightCard) {
        JLabel mapTitle = new JLabel("MAPA", SwingConstants.CENTER);
        mapTitle.setBounds(245, 12, 180, 32);
        mapTitle.setFont(new Font("Arial", Font.PLAIN, 26));
        mapTitle.setForeground(Color.WHITE);
        rightCard.add(mapTitle);

        JPanel mapViewer = createMapViewer();
        mapViewer.setBounds(22, 48, 772, 430);
        rightCard.add(mapViewer);

        rightCard.add(createEventCard("Listo", "Problemas de electricidad inicial", 22, 520, 360, 78, new Color(255, 193, 69), new Color(255, 120, 0)));
        rightCard.add(createEventCard("Evento", "Problemas de electricidad inicial", 22, 610, 360, 78, new Color(250, 72, 72), new Color(180, 40, 40)));
    }

    private void loadMapImage() {
        try {
            File file = new File(MAP_IMAGE_PATH);
            if (file.exists()) {
                mapImage = ImageIO.read(file);
            }
        } catch (Exception exception) {
            mapImage = null;
        }
    }

    private JPanel createCard(int x, int y, int width, int height) {
        JPanel panel = new RoundedCardPanel(new Color(10, 24, 40, 220), new Color(130, 160, 180, 100));
        panel.setBounds(x, y, width, height);
        panel.setOpaque(false);
        return panel;
    }

    private JButton createPrimaryButton(String text, int x, int y, int width, int height, Color base, Color glow, Runnable action) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics graphics) {
                Graphics2D g2 = (Graphics2D) graphics.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, glow, 0, getHeight(), base));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
                g2.setColor(new Color(255, 255, 255, 90));
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 18, 18);
                g2.dispose();
                super.paintComponent(graphics);
            }
        };
        configureButton(button, x, y, width, height, new Font("Arial", Font.BOLD, 28), action);
        return button;
    }

    private JButton createSecondaryButton(String text, int x, int y, int width, int height, Color base, Runnable action) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics graphics) {
                Graphics2D g2 = (Graphics2D) graphics.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(base);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(new Color(255, 255, 255, 70));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 14, 14);
                g2.dispose();
                super.paintComponent(graphics);
            }
        };
        configureButton(button, x, y, width, height, new Font("Arial", Font.BOLD, 22), action);
        return button;
    }

    private void configureButton(JButton button, int x, int y, int width, int height, Font font, Runnable action) {
        button.setBounds(x, y, width, height);
        button.setFont(font);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setOpaque(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setMargin(new Insets(0, 0, 0, 0));
        if (action != null) {
            button.addActionListener(event -> action.run());
        }
    }

    private JPanel createIndicator(String title, String mainValue, String secondaryValue, int x, int y, int width, int height, float progress, Color barColor) {
        JPanel panel = new JPanel(new BorderLayout(12, 0));
        panel.setBounds(x, y, width, height);
        panel.setOpaque(false);

        JLabel icon = new JLabel("S", SwingConstants.CENTER);
        icon.setPreferredSize(new Dimension(36, 36));
        icon.setFont(new Font("Arial", Font.BOLD, 22));
        icon.setForeground(Color.WHITE);
        icon.setOpaque(true);
        icon.setBackground(new Color(255, 203, 69));
        icon.setBorder(BorderFactory.createLineBorder(new Color(255, 236, 150), 2, true));
        panel.add(icon, BorderLayout.WEST);

        JPanel center = new JPanel(new GridLayout(2, 1));
        center.setOpaque(false);

        JLabel text = new JLabel(title);
        text.setFont(new Font("Arial", Font.BOLD, 18));
        text.setForeground(Color.WHITE);
        center.add(text);

        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(Math.max(0, Math.min(100, Math.round(progress * 100))));
        bar.setStringPainted(false);
        bar.setBorderPainted(false);
        bar.setForeground(barColor);
        bar.setBackground(new Color(15, 31, 49));
        center.add(bar);

        panel.add(center, BorderLayout.CENTER);

        JPanel right = new JPanel();
        right.setOpaque(false);
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));

        if (!mainValue.isEmpty()) {
            JLabel main = new JLabel(mainValue);
            main.setForeground(Color.YELLOW);
            main.setFont(new Font("Arial", Font.BOLD, 26));
            main.setAlignmentX(1.0f);
            right.add(main);
        }
        if (!secondaryValue.isEmpty()) {
            JLabel secondary = new JLabel(secondaryValue);
            secondary.setForeground(Color.WHITE);
            secondary.setFont(new Font("Arial", Font.PLAIN, 16));
            secondary.setAlignmentX(1.0f);
            right.add(secondary);
        }

        panel.add(right, BorderLayout.EAST);
        return panel;
    }

    private JPanel createEventCard(String title, String subtitle, int x, int y, int width, int height, Color base, Color stripe) {
        JPanel container = new RoundedCardPanel(new Color(18, 33, 52, 210), new Color(99, 162, 212, 80));
        container.setLayout(null);
        container.setBounds(x, y, width, height);

        JPanel colorBlock = new JPanel();
        colorBlock.setBackground(base);
        colorBlock.setBounds(10, 11, 54, height - 22);
        colorBlock.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 100), 1, true));
        container.add(colorBlock);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(78, 12, width - 90, 24);
        container.add(titleLabel);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(230, 240, 255));
        subtitleLabel.setBounds(78, 38, width - 90, 22);
        container.add(subtitleLabel);

        JPanel stripeBlock = new JPanel();
        stripeBlock.setBackground(stripe);
        stripeBlock.setBounds(width - 70, 24, 40, 12);
        container.add(stripeBlock);

        return container;
    }

    private JPanel createMapViewer() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                Graphics2D g2 = (Graphics2D) graphics.create();
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

                if (mapImage != null) {
                    int imageWidth = mapImage.getWidth();
                    int imageHeight = mapImage.getHeight();
                    double scale = Math.min((double) getWidth() / imageWidth, (double) getHeight() / imageHeight);
                    int drawWidth = (int) Math.round(imageWidth * scale);
                    int drawHeight = (int) Math.round(imageHeight * scale);
                    int x = (getWidth() - drawWidth) / 2;
                    int y = (getHeight() - drawHeight) / 2;
                    g2.drawImage(mapImage, x, y, drawWidth, drawHeight, null);
                }

                g2.setColor(new Color(255, 255, 255, 170));
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
            }
        };
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g2 = (Graphics2D) graphics.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        g2.setPaint(new GradientPaint(0, 0, new Color(11, 18, 28), 0, getHeight(), new Color(6, 10, 18)));
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.setColor(new Color(32, 53, 79, 160));
        g2.fillRoundRect(14, 14, getWidth() - 28, getHeight() - 28, 34, 34);
        g2.setColor(new Color(90, 130, 170, 120));
        g2.setStroke(new BasicStroke(2f));
        g2.drawRoundRect(14, 14, getWidth() - 28, getHeight() - 28, 34, 34);
        g2.dispose();
    }

    private static class RoundedCardPanel extends JPanel {
        private final Color background;
        private final Color border;

        private RoundedCardPanel(Color background, Color border) {
            this.background = background;
            this.border = border;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(background);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
            g2.setColor(border);
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 24, 24);
            g2.dispose();
            super.paintComponent(graphics);
        }
    }
}
