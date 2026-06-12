# 🎯 Number Guessing Game — Java

> A fully-featured, console-based Number Guessing Game built in Java

---

## 📌 About the Project

The goal was to create a Number Guessing Game from scratch using core Java concepts — no external libraries, no frameworks, just plain Java.

The game generates a secret random number between **1 and 100**, and the player must guess it within **10 attempts**. After each guess, the game tells you whether your guess was too high, too low, or correct. You can play multiple rounds and your overall score is tracked across all rounds.

This project helped me practice:

- Java basics (variables, loops, conditionals)
- Object-oriented thinking
- Input validation and exception handling
- Console UI design with formatted output

---

## ✨ Features

| Feature                           | Description                                                                             |
| --------------------------------- | --------------------------------------------------------------------------------------- |
| 🎲 Random Number Generation       | A new secret number (1–100) is generated every round using `java.util.Random`           |
| 📉 Too Low / 📈 Too High Feedback | After every guess, the player is told which direction to go                             |
| ⚠️ Limited Attempts               | Each round allows a maximum of **10 attempts**                                          |
| 🔁 Multiple Rounds                | After each round, the player can choose to play again or quit                           |
| 📊 Live Score Display             | Rounds played, won, and lost are shown after every round                                |
| 🏆 Final Score & Grade            | At the end, the player receives a full stats summary with a letter grade                |
| ⭐ Star Rating                    | Each round is rated 1–5 stars based on how few attempts were used                       |
| 🛡️ Input Validation               | The game gracefully handles invalid inputs (letters, out-of-range numbers, blank input) |
| ⏳ Urgency Warnings               | When 3 or fewer attempts remain, a warning is shown                                     |

---

## 🎬 Demo

```
  ╔══════════════════════════════════════════╗
  ║        🎯  NUMBER GUESSING GAME  🎯       ║
  ╠══════════════════════════════════════════╣
  ║  Range :   1  –  100                     ║
  ║  Lives : 10 attempts per round           ║
  ╚══════════════════════════════════════════╝

  ┌──────────────────────────────────────────┐
  │           ROUND  1                       │
  │  I've picked a number. Can you find it?  │
  └──────────────────────────────────────────┘

  ❯ Enter your guess [1-100]  (10 attempts left): 50
  📈  Too HIGH!  The number is lower.

  ❯ Enter your guess [1-100]  (9 attempts left): 25
  📉  Too LOW!  The number is higher.

  ❯ Enter your guess [1-100]  (8 attempts left): 37
  ✅  CORRECT! You nailed it! 🎉
      Solved in 3 attempts.
      ★★★★☆  Excellent!

  ─────────────────────────────────────────
  📊  Score so far │ Rounds: 1  Won: 1  Lost: 0
  ─────────────────────────────────────────

  🔁 Play again? (yes / no): no

  ╔══════════════════════════════════════════╗
  ║             🏆  FINAL SCORE  🏆            ║
  ╠══════════════════════════════════════════╣
  ║  Rounds Played : 1                       ║
  ║  Rounds Won    : 1                       ║
  ║  Rounds Lost   : 0                       ║
  ║  Win Rate      : 100.0%                  ║
  ║  Avg Attempts  : 3.0  per round          ║
  ╠══════════════════════════════════════════╣
  ║  Grade  : S  — Legendary!                ║
  ╚══════════════════════════════════════════╝
```

---

## 📁 Project Structure

```
NumberGame/
│
├── src/
│   └── NumberGame.java       ← All game logic in one clean file
│
├── bin/                       ← Compiled .class files (auto-generated)
│
├── .vscode/
│   ├── launch.json           ← VS Code run configuration (press F5 to run)
│   └── settings.json         ← Java source path settings
│
├── .gitignore                ← Tells Git what NOT to upload
└── README.md                 ← You are here!
```

## 🎮 How to Play

1. When the game starts, a secret number between **1 and 100** is randomly chosen.
2. Type your guess and press **Enter**.
3. The game tells you:
   - `📉 Too LOW` — your guess is below the secret number
   - `📈 Too HIGH` — your guess is above the secret number
   - `✅ CORRECT` — you found it!
4. You have **10 attempts per round**. If you run out, the game reveals the number.
5. After each round, type `yes` to play again or `no` to quit.
6. Your **final score** is shown when you quit.

---

## 🧠 Game Logic

The core logic follows a simple flow:

```
START
  │
  ▼
Generate random number (1–100)
  │
  ▼
Player enters a guess
  │
  ├── Guess == Secret?  →  WIN 🎉 → Show star rating
  │
  ├── Guess < Secret?   →  "Too LOW ↑"
  │
  └── Guess > Secret?   →  "Too HIGH ↓"
  │
  ▼
Attempts left > 0?
  ├── YES → Loop back to guess
  └── NO  → GAME OVER ❌ → Reveal number
  │
  ▼
Play again? (yes/no)
  ├── YES → New round
  └── NO  → Show Final Score → EXIT
```

---

## 🏆 Scoring System

### ⭐ Per-Round Star Rating (based on attempts used)

| Attempts Used | Stars | Label       |
| ------------- | ----- | ----------- |
| 1             | ★★★★★ | Perfect!    |
| 2 – 3         | ★★★★☆ | Excellent!  |
| 4 – 6         | ★★★☆☆ | Good job!   |
| 7 – 8         | ★★☆☆☆ | Not bad!    |
| 9 – 10        | ★☆☆☆☆ | Close call! |

### 🎓 Final Grade (based on overall win rate)

| Win Rate | Grade                          |
| -------- | ------------------------------ |
| 100%     | **S** — Legendary!             |
| 80 – 99% | **A** — Outstanding!           |
| 60 – 79% | **B** — Good effort!           |
| 40 – 59% | **C** — Keep practicing!       |
| 0 – 39%  | **D** — Better luck next time! |

---

## 🔍 Code Overview

The entire game lives in a single file: `src/NumberGame.java`

Here's a breakdown of all the methods:

| Method               | Purpose                                                       |
| -------------------- | ------------------------------------------------------------- |
| `main()`             | Entry point — shows banner, runs game loop, shows final score |
| `playRound()`        | Manages one full round: generates number, handles guess loop  |
| `getValidGuess()`    | Reads and validates user input (handles bad input gracefully) |
| `askPlayAgain()`     | Prompts user to play again and validates their yes/no answer  |
| `printBanner()`      | Displays the welcome screen with game settings                |
| `printRoundHeader()` | Shows the round number header at the start of each round      |
| `printSuccess()`     | Congratulates the player and shows their star rating          |
| `printTooLow()`      | Informs the player their guess was too low                    |
| `printTooHigh()`     | Informs the player their guess was too high                   |
| `printGameOver()`    | Reveals the secret number when attempts run out               |
| `printRoundScore()`  | Shows running score totals after each round                   |
| `printFinalScore()`  | Displays full stats summary with win rate and grade           |

**Key Java concepts used:**

- `java.util.Random` for number generation
- `java.util.Scanner` for reading user input
- `try/catch` with `NumberFormatException` for input validation
- `printf()` for aligned, formatted console output
- Static methods and class-level variables
- `while` loops and `break` statements
- Ternary operator for concise conditionals

---

## 📚 What I Learned

Building this project taught me several practical Java skills:

- How to generate random numbers within a custom range using `Random.nextInt()`
- How to read and validate user input from the console using `Scanner`
- How to handle runtime exceptions like `NumberFormatException` with `try/catch`
- How to format console output professionally using `System.out.printf()`
- How to structure a program using multiple static helper methods
- How to use loops to keep a game running until a condition is met
- How to track and calculate statistics like win rate and average attempts

---

## 🔮 Future Improvements

Ideas for extending this project:

- [ ] Add difficulty levels (Easy: 1–50, Medium: 1–100, Hard: 1–200)
- [ ] Save high scores to a `.txt` file using `FileWriter`
- [ ] Add a hint system (e.g., "The number is even")
- [ ] Add a timer to track how long each round takes
- [ ] Build a GUI version using Java Swing or JavaFX
- [ ] Add a leaderboard with player names

---

> ⭐ If you found this project helpful or interesting, please consider giving it a **star** on GitHub!
