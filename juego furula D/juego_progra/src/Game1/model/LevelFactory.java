package Game1.model;

import java.util.List;

public final class LevelFactory {
    private LevelFactory() {
    }

    public static List<Level> createLevels() {
        Level level1 = new Level(
                List.of(
                        new RepairZone("Electrico", 100, 400, 70, 70, 100, 10),
                        new RepairZone("Seguridad", 350, 350, 70, 70, 150, 15, List.of("Electrico"))
                ),
                1000, 50, 300, 50, "Planta Baja"
        );

        Level level2 = new Level(
                List.of(
                        new RepairZone("Electrico", 100, 400, 70, 70, 120, 15),
                        new RepairZone("Laboratorio", 350, 350, 70, 70, 200, 20, List.of("Electrico")),
                        new RepairZone("Aulas", 600, 400, 70, 70, 180, 18, List.of("Electrico", "Laboratorio"))
                ),
                800, 40, 250, 40, "Primer Piso"
        );

        Level level3 = new Level(
                List.of(
                        new RepairZone("Electrico", 100, 400, 70, 70, 150, 20),
                        new RepairZone("Seguridad", 350, 350, 70, 70, 200, 25, List.of("Electrico")),
                        new RepairZone("Laboratorio", 600, 400, 70, 70, 250, 30, List.of("Electrico")),
                        new RepairZone("Techo", 200, 200, 70, 70, 300, 35, List.of("Seguridad", "Laboratorio"))
                ),
                600, 30, 200, 30, "Segundo Piso"
        );

        return List.of(level1, level2, level3);
    }
}
