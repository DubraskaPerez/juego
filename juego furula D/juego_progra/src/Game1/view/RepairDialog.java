package Game1.view;

import Game1.model.QuizQuestion;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

public class RepairDialog extends JDialog {

    private boolean allCorrect = false;
    private int wrongAnswers = 0;

    private final List<QuizQuestion> questions;
    private int currentIndex = 0;
    private final int[] selectedAnswers;

    // UI refs updated per question
    private JLabel questionNumberLabel;
    private JLabel questionTextLabel;
    private OptionButton[] optionButtons;
    private JButton nextButton;

    private static final Color BG_DARK       = new Color(8, 15, 40);
    private static final Color BG_PANEL      = new Color(12, 22, 60);
    private static final Color CYAN_BRIGHT   = new Color(0, 200, 255);
    private static final Color CYAN_DIM      = new Color(0, 100, 160);
    private static final Color OPTION_BG     = new Color(20, 30, 65);
    private static final Color OPTION_SELECT = new Color(0, 160, 220);
    private static final Color TEXT_WHITE    = new Color(230, 240, 255);
    private static final Color TEXT_DIM      = new Color(120, 150, 200);

    public RepairDialog(Frame owner, String zoneName, List<QuizQuestion> questions) {
        super(owner, "Zona: " + zoneName, true);
        this.questions = questions;
        this.selectedAnswers = new int[questions.size()];
        java.util.Arrays.fill(selectedAnswers, -1);

        setUndecorated(true);
        setSize(700, 480);
        setLocationRelativeTo(owner);
        setBackground(new Color(0, 0, 0, 0));

        JPanel root = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_DARK);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
                // outer glow border
                g2.setColor(CYAN_DIM);
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 24, 24);
                g2.setColor(CYAN_BRIGHT);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(3, 3, getWidth()-7, getHeight()-7, 20, 20);
                g2.dispose();
            }
        };
        root.setOpaque(false);
        root.setBorder(new EmptyBorder(24, 32, 24, 32));

        // --- TOP: zone title ---
        JLabel zoneLabel = new JLabel("ZONA: " + zoneName.toUpperCase());
        zoneLabel.setFont(new Font("Arial", Font.BOLD, 12));
        zoneLabel.setForeground(CYAN_BRIGHT);
        zoneLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        root.add(zoneLabel, BorderLayout.NORTH);

        // --- CENTER: question + options ---
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(new EmptyBorder(12, 0, 12, 0));

        // Question number
        questionNumberLabel = new JLabel("1");
        questionNumberLabel.setFont(new Font("Arial", Font.BOLD, 13));
        questionNumberLabel.setForeground(TEXT_WHITE);
        questionNumberLabel.setOpaque(true);
        questionNumberLabel.setBackground(CYAN_BRIGHT);
        questionNumberLabel.setForeground(BG_DARK);
        questionNumberLabel.setHorizontalAlignment(SwingConstants.CENTER);
        questionNumberLabel.setPreferredSize(new Dimension(30, 30));
        questionNumberLabel.setMaximumSize(new Dimension(30, 30));
        questionNumberLabel.setBorder(BorderFactory.createLineBorder(CYAN_BRIGHT, 2));

        // Question panel (neon bordered box)
        JPanel questionBox = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_PANEL);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(CYAN_DIM);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 20, 20);
                // decorative lines
                g2.setColor(CYAN_BRIGHT);
                g2.setStroke(new BasicStroke(2f));
                g2.drawLine(40, getHeight()-2, getWidth()/2, getHeight()-2);
                g2.dispose();
            }
        };
        questionBox.setOpaque(false);
        questionBox.setBorder(new EmptyBorder(18, 24, 18, 24));
        questionBox.setMaximumSize(new Dimension(700, 120));

        questionTextLabel = new JLabel("<html><div style='text-align:center'>Pregunta</div></html>");
        questionTextLabel.setFont(new Font("Arial", Font.BOLD, 17));
        questionTextLabel.setForeground(TEXT_WHITE);
        questionTextLabel.setHorizontalAlignment(SwingConstants.CENTER);
        questionBox.add(questionTextLabel, BorderLayout.CENTER);

        center.add(questionBox);
        center.add(Box.createVerticalStrut(20));

        // Options grid: 2x2
        JPanel optionsPanel = new JPanel(new GridLayout(2, 2, 14, 14));
        optionsPanel.setOpaque(false);
        optionsPanel.setMaximumSize(new Dimension(700, 160));

        String[] letters = {"A", "B", "C", "D"};
        optionButtons = new OptionButton[4];
        for (int j = 0; j < 4; j++) {
            final int idx = j;
            optionButtons[j] = new OptionButton(letters[j], "");
            optionButtons[j].addActionListener(e -> selectOption(idx));
        }
        for (OptionButton ob : optionButtons) optionsPanel.add(ob);

        center.add(optionsPanel);
        root.add(center, BorderLayout.CENTER);

        // --- BOTTOM: progress dots + next button ---
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);

        JPanel dots = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        dots.setOpaque(false);
        // dots are painted dynamically; we'll update via repaint
        // Use labels as dot indicators
        JPanel dotRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int total = questions.size();
                int dotSize = 10;
                int totalW = total * dotSize + (total - 1) * 8;
                int startX = (getWidth() - totalW) / 2;
                int y = getHeight() / 2 - dotSize / 2;
                for (int d = 0; d < total; d++) {
                    if (d == currentIndex) g2.setColor(CYAN_BRIGHT);
                    else if (selectedAnswers[d] >= 0) g2.setColor(CYAN_DIM);
                    else g2.setColor(new Color(40, 60, 100));
                    g2.fillOval(startX + d * (dotSize + 8), y, dotSize, dotSize);
                }
                g2.dispose();
            }
        };
        dotRow.setOpaque(false);
        dotRow.setPreferredSize(new Dimension(200, 20));

        nextButton = new JButton("Siguiente  >");
        nextButton.setFont(new Font("Arial", Font.BOLD, 13));
        nextButton.setForeground(BG_DARK);
        nextButton.setBackground(CYAN_BRIGHT);
        nextButton.setFocusPainted(false);
        nextButton.setBorderPainted(false);
        nextButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        nextButton.setPreferredSize(new Dimension(160, 38));
        nextButton.addActionListener(e -> onNext(dotRow));

        bottom.add(dotRow, BorderLayout.CENTER);
        bottom.add(nextButton, BorderLayout.EAST);
        root.add(bottom, BorderLayout.SOUTH);

        setContentPane(root);

        // Allow dragging the undecorated dialog
        Point[] dragOrigin = {null};
        root.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) { dragOrigin[0] = e.getPoint(); }
        });
        root.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                if (dragOrigin[0] == null) return;
                Point loc = getLocation();
                setLocation(loc.x + e.getX() - dragOrigin[0].x,
                            loc.y + e.getY() - dragOrigin[0].y);
            }
        });

        loadQuestion();
    }

    private void loadQuestion() {
        QuizQuestion q = questions.get(currentIndex);
        questionNumberLabel.setText(String.valueOf(currentIndex + 1));
        questionTextLabel.setText("<html><div style='text-align:center;width:580px'>" + q.getQuestion() + "</div></html>");

        List<String> opts = q.getOptions();
        for (int j = 0; j < optionButtons.length; j++) {
            String text = j < opts.size() ? opts.get(j) : "";
            optionButtons[j].setText(text);
            optionButtons[j].setSelected(selectedAnswers[currentIndex] == j);
        }

        boolean isLast = currentIndex == questions.size() - 1;
        nextButton.setText(isLast ? "Confirmar" : "Siguiente  >");
    }

    private void selectOption(int idx) {
        selectedAnswers[currentIndex] = idx;
        for (int j = 0; j < optionButtons.length; j++) {
            optionButtons[j].setSelected(j == idx);
        }
    }

    private void onNext(JPanel dotRow) {
        if (selectedAnswers[currentIndex] < 0) {
            JOptionPane.showMessageDialog(this,
                "Selecciona una respuesta antes de continuar.",
                "Sin respuesta", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (currentIndex < questions.size() - 1) {
            currentIndex++;
            loadQuestion();
            dotRow.repaint();
        } else {
            // Evaluate all
            int errors = 0;
            for (int i = 0; i < questions.size(); i++) {
                if (!questions.get(i).isCorrect(selectedAnswers[i])) errors++;
            }
            wrongAnswers = errors;
            allCorrect = (errors == 0);

            if (!allCorrect) {
                String msg = "Tienes " + errors + " respuesta(s) incorrecta(s).\nPerderas recursos. Puedes volver a intentarlo.";
                JOptionPane.showMessageDialog(this, msg, "Respuestas incorrectas", JOptionPane.ERROR_MESSAGE);
            }
            dispose();
        }
    }

    public boolean isAllCorrect() { return allCorrect; }
    public int getWrongAnswers()   { return wrongAnswers; }

    // ---- Custom rounded option button ----
    static class OptionButton extends JPanel {
        private boolean selected = false;
        private String letter;
        private String text;
        private final List<MouseListener> clickListeners = new java.util.ArrayList<>();

        OptionButton(String letter, String text) {
            this.letter = letter;
            this.text   = text;
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(300, 56));
            addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    for (MouseListener ml : clickListeners) ml.mouseClicked(e);
                }
            });
        }

        public void setText(String t)         { this.text = t; repaint(); }
        public void setSelected(boolean s)    { this.selected = s; repaint(); }

        public void addActionListener(java.awt.event.ActionListener al) {
            addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    al.actionPerformed(new java.awt.event.ActionEvent(OptionButton.this, 0, ""));
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color bgColor  = selected ? OPTION_SELECT : OPTION_BG;
            Color rimColor = selected ? CYAN_BRIGHT   : CYAN_DIM;

            // shadow
            g2.setColor(new Color(0, 0, 0, 80));
            g2.fillRoundRect(3, 4, getWidth()-4, getHeight()-4, 30, 30);

            // background
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth()-2, getHeight()-2, 30, 30);

            // border
            g2.setColor(rimColor);
            g2.setStroke(selected ? new BasicStroke(2.5f) : new BasicStroke(1.2f));
            g2.drawRoundRect(1, 1, getWidth()-4, getHeight()-4, 30, 30);

            // letter circle
            int circleSize = 32;
            int cx = 14;
            int cy = (getHeight() - circleSize) / 2;
            g2.setColor(selected ? CYAN_BRIGHT : new Color(30, 50, 100));
            g2.fillOval(cx, cy, circleSize, circleSize);
            g2.setColor(selected ? BG_DARK : CYAN_BRIGHT);
            g2.setFont(new Font("Arial", Font.BOLD, 14));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(letter, cx + (circleSize - fm.stringWidth(letter)) / 2,
                          cy + (circleSize + fm.getAscent() - fm.getDescent()) / 2);

            // option text
            g2.setColor(TEXT_WHITE);
            g2.setFont(new Font("Arial", Font.PLAIN, 13));
            fm = g2.getFontMetrics();
            int textX = cx + circleSize + 12;
            int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
            // clip text if too long
            String display = text;
            while (display.length() > 0 && fm.stringWidth(display) > getWidth() - textX - 10) {
                display = display.substring(0, display.length() - 1);
            }
            if (!display.equals(text)) display = display.substring(0, display.length()-1) + "...";
            g2.drawString(display, textX, textY);

            g2.dispose();
        }
    }
}