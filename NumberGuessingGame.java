import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    static Scanner sc     = new Scanner(System.in);
    static Random  random = new Random();

    static final int MIN_NUMBER   = 1;
    static final int MAX_NUMBER   = 100;
    static final int MAX_ATTEMPTS = 7;
    static final int MAX_ROUNDS   = 3;

    public static void main(String[] args) {
        printBanner();
        playGame();
    }

    static void printBanner() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║           NUMBER GUESSING GAME               ║");
        System.out.println("║       OIBSIP Java Internship - Task 2        ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  Rules:");
        System.out.println("  → Guess a number between " + MIN_NUMBER + " and " + MAX_NUMBER);
        System.out.println("  → You get " + MAX_ATTEMPTS + " attempts per round");
        System.out.println("  → You play " + MAX_ROUNDS + " rounds total");
        System.out.println("  → Fewer attempts = more points!");
        System.out.println();
    }

    static void playGame() {
        int totalScore = 0;
        int roundsWon  = 0;

        for (int round = 1; round <= MAX_ROUNDS; round++) {
            System.out.println("══════════════════════════════");
            System.out.println("  ROUND " + round + " of " + MAX_ROUNDS);
            System.out.println("══════════════════════════════");

            int result = playRound();
            if (result > 0) {
                roundsWon++;
                totalScore += result;
                System.out.println("  Points earned this round: " + result);
            } else {
                System.out.println("  No points this round. Better luck next time!");
            }
            System.out.println();
        }

        printFinalScore(totalScore, roundsWon);

        System.out.print("Want to play again? (yes / no): ");
        String again = sc.nextLine().trim().toLowerCase();
        if (again.equals("yes")) {
            System.out.println();
            playGame();
        } else {
            System.out.println("\nThanks for playing! Goodbye!");
        }
    }

    static int playRound() {
        int secretNumber = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
        int attemptsLeft = MAX_ATTEMPTS;

        System.out.println("I picked a number between " + MIN_NUMBER + " and " + MAX_NUMBER + ".");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts. Go!\n");

        while (attemptsLeft > 0) {
            System.out.print("Attempts left: " + attemptsLeft + "  -->  Enter your guess: ");

            int guess;
            try {
                guess = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number.\n");
                continue;
            }

            if (guess < MIN_NUMBER || guess > MAX_NUMBER) {
                System.out.println("  Please guess between " + MIN_NUMBER + " and " + MAX_NUMBER + ".\n");
                continue;
            }

            attemptsLeft--;

            if (guess == secretNumber) {
                int attemptsTaken = MAX_ATTEMPTS - attemptsLeft;
                System.out.println("\n  Correct! The number was " + secretNumber + ".");
                System.out.println("  You got it in " + attemptsTaken + " attempt(s).\n");
                return calculateScore(attemptsTaken);
            } else if (guess < secretNumber) {
                System.out.println("  Too Low! Try a higher number.\n");
            } else {
                System.out.println("  Too High! Try a lower number.\n");
            }
        }

        System.out.println("  Out of attempts! The number was: " + secretNumber + "\n");
        return 0;
    }

    static int calculateScore(int attemptsTaken) {
        return switch (attemptsTaken) {
            case 1 -> 100;
            case 2 -> 80;
            case 3 -> 60;
            case 4 -> 40;
            case 5 -> 30;
            case 6 -> 20;
            default -> 10;
        };
    }

    static void printFinalScore(int totalScore, int roundsWon) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║                 GAME OVER                   ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println("  Rounds Won  : " + roundsWon + " / " + MAX_ROUNDS);
        System.out.println("  Total Score : " + totalScore);
        System.out.println();
        if (totalScore >= 200) {
            System.out.println("  Amazing! You are a guessing genius!");
        } else if (totalScore >= 100) {
            System.out.println("  Good job! Keep practising!");
        } else if (totalScore > 0) {
            System.out.println("  Nice try! You can do better!");
        } else {
            System.out.println("  Don't give up, try again!");
        }
        System.out.println();
    }
}
