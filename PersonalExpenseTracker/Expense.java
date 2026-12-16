import java.time.LocalDate;

public class Expense {
    private final int id;
    private final LocalDate date;
    private final String category;
    private final double amount;
    private final String description;

    public Expense(int id, LocalDate date, String category, double amount, String description) {
        this.id = id;
        this.date = date;
        this.category = sanitize(category);
        this.amount = amount;
        this.description = sanitize(description);
    }

    private String sanitize(String text) {
        return text.trim().replace(",", ";").replace("\n", " ");
    }

    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public String toCsv() {
        return id + "," + date + "," + category + "," + amount + "," + description;
    }

    public static Expense fromCsv(String line) {
        String[] parts = line.split(",", 5);
        if (parts.length < 5) {
            return null;
        }
        int id = Integer.parseInt(parts[0].trim());
        LocalDate date = LocalDate.parse(parts[1].trim());
        String category = parts[2].trim();
        double amount = Double.parseDouble(parts[3].trim());
        String description = parts[4].trim();
        return new Expense(id, date, category, amount, description);
    }

    @Override
    public String toString() {
        return String.format("%-4d | %-10s | %-14s | Rs. %9.2f | %s",
                id, date, category, amount, description);
    }
}