import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpenseManager {
    private static final String FILE_NAME = "expenses.csv";
    private final List<Expense> expenses = new ArrayList<>();
    private int nextId = 1;

    public ExpenseManager() {
        loadFromFile();
    }

    public Expense addExpense(LocalDate date, String category, double amount, String description) {
        Expense expense = new Expense(nextId++, date, category, amount, description);
        expenses.add(expense);
        saveToFile();
        return expense;
    }

    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }

    public List<Expense> getByCategory(String category) {
        List<Expense> result = new ArrayList<>();
        for (Expense expense : expenses) {
            if (expense.getCategory().equalsIgnoreCase(category.trim())) {
                result.add(expense);
            }
        }
        return result;
    }

    public boolean deleteExpense(int id) {
        boolean removed = expenses.removeIf(e -> e.getId() == id);
        if (removed) {
            saveToFile();
        }
        return removed;
    }

    public Map<String, Double> getCategoryTotals() {
        Map<String, Double> totals = new HashMap<>();
        for (Expense expense : expenses) {
            String key = expense.getCategory();
            totals.put(key, totals.getOrDefault(key, 0.0) + expense.getAmount());
        }
        return totals;
    }

    public double getTotalSpending() {
        double sum = 0.0;
        for (Expense expense : expenses) {
            sum += expense.getAmount();
        }
        return sum;
    }

    private void loadFromFile() {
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
                Expense expense = Expense.fromCsv(line);
                if (expense != null) {
                    expenses.add(expense);
                    if (expense.getId() >= nextId) {
                        nextId = expense.getId() + 1;
                    }
                }
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Warning: Could not load saved expenses (" + e.getMessage() + ").");
        }
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write("id,date,category,amount,description");
            writer.newLine();
            for (Expense expense : expenses) {
                writer.write(expense.toCsv());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: Could not save expenses (" + e.getMessage() + ").");
        }
    }
}