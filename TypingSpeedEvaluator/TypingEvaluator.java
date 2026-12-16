import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class TypingEvaluator {
    private static final String FILE_NAME = "typing_history.csv";

    private final Map<String, List<String>> passages = new HashMap<>();
    private final List<TypingResult> history = new ArrayList<>();
    private final Random random = new Random();

    public TypingEvaluator() {
        loadPassages();
        loadHistory();
    }

    private void loadPassages() {
        passages.put("EASY", List.of(
                "The quick brown fox jumps over the lazy dog near the quiet river.",
                "Practice every day to build steady speed and clean typing accuracy.",
                "Simple programs grow into reliable software when each class has one job."
        ));

        passages.put("MEDIUM", List.of(
                "Encapsulation hides internal object state and exposes controlled methods for safe updates.",
                "Relational databases use primary keys, foreign keys, and indexes to keep queries fast and accurate.",
                "Writing clear variable names saves more debugging time than adding long comments after the fact."
        ));

        passages.put("HARD", List.of(
                "Map<String, Integer> counts = new HashMap<>(); // O(1) average lookup & insertion!",
                "SELECT d.name, COUNT(e.id) FROM dept d JOIN emp e ON d.id = e.dept_id GROUP BY d.name;",
                "try (BufferedReader br = new BufferedReader(new FileReader(\"data.csv\"))) { br.readLine(); }"
        ));
    }

    public String getRandomPassage(String difficulty) {
        List<String> list = passages.getOrDefault(difficulty.toUpperCase(), passages.get("EASY"));
        return list.get(random.nextInt(list.size()));
    }

    public TypingResult evaluate(String target, String typed, long elapsedNanos, String difficulty) {
        double elapsedSeconds = Math.max(elapsedNanos / 1_000_000_000.0, 0.1);
        double minutes = elapsedSeconds / 60.0;

        int minLen = Math.min(target.length(), typed.length());
        int maxLen = Math.max(target.length(), typed.length());

        int correctChars = 0;
        int errors = Math.abs(target.length() - typed.length());

        for (int i = 0; i < minLen; i++) {
            if (target.charAt(i) == typed.charAt(i)) {
                correctChars++;
            } else {
                errors++;
            }
        }

        double grossWpm = (typed.length() / 5.0) / minutes;
        double netWpm = Math.max(0.0, grossWpm - (errors / minutes));
        double cpm = correctChars / minutes;
        double accuracy = (maxLen == 0) ? 0.0 : (correctChars * 100.0) / maxLen;

        TypingResult result = new TypingResult(
                LocalDateTime.now(), difficulty.toUpperCase(),
                elapsedSeconds, grossWpm, netWpm, cpm, accuracy, errors
        );

        history.add(result);
        saveHistory();
        return result;
    }

    public String buildErrorPointer(String target, String typed) {
        int maxLen = Math.max(target.length(), typed.length());
        StringBuilder pointer = new StringBuilder();
        for (int i = 0; i < maxLen; i++) {
            char tChar = (i < target.length()) ? target.charAt(i) : '\0';
            char uChar = (i < typed.length()) ? typed.charAt(i) : '\0';
            pointer.append(tChar == uChar ? ' ' : '^');
        }
        return pointer.toString();
    }

    public List<TypingResult> getHistory() {
        return new ArrayList<>(history);
    }

    public double getBestNetWpm() {
        double best = 0.0;
        for (TypingResult r : history) {
            if (r.getNetWpm() > best) {
                best = r.getNetWpm();
            }
        }
        return best;
    }

    public double getAverageNetWpm() {
        if (history.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (TypingResult r : history) {
            sum += r.getNetWpm();
        }
        return sum / history.size();
    }

    public double getAverageAccuracy() {
        if (history.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (TypingResult r : history) {
            sum += r.getAccuracy();
        }
        return sum / history.size();
    }

    private void loadHistory() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isHeader = true;
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                if (line.trim().isEmpty()) {
                    continue;
                }
                TypingResult result = TypingResult.fromCsv(line);
                if (result != null) {
                    history.add(result);
                }
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Warning: Could not load saved history (" + e.getMessage() + ").");
        }
    }

    private void saveHistory() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write("timestamp,difficulty,seconds,gross_wpm,net_wpm,cpm,accuracy,errors");
            writer.newLine();
            for (TypingResult r : history) {
                writer.write(r.toCsv());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: Could not save history (" + e.getMessage() + ").");
        }
    }
}