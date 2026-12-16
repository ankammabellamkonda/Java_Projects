# Typing Speed Metric Evaluator (Java)

A console-based typing speed and accuracy assessment tool built with Core Java. This project demonstrates high-precision monotonic timing (`System.nanoTime()`), character-level string comparison, collections (`HashMap`, `ArrayList`), and automatic CSV history persistence without requiring any external libraries.

## Features

* **Multi-Difficulty Passages:** Choose from three difficulty levels—**Easy** (everyday sentences), **Medium** (technical concepts), and **Hard** (Java & SQL syntax snippets).
* **Comprehensive Metrics:** Evaluates **Gross WPM**, **Net WPM**, **CPM**, **Accuracy (%)**, and total error count for every session.
* **Visual Mistake Breakdown:** Highlights exact character mismatches, missing characters, and extra characters using `^` pointers directly beneath your typed text.
* **Automatic CSV Persistence:** Saves every timestamped test session to `typing_history.csv` so your progress is preserved across runs.
* **Performance Summary:** Tracks total tests taken, best Net WPM, average Net WPM, and average accuracy over time.
* **Skill Rating:** Assigns a skill tier (from *Warming Up* to *Pro Typist*) based on your Net WPM and accuracy.

## Metrics Evaluated

| Metric | Formula | What It Measures |
| :--- | :--- | :--- |
| **Gross WPM** | `(Total Typed Chars / 5) / Minutes` | Raw typing speed using the standard 5-character word unit |
| **Net WPM** | `max(0, Gross WPM - (Errors / Minutes))` | Effective speed after penalizing uncorrected mistakes |
| **CPM** | `Correct Chars / Minutes` | Accurate characters typed per minute |
| **Accuracy** | `(Correct Chars / Max Length) * 100` | Precision accounting for typos, missing, and extra characters |

## Project Structure

```text
TypingSpeedEvaluator/
├── TypingResult.java      # Model class for session metrics and CSV serialization
├── TypingEvaluator.java   # Passage pools, timing/diff evaluation, stats, and CSV I/O
├── TypingSpeedApp.java    # Console menu, timed input capture, and formatted output
└── typing_history.csv     # Auto-generated file storing past test results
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
   cd TypingSpeedEvaluator
   ```

2. **Compile** all three Java files:

   ```bash
   javac TypingResult.java TypingEvaluator.java TypingSpeedApp.java
   ```

3. **Run** the application:

   ```bash
   java TypingSpeedApp
   ```

## Data Storage (`typing_history.csv`)

After completing your first test, the application automatically creates `typing_history.csv` in the project directory:

```csv
timestamp,difficulty,seconds,gross_wpm,net_wpm,cpm,accuracy,errors
2026-12-16 22:15,EASY,14.82,53.44,49.39,263.16,98.48,1
```

You can open this file directly in Excel, Google Sheets, or any text editor to track your typing progress.

## Future Improvements

* Add a Java Swing desktop GUI with a live timer and real-time red/green character highlighting.
* Upgrade error calculation using the Levenshtein edit distance algorithm so a single missed letter does not shift the rest of the sentence.
* Support importing custom practice passages from external `.txt` files.