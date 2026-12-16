import java.util.List;
import java.util.Scanner;

public class TypingSpeedApp {
    private final Scanner input = new Scanner(System.in);
    private final TypingEvaluator evaluator = new TypingEvaluator();

    public static void main(String[] args) {
        new TypingSpeedApp().start();
    }

    public void start() {
        System.out.println("=== Typing Speed Metric Evaluator ===");

        while (true) {
            System.out.println("\n1 - Start Typing Test");
            System.out.println("2 - View Test History");
            System.out.println("3 - View Performance Summary");
            System.out.println("4 - Exit");
            System.out.print("Choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    runTest();
                    break;
                case 2:
                    showHistory();
                    break;
                case 3:
                    showSummary();
                    break;
                case 4:
                    System.out.println("History saved to typing_history.csv. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Select a number from 1 to 4.");
            }
        }
    }

    private void runTest() {
        String difficulty = chooseDifficulty();
        String passage = evaluator.getRandomPassage(difficulty);

        System.out.println("\nDifficulty: " + difficulty);
        System.out.println("Type the exact text below and press Enter when finished:\n");
        System.out.println(">> " + passage);
        System.out.print("\nPress Enter to start the timer...");
        input.nextLine();

        System.out.print("\nType here: ");
        long startTime = System.nanoTime();
        String typed = input.nextLine();
        long elapsedNanos = System.nanoTime() - startTime;

        TypingResult result = evaluator.evaluate(passage, typed, elapsedNanos, difficulty);

        System.out.println("\n--- Session Results ---");
        System.out.printf("Time Taken : %.2f seconds%n", result.getElapsedSeconds());
        System.out.printf("Gross WPM  : %.1f%n", result.getGrossWpm());
        System.out.printf("Net WPM    : %.1f%n", result.getNetWpm());
        System.out.printf("CPM        : %.1f%n", result.getCpm());
        System.out.printf("Accuracy   : %.1f%%%n", result.getAccuracy());
        System.out.printf("Errors     : %d%n", result.getErrorCount());
        System.out.println("Rating     : " + getSkillRating(result.getNetWpm(), result.getAccuracy()));

        if (result.getErrorCount() > 0) {
            System.out.println("\nMistake Breakdown (^ marks mismatched or missing characters):");
            System.out.println("Expected: " + passage);
            System.out.println("Typed   : " + typed);
            System.out.println("Errors  : " + evaluator.buildErrorPointer(passage, typed));
        }
    }

    private String chooseDifficulty() {
        while (true) {
            System.out.println("\nSelect Difficulty:");
            System.out.println("1 - Easy (Everyday sentences)");
            System.out.println("2 - Medium (Technical concepts)");
            System.out.println("3 - Hard (Java & SQL code snippets)");
            System.out.print("Choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    return "EASY";
                case 2:
                    return "MEDIUM";
                case 3:
                    return "HARD";
                default:
                    System.out.println("Please select 1, 2, or 3.");
            }
        }
    }

    private void showHistory() {
        List<TypingResult> history = evaluator.getHistory();
        if (history.isEmpty()) {
            System.out.println("No typing tests recorded yet.");
            return;
        }

        System.out.println("\nDate & Time      | Level    | Time    | Gross  | Net    | Acc.    | Errors");
        System.out.println("-----------------+----------+---------+--------+--------+---------+-------");
        for (TypingResult r : history) {
            System.out.println(r);
        }
    }

    private void showSummary() {
        List<TypingResult> history = evaluator.getHistory();
        if (history.isEmpty()) {
            System.out.println("Complete at least one test to view summary stats.");
            return;
        }

        System.out.println("\n--- Overall Performance ---");
        System.out.printf("Total Tests Taken : %d%n", history.size());
        System.out.printf("Best Net WPM      : %.1f%n", evaluator.getBestNetWpm());
        System.out.printf("Average Net WPM   : %.1f%n", evaluator.getAverageNetWpm());
        System.out.printf("Average Accuracy  : %.1f%%%n", evaluator.getAverageAccuracy());
    }

    private String getSkillRating(double netWpm, double accuracy) {
        if (accuracy < 80.0) {
            return "Focus on accuracy first";
        } else if (netWpm >= 65.0) {
            return "Pro Typist";
        } else if (netWpm >= 45.0) {
            return "Fast & Reliable";
        } else if (netWpm >= 30.0) {
            return "Steady Intermediate";
        }
        return "Warming Up";
    }

    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}