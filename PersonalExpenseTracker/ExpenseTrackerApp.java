import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ExpenseTrackerApp {
    private final Scanner input = new Scanner(System.in);
    private final ExpenseManager manager = new ExpenseManager();

    public static void main(String[] args) {
        new ExpenseTrackerApp().start();
    }

    public void start() {
        System.out.println("=== Personal Expense Tracker ===");

        while (true) {
            System.out.println("\n1 - Add Expense");
            System.out.println("2 - View All Expenses");
            System.out.println("3 - Category Spending Summary");
            System.out.println("4 - Filter by Category");
            System.out.println("5 - Delete Expense");
            System.out.println("6 - Exit");
            System.out.print("Choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    handleAdd();
                    break;
                case 2:
                    printTable(manager.getAllExpenses());
                    break;
                case 3:
                    printCategorySummary();
                    break;
                case 4:
                    handleFilter();
                    break;
                case 5:
                    handleDelete();
                    break;
                case 6:
                    System.out.println("Expenses saved to expenses.csv. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Select a number from 1 to 6.");
            }
        }
    }

    private void handleAdd() {
        LocalDate date = readDateOrToday();
        String category = readNonEmpty("Category (e.g., Food, Travel, Bills): ");
        double amount = readPositiveDouble("Amount (Rs.): ");
        String description = readNonEmpty("Description: ");

        Expense added = manager.addExpense(date, category, amount, description);
        System.out.println("Added expense #" + added.getId() + ".");
    }

    private void printTable(List<Expense> list) {
        if (list.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("\nID   | Date       | Category       | Amount        | Description");
        System.out.println("-----+------------+----------------+---------------+--------------------");
        double subtotal = 0.0;
        for (Expense expense : list) {
            System.out.println(expense);
            subtotal += expense.getAmount();
        }
        System.out.println("-----+------------+----------------+---------------+--------------------");
        System.out.printf("Total: Rs. %.2f (%d item(s))%n", subtotal, list.size());
    }

    private void printCategorySummary() {
        Map<String, Double> totals = manager.getCategoryTotals();
        if (totals.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        System.out.println("\nCategory       | Total Spent");
        System.out.println("---------------+---------------");
        for (Map.Entry<String, Double> entry : totals.entrySet()) {
            System.out.printf("%-14s | Rs. %9.2f%n", entry.getKey(), entry.getValue());
        }
        System.out.println("---------------+---------------");
        System.out.printf("Overall Total  | Rs. %9.2f%n", manager.getTotalSpending());
    }

    private void handleFilter() {
        String category = readNonEmpty("Enter category to filter: ");
        printTable(manager.getByCategory(category));
    }

    private void handleDelete() {
        System.out.print("Enter Expense ID to delete: ");
        int id = readInt();
        if (manager.deleteExpense(id)) {
            System.out.println("Expense #" + id + " deleted.");
        } else {
            System.out.println("No expense found with ID " + id + ".");
        }
    }

    private LocalDate readDateOrToday() {
        while (true) {
            System.out.print("Date (YYYY-MM-DD, press Enter for today): ");
            String raw = input.nextLine().trim();
            if (raw.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(raw);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid format. Use YYYY-MM-DD (for example, 2026-12-16).");
            }
        }
    }

    private String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid whole number: ");
            }
        }
    }

    private double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(input.nextLine().trim());
                if (value > 0) {
                    return value;
                }
                System.out.println("Amount must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid numeric amount.");
            }
        }
    }
}