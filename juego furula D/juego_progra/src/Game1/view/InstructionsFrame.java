package Game1.view;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;

public class InstructionsFrame extends JFrame {
    private static final Color BACKGROUND = new Color(10, 18, 30);
    private static final Color CARD = new Color(18, 33, 52);
    private static final Color BORDER = new Color(99, 162, 212, 120);

    public InstructionsFrame() {
        setTitle("Instrucciones");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setSize(new Dimension(980, 680));
        setLocationRelativeTo(null);

        JPanel container = new GradientPanel();
        container.setLayout(new BorderLayout(0, 16));
        container.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        setContentPane(container);

        container.add(buildHeader(), BorderLayout.NORTH);
        container.add(buildMainInfo(), BorderLayout.CENTER);
        container.add(buildBottomInfo(), BorderLayout.SOUTH);
        container.add(buildCloseArea(), BorderLayout.EAST);
    }

    private JPanel buildHeader() {
        JPanel header = new RoundedPanel(new Color(12, 25, 42), BORDER);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));

        JLabel title = new JLabel("INSTRUCCIONES DEL JUEGO", SwingConstants.CENTER);
        title.setAlignmentX(0.5f);
        title.setFont(new Font("Arial", Font.BOLD, 34));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Objetivo: reparar zonas antes de perder tiempo o reputacion", SwingConstants.CENTER);
        subtitle.setAlignmentX(0.5f);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitle.setForeground(new Color(220, 232, 245));

        header.add(title);
        header.add(Box.createVerticalStrut(10));
        header.add(subtitle);
        return header;
    }

    private JPanel buildMainInfo() {
        JPanel center = new JPanel(new GridLayout(1, 2, 16, 0));
        center.setOpaque(false);

        center.add(buildSection("CONTROLES", new String[]{
                "Moverse: A / D o flechas izquierda / derecha",
                "Reparar: mantener E sobre una zona danada",
                "Cancelar reparacion: moverte mientras reparas",
                "Reiniciar partida: R al perder o ganar"
        }));

        center.add(buildSection("COMO FUNCIONA", new String[]{
                "Recorre el edificio y ubica zonas danadas.",
                "Sobre una falla, presiona E para iniciar reparacion.",
                "Cada reparacion consume presupuesto y materiales.",
                "Al reparar todo un nivel, avanzas automaticamente."
        }));

        return center;
    }

    private JPanel buildBottomInfo() {
        JPanel bottom = new JPanel(new GridLayout(1, 2, 16, 0));
        bottom.setOpaque(false);

        bottom.add(buildSection("RECURSOS", new String[]{
                "Presupuesto: dinero para reparar zonas.",
                "Materiales: insumos necesarios para arreglos.",
                "Tiempo: baja automaticamente por segundos.",
                "Reputacion: si llega a 0, pierdes."
        }));

        bottom.add(buildSection("VICTORIA Y DERROTA", new String[]{
                "Victoria: reparar todas las zonas de todos los niveles.",
                "Derrota: sin tiempo o con reputacion en 0.",
                "En ambas pantallas finales puedes reiniciar con R.",
                "Moverte durante reparacion cancela el progreso."
        }));

        return bottom;
    }

    private JPanel buildCloseArea() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        footer.setOpaque(false);

        JButton closeButton = new JButton("CERRAR");
        closeButton.setPreferredSize(new Dimension(160, 42));
        closeButton.setFont(new Font("Arial", Font.BOLD, 18));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setBorderPainted(false);
        closeButton.setMargin(new Insets(0, 0, 0, 0));
        closeButton.addActionListener(event -> dispose());
        closeButton.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, javax.swing.JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint paint = new GradientPaint(0, 0, new Color(45, 95, 150), 0, c.getHeight(), new Color(24, 58, 98));
                g2.setPaint(paint);
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 16, 16);
                g2.setColor(new Color(255, 255, 255, 80));
                g2.drawRoundRect(1, 1, c.getWidth() - 3, c.getHeight() - 3, 16, 16);
                g2.dispose();
                super.paint(g, c);
            }
        });

        footer.add(closeButton);
        return footer;
    }

    private JPanel buildSection(String title, String[] lines) {
        RoundedPanel panel = new RoundedPanel(CARD, BORDER);
        panel.setLayout(new BorderLayout(0, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel header = new JLabel(title);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setForeground(new Color(255, 214, 140));

        JPanel list = new JPanel();
        list.setOpaque(false);
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));

        for (String line : lines) {
            JLabel item = new JLabel("* " + line);
            item.setFont(new Font("Arial", Font.PLAIN, 15));
            item.setForeground(Color.WHITE);
            item.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
            list.add(item);
        }

        panel.add(header, BorderLayout.NORTH);
        panel.add(list, BorderLayout.CENTER);
        return panel;
    }

    private static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setPaint(new GradientPaint(0, 0, BACKGROUND, 0, getHeight(), new Color(6, 12, 20)));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    private static class RoundedPanel extends JPanel {
        private final Color background;
        private final Color border;

        private RoundedPanel(Color background, Color border) {
            this.background = background;
            this.border = border;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(background);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
            g2.setColor(border);
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 24, 24);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
