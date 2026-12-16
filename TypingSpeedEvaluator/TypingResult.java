import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TypingResult {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final LocalDateTime timestamp;
    private final String difficulty;
    private final double elapsedSeconds;
    private final double grossWpm;
    private final double netWpm;
    private final double cpm;
    private final double accuracy;
    private final int errorCount;

    public TypingResult(LocalDateTime timestamp, String difficulty, double elapsedSeconds,
                        double grossWpm, double netWpm, double cpm, double accuracy, int errorCount) {
        this.timestamp = timestamp;
        this.difficulty = difficulty;
        this.elapsedSeconds = elapsedSeconds;
        this.grossWpm = grossWpm;
        this.netWpm = netWpm;
        this.cpm = cpm;
        this.accuracy = accuracy;
        this.errorCount = errorCount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public double getElapsedSeconds() {
        return elapsedSeconds;
    }

    public double getGrossWpm() {
        return grossWpm;
    }

    public double getNetWpm() {
        return netWpm;
    }

    public double getCpm() {
        return cpm;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public int getErrorCount() {
        return errorCount;
    }

    public String toCsv() {
        return String.format("%s,%s,%.2f,%.2f,%.2f,%.2f,%.2f,%d",
                timestamp.format(FORMATTER), difficulty, elapsedSeconds,
                grossWpm, netWpm, cpm, accuracy, errorCount);
    }

    public static TypingResult fromCsv(String line) {
        String[] parts = line.split(",");
        if (parts.length < 8) {
            return null;
        }
        LocalDateTime time = LocalDateTime.parse(parts[0].trim(), FORMATTER);
        String difficulty = parts[1].trim();
        double seconds = Double.parseDouble(parts[2].trim());
        double grossWpm = Double.parseDouble(parts[3].trim());
        double netWpm = Double.parseDouble(parts[4].trim());
        double cpm = Double.parseDouble(parts[5].trim());
        double accuracy = Double.parseDouble(parts[6].trim());
        int errors = Integer.parseInt(parts[7].trim());
        return new TypingResult(time, difficulty, seconds, grossWpm, netWpm, cpm, accuracy, errors);
    }

    @Override
    public String toString() {
        return String.format("%-16s | %-8s | %6.1fs | %6.1f | %6.1f | %6.1f%% | %d",
                timestamp.format(FORMATTER), difficulty, elapsedSeconds,
                grossWpm, netWpm, accuracy, errorCount);
    }
}