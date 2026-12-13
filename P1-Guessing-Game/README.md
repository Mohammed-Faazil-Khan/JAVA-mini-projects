# 🎯 Number Guessing Game

A fun command-line game written in Java. The computer picks a secret number, and you try to guess it in as few tries as you can.

## How to Run

You need the **JDK (Java Development Kit)** installed.

1. Copy `Main.java` from this folder.
2. Open a terminal in the same folder and run these commands in order:

```
javac Main.java
java Main
```

## Rules

- The program picks a random number from **1 to 100** (inclusive).
- You get **6 valid guesses**.
- After every guess you are told whether it was **too high** or **too low**, and the allowed range **shrinks** to help you close in on the number.
- A guess outside the current range is rejected and does **not** use up an attempt.
- If you run out of guesses, the secret number is revealed.

If you can win within 6 tries, you're a natural.

## Sample Run

```
Enter a number between 1 and 100: 56
Too Low!
Enter a number between 57 and 100: 70
Too High!
Enter a number between 57 and 69: 60
Too High!
Enter a number between 57 and 59: 58
Too Low!
Enter a number between 59 and 59: 59
You guessed the number!
Number of attempts: 5
```

## What I Learned

This is my first Java project. While building it I learned:

- Using `Random` and `Scanner` from the Java library
- Structuring a program with loops and conditions
- Using a constant (`final`) for a fixed value like the maximum attempts
- Debugging: fixing range bugs and an extra-prompt bug by reading my own output

I had genuine fun tracking down the silly errors along the way.

## What's Next

The next project is an **SGPA Calculator**.

Enjoy the number crunching ;)
