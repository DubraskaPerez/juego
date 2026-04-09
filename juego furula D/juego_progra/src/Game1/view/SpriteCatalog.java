package Game1.view;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class SpriteCatalog {
    private static final String ROOT = "Sprites";

    private final BufferedImage[] idle;
    private final BufferedImage[] walkLeft;
    private final BufferedImage[] walkRight;
    private final BufferedImage[] working;
    private final BufferedImage celebration;

    public SpriteCatalog() {
        try {
            idle = new BufferedImage[]{
                    load("Personaje_3.png"),
                    load("Personaje_4.png")
            };
            walkLeft = new BufferedImage[]{
                    load("Personaje_9.png"),
                    load("Personaje_10.png"),
                    load("Personaje_1.png")
            };
            walkRight = new BufferedImage[]{
                    load("Personaje_11.png"),
                    load("Personaje_12.png"),
                    load("Personaje_7.png")
            };
            working = new BufferedImage[]{
                    load("Personaje_2.png"),
                    load("Personaje_8.png")
            };
            celebration = load("Personaje_6.png");
        } catch (IOException exception) {
            throw new IllegalStateException("No se pudieron cargar los sprites", exception);
        }
    }

    public BufferedImage[] idle() {
        return idle;
    }

    public BufferedImage[] walkLeft() {
        return walkLeft;
    }

    public BufferedImage[] walkRight() {
        return walkRight;
    }

    public BufferedImage[] working() {
        return working;
    }

    public BufferedImage celebration() {
        return celebration;
    }

    private BufferedImage load(String name) throws IOException {
        File file = new File(ROOT, name);
        if(!file.exists()) {
            throw new IOException("No existe: " + file.getAbsolutePath());
        }
  
        return ImageIO.read(file);
    }
}
