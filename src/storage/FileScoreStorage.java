package storage;

import util.Constants;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileScoreStorage implements HighScoreStorage {
    private final File file;

    public FileScoreStorage() {
        this.file = new File(Constants.HIGH_SCORE_FILE);
    }

    @Override
    public int loadHighScore() {
        if (!file.exists()) {
            return 0;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine();
            if (line != null && !line.trim().isEmpty()) {
                return Integer.parseInt(line.trim());
            }
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
        return 0;
    }

    @Override
    public void saveHighScore(int score) {
        int currentHigh = loadHighScore();
        if (score > currentHigh) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(String.valueOf(score));
            } catch (IOException e) {
                System.err.println("Failed to save high score to file: " + e.getMessage());
            }
        }
    }
}