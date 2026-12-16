# Personal Expense Tracker (Java)

A console-based personal expense tracking application built with Core Java. This project demonstrates object-oriented design, collections (`ArrayList`, `HashMap`), date handling (`java.time.LocalDate`), and automatic local file persistence using CSV—without requiring any external libraries.

## Features

* **Add & Delete Expenses:** Record expenses with a date, category, amount, and description, or remove entries by ID.
* **Automatic CSV Persistence:** Expenses are automatically saved to and loaded from `expenses.csv`, so your data persists across sessions.
* **View Formatted Table:** Displays all recorded expenses in an aligned console table with item counts and subtotals.
* **Category Spending Summary:** Aggregates total spending per category alongside your overall total.
* **Filter by Category:** Quickly search and view expenses belonging to a specific category (case-insensitive).
* **Input & Date Validation:** Validates numeric amounts, blocks empty fields, and parses `YYYY-MM-DD` dates (defaulting to today's date when left blank).

## Project Structure

```text
ExpenseTracker/
├── Expense.java            # Model class for an expense record and CSV serialization
├── ExpenseManager.java     # Business logic, category aggregation, and CSV file I/O
├── ExpenseTrackerApp.java  # Console menu, input validation, and formatted table output
└── expenses.csv            # Auto-generated file storing saved expenses
```

## Prerequisites

* **Java Development Kit (JDK) 8 or higher** installed and configured in your system `PATH`.

Verify your installation by running:

```bash
java -version
javac -version
```

## How to Run

1. **Navigate** into the project folder:

   ```bash
   cd ExpenseTracker
   ```

2. **Compile** all three Java files:

   ```bash
   javac Expense.java ExpenseManager.java ExpenseTrackerApp.java
   ```

3. **Run** the application:

   ```bash
   java ExpenseTrackerApp
   ```

## Data Storage (`expenses.csv`)

When you add your first expense, the application automatically creates `expenses.csv` in the project directory with the following structure:

```csv
id,date,category,amount,description
1,2026-12-16,Food,250.0,Lunch with friends
2,2026-12-16,Travel,120.0,Metro card recharge
```

You can open this file directly in Excel, Google Sheets, or any text editor.

## Future Improvements

* Add monthly expense filtering and budget limit alerts.
* Migrate storage from CSV to a relational database (MySQL/SQLite) using JDBC.
* Export monthly spending reports to formatted text or PDF files.
* Convert the backend logic into a Spring Boot REST API.