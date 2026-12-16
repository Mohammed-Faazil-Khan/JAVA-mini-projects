# 🎓 SGPA Calculator

A command-line SGPA (Semester Grade Point Average) calculator written in Java. Enter your credits and grade points for each subject, and it gives you your SGPA.

## How to Run

You need the **JDK (Java Development Kit)** installed.

1. Copy `Main.java` from this folder.
2. Open a terminal in the same folder and run these commands in order:

```
javac Main.java
java Main
```

## How It Works

SGPA is a weighted average of your grade points, where each subject's weight is its credits:

```
SGPA = (sum of credits × grade point for every subject) ÷ (sum of all credits)
```

A 4-credit subject therefore moves your SGPA more than a 2-credit one.

## Rules

- First enter the **number of subjects** (must be at least 1).
- For each subject, enter its **credits** (must be greater than 0) and its **grade point** (between 0 and 10).
- An invalid value is rejected and only that value is asked again.
- The SGPA is shown rounded to **2 decimal places**.

## Sample Run

```
Enter the number of subjects: 5
Enter the credit for subject 1: 4
Enter the grade point for subject 1: 5
Enter the credit for subject 2: 2
Enter the grade point for subject 2: 8
Enter the credit for subject 3: 2
Enter the grade point for subject 3: 10
Enter the credit for subject 4: 5
Enter the grade point for subject 4: 8
Enter the credit for subject 5: 4
Enter the grade point for subject 5: 9
SGPA: 7.76
```

## What I Learned

- How SGPA really works: a weighted average, not a plain average
- The integer division trap in Java (`82 / 9` gives `9`) and how using `double` avoids it
- Keeping running totals across loop passes
- Formatting output with `System.out.printf("%.2f")`
- Input validation: a separate `while` loop for each value, so only the bad one is re-asked
- Guarding against division by zero, which gives `NaN` with `double`s

## Known Limitation

Typing text where a number is expected (for example `abc`) crashes the program. I plan to fix this with `try/catch` input handling.

## What's Next

The next project is a **Bank Account Simulator**, my first program built with classes and objects.

Enjoy the number crunching ;)
