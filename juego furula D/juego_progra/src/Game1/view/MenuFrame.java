package Game1.view;

import java.awt.CardLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class MenuFrame extends JFrame {
    private static final Dimension MENU_SIZE = new Dimension(1366, 768);
    private static final String INTRO_CARD = "intro";
    private static final String MENU_CARD = "menu";

    private final CardLayout cardLayout;
    private final JPanel rootPanel;
    private final IntroPanel introPanel;

    public MenuFrame() {
        setTitle("Renovacion Edificio C - Menu Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        cardLayout = new CardLayout();
        rootPanel = new JPanel(cardLayout);
        introPanel = new IntroPanel(this::showMainMenu);
        introPanel.setFocusable(true);
        rootPanel.add(introPanel, INTRO_CARD);
        rootPanel.add(new MenuPanel(this::openGame, this::openInstructions), MENU_CARD);
        setContentPane(rootPanel);
        pack();
        setLocationRelativeTo(null);

        cardLayout.show(rootPanel, INTRO_CARD);
        SwingUtilities.invokeLater(() -> introPanel.requestFocusInWindow());
    }

    @Override
    public Dimension getPreferredSize() {
        return MENU_SIZE;
    }

    private void showMainMenu() {
        cardLayout.show(rootPanel, MENU_CARD);
        rootPanel.revalidate();
        rootPanel.repaint();
    }

    private void openGame() {
        GameWindow gameWindow = new GameWindow();
        gameWindow.setVisible(true);
        gameWindow.startGame();
        dispose();
    }

    private void openInstructions() {
        InstructionsFrame instructions = new InstructionsFrame();
        instructions.setVisible(true);
        SwingUtilities.invokeLater(instructions::requestFocusInWindow);
    }
}
