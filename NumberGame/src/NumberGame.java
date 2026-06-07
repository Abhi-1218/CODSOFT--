import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    // ── Game Configuration ──────────────────────────────────────────────────
    static final int MIN_NUMBER    = 1;
    static final int MAX_NUMBER    = 100;
    static final int MAX_ATTEMPTS  = 10;

    // ── Score Tracking ───────────────────────────────────────────────────────
    static int totalRoundsPlayed = 0;
    static int totalRoundsWon    = 0;
    static int totalAttempts     = 0;

    // ── Utilities ────────────────────────────────────────────────────────────
    static final Random  random  = new Random();
    static final Scanner scanner = new Scanner(System.in);

    // ════════════════════════════════════════════════════════════════════════
    //  MAIN
    // ════════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        printBanner();

        boolean keepPlaying = true;

        while (keepPlaying) {
            playRound();
            keepPlaying = askPlayAgain();
        }

        printFinalScore();
        System.out.println("\n  Thanks for playing! Goodbye! 👋\n");
        scanner.close();
    }

    // ════════════════════════════════════════════════════════════════════════
    //  GAME ROUND
    // ════════════════════════════════════════════════════════════════════════
    static void playRound() {
        totalRoundsPlayed++;

        int secretNumber = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
        int attemptsLeft = MAX_ATTEMPTS;
        boolean guessedCorrectly = false;

        printRoundHeader();

        while (attemptsLeft > 0) {
            int guess = getValidGuess(attemptsLeft);
            attemptsLeft--;
            totalAttempts++;

            if (guess == secretNumber) {
                int usedAttempts = MAX_ATTEMPTS - attemptsLeft;
                printSuccess(usedAttempts);
                totalRoundsWon++;
                guessedCorrectly = true;
                break;

            } else if (guess < secretNumber) {
                printTooLow(attemptsLeft);

            } else {
                printTooHigh(attemptsLeft);
            }
        }

        if (!guessedCorrectly) {
            printGameOver(secretNumber);
        }

        printRoundScore();
    }

    // ════════════════════════════════════════════════════════════════════════
    //  INPUT HANDLING
    // ════════════════════════════════════════════════════════════════════════
    static int getValidGuess(int attemptsLeft) {
        while (true) {
            System.out.printf("  ❯ Enter your guess [%d-%d]  (%d attempt%s left): ",
                    MIN_NUMBER, MAX_NUMBER,
                    attemptsLeft, attemptsLeft == 1 ? "" : "s");
            try {
                String input = scanner.nextLine().trim();
                int guess = Integer.parseInt(input);

                if (guess < MIN_NUMBER || guess > MAX_NUMBER) {
                    System.out.printf("  ⚠  Please enter a number between %d and %d.\n\n",
                            MIN_NUMBER, MAX_NUMBER);
                } else {
                    return guess;
                }
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Invalid input. Please enter a whole number.\n");
            }
        }
    }

    static boolean askPlayAgain() {
        while (true) {
            System.out.print("\n  🔁 Play again? (yes / no): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (answer.equals("yes") || answer.equals("y")) return true;
            if (answer.equals("no")  || answer.equals("n")) return false;
            System.out.println("  ⚠  Please type 'yes' or 'no'.");
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    //  DISPLAY HELPERS
    // ════════════════════════════════════════════════════════════════════════
    static void printBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════╗");
        System.out.println("  ║        🎯  NUMBER GUESSING GAME  🎯       ║");
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.printf ("  ║  Range : %3d  –  %-3d                     ║\n", MIN_NUMBER, MAX_NUMBER);
        System.out.printf ("  ║  Lives : %d attempts per round            ║\n", MAX_ATTEMPTS);
        System.out.println("  ╚══════════════════════════════════════════╝");
        System.out.println();
    }

    static void printRoundHeader() {
        System.out.println();
        System.out.println("  ┌──────────────────────────────────────────┐");
        System.out.printf ("  │           ROUND  %-3d                      │\n", totalRoundsPlayed);
        System.out.println("  │  I've picked a number. Can you find it?  │");
        System.out.println("  └──────────────────────────────────────────┘");
        System.out.println();
    }

    static void printSuccess(int usedAttempts) {
        System.out.println();
        System.out.println("  ✅  CORRECT! You nailed it! 🎉");
        System.out.printf ("      Solved in %d attempt%s.\n",
                usedAttempts, usedAttempts == 1 ? "" : "s");

        // Star rating
        String stars;
        if      (usedAttempts == 1)              stars = "★★★★★  Perfect!";
        else if (usedAttempts <= 3)              stars = "★★★★☆  Excellent!";
        else if (usedAttempts <= 6)              stars = "★★★☆☆  Good job!";
        else if (usedAttempts <= MAX_ATTEMPTS-2) stars = "★★☆☆☆  Not bad!";
        else                                     stars = "★☆☆☆☆  Close call!";
        System.out.println("      " + stars);
    }

    static void printTooLow(int attemptsLeft) {
        System.out.println("  📉  Too LOW!  The number is higher.");
        if (attemptsLeft == 1) System.out.println("  ⚠  Last attempt — make it count!");
        else if (attemptsLeft <= 3) System.out.printf("  ⏳  Only %d attempts remaining!\n", attemptsLeft);
        System.out.println();
    }

    static void printTooHigh(int attemptsLeft) {
        System.out.println("  📈  Too HIGH!  The number is lower.");
        if (attemptsLeft == 1) System.out.println("  ⚠  Last attempt — make it count!");
        else if (attemptsLeft <= 3) System.out.printf("  ⏳  Only %d attempts remaining!\n", attemptsLeft);
        System.out.println();
    }

    static void printGameOver(int secretNumber) {
        System.out.println();
        System.out.println("  ❌  GAME OVER!  You've used all your attempts.");
        System.out.printf ("      The number was: %d\n", secretNumber);
    }

    static void printRoundScore() {
        System.out.println();
        System.out.println("  ─────────────────────────────────────────");
        System.out.printf ("  📊  Score so far │ Rounds: %d  Won: %d  Lost: %d\n",
                totalRoundsPlayed, totalRoundsWon,
                totalRoundsPlayed - totalRoundsWon);
        System.out.println("  ─────────────────────────────────────────");
    }

    static void printFinalScore() {
        double winRate = totalRoundsPlayed == 0 ? 0
                : (totalRoundsWon * 100.0 / totalRoundsPlayed);
        double avgAttempts = totalRoundsWon == 0 ? 0
                : (totalAttempts * 1.0 / totalRoundsPlayed);

        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════╗");
        System.out.println("  ║             🏆  FINAL SCORE  🏆            ║");
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.printf ("  ║  Rounds Played : %-4d                     ║\n", totalRoundsPlayed);
        System.out.printf ("  ║  Rounds Won    : %-4d                     ║\n", totalRoundsWon);
        System.out.printf ("  ║  Rounds Lost   : %-4d                     ║\n", totalRoundsPlayed - totalRoundsWon);
        System.out.printf ("  ║  Win Rate      : %-5.1f%%                  ║\n", winRate);
        System.out.printf ("  ║  Avg Attempts  : %-5.1f per round         ║\n", avgAttempts);
        System.out.println("  ╠══════════════════════════════════════════╣");

        String grade;
        if      (winRate == 100) grade = "S  — Legendary!";
        else if (winRate >= 80)  grade = "A  — Outstanding!";
        else if (winRate >= 60)  grade = "B  — Good effort!";
        else if (winRate >= 40)  grade = "C  — Keep practicing!";
        else                     grade = "D  — Better luck next time!";

        System.out.printf ("  ║  Grade  : %-32s║\n", grade);
        System.out.println("  ╚══════════════════════════════════════════╝");
    }
}
