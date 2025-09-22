import java.io.*;
import java.util.*;

public class Leaderboard {
    private static final String FILE_NAME = "leaderboard.txt";

    // Save the latest cumulative score for the player
    public static void saveScore(Player player) {
        Map<String, Integer> scores = loadScores();

        // ✅ overwrite with latest cumulative score
        scores.put(player.getName(), player.getScore());

        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            for (Map.Entry<String, Integer> entry : scores.entrySet()) {
                fw.write(entry.getKey() + ":" + entry.getValue() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving leaderboard.");
        }
    }

    public static void showLeaderboard() {
        System.out.println("\n===== 🏆 Leaderboard 🏆 =====");

        Map<String, Integer> scores = loadScores();

        // Sort by score
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(scores.entrySet());
        sorted.sort((a, b) -> b.getValue() - a.getValue());

        if (sorted.isEmpty()) {
            System.out.println("No scores yet!");
        } else {
            for (int i = 0; i < Math.min(5, sorted.size()); i++) {
                System.out.println((i + 1) + ". " + sorted.get(i).getKey() + " - " + sorted.get(i).getValue());
            }
        }

        System.out.println("=============================\n");
    }

    private static Map<String, Integer> loadScores() {
        Map<String, Integer> scores = new HashMap<>();

        try (Scanner scanner = new Scanner(new File(FILE_NAME))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    scores.put(parts[0], Integer.parseInt(parts[1]));
                }
            }
        } catch (FileNotFoundException e) {
            // no file yet
        }
        return scores;
    }
}
