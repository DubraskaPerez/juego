package Game1.view;

import Game1.controller.GameController;
import Game1.model.GameConfig;
import Game1.model.GameModel;
import Game1.model.LevelFactory;
import java.awt.Dimension;
import javax.swing.JFrame;

public class GameWindow extends JFrame {
    private final GameController controller;

    public GameWindow() {
        setTitle("Operacion del Edificio C");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        
        GameModel model = new GameModel(LevelFactory.createLevels());
        GamePanel panel = new GamePanel(model);
        panel.setPreferredSize(new Dimension(GameConfig.WIDTH, GameConfig.HEIGHT));
        
        setContentPane(panel);
        pack();
        
        setLocationRelativeTo(null);
        controller = new GameController(model, panel);
    }

    public void startGame() {
        controller.start();
    }
}
