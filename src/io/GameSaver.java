package io;
import java.io.*;
import java.nio.file.*;
import java.util.List;

public class GameSaver {
    private static final String FILE = "savegame.txt";

    public void saveGame(int pHp, int pMana, int aHp) {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE))) {
            out.println(pHp + "," + pMana + "," + aHp);
        } catch (IOException e) { System.out.println("Save failed."); }
    }

    public int[] loadGame() {
        try {
            List<String> lines = Files.readAllLines(Paths.get(FILE));
            if (!lines.isEmpty()) {
                String[] parts = lines.get(0).split(",");
                return new int[]{Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2])};
            }
        } catch (Exception e) { System.out.println("No save file found."); }
        return null;
    }
}
