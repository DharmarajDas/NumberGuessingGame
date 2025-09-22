import java.util.*;

public class Game {
    private int numberToGuess;
    private int maxAttempts;
    private int range;
    private Player player;
    private List<Integer> guesses = new ArrayList<>();

    public Game(Player player) {
        this.player = player;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);

        // Select difficulty
        System.out.println("\nChoose difficulty level:");
        System.out.println("1. Easy (1-50, 10 attempts)");
        System.out.println("2. Medium (1-100, 7 attempts)");
        System.out.println("3. Hard (1-500, 5 attempts)");
        int choice = getValidInt(scanner, 1, 3);

        if (choice == 1) {
            range = 50; maxAttempts = 10;
        } else if (choice == 2) {
            range = 100; maxAttempts = 7;
        } else {
            range = 500; maxAttempts = 5;
        }

        Random rand = new Random();
        numberToGuess = rand.nextInt(range) + 1;

        long startTime = System.currentTimeMillis();

        System.out.println("\n🎲 I have picked a number between 1 and " + range + ".");
        System.out.println("You have " + maxAttempts + " attempts!");

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.print("Enter your guess: ");
            int guess = getValidInt(scanner, 1, range);

            guesses.add(guess);

            if (guess == numberToGuess) {
                long endTime = System.currentTimeMillis();
                long timeTaken = (endTime - startTime) / 1000;

                int score = 100 - attempt * 10 - (int) timeTaken;
                if (score < 0) score = 0;

                player.addScore(score); // ✅ update cumulative score
                Leaderboard.saveScore(player); // ✅ save after each round

                System.out.println("\n🎉 Correct! You guessed in " + attempt + " tries.");
                System.out.println("⏱ Time: " + timeTaken + " seconds");
                System.out.println("🎯 Score this round: " + score);
                System.out.println("⭐ Total Score so far: " + player.getScore());

                return;
            } else {
                giveFeedback(guess);

                if (attempt == 3) {
                    giveHint();
                }

                System.out.println("Attempts left: " + (maxAttempts - attempt));
                System.out.println("Previous guesses: " + guesses);
            }
        }

        System.out.println("\n❌ Out of attempts! The number was: " + numberToGuess);
        Leaderboard.saveScore(player); // ✅ still save progress
    }

    private void giveFeedback(int guess) {
        int diff = Math.abs(guess - numberToGuess);

        if (guess < numberToGuess) {
            if (diff <= 5) System.out.println("🔥 Very close but too low!");
            else if (diff <= 10) System.out.println("⚡ Close but too low!");
            else System.out.println("Too low!");
        } else {
            if (diff <= 5) System.out.println("🔥 Very close but too high!");
            else if (diff <= 10) System.out.println("⚡ Close but too high!");
            else System.out.println("Too high!");
        }
    }

    private void giveHint() {
        if (numberToGuess % 2 == 0) {
            System.out.println("💡 Hint: The number is even!");
        } else {
            System.out.println("💡 Hint: The number is odd!");
        }
    }

    private int getValidInt(Scanner scanner, int min, int max) {
        while (true) {
            try {
                int num = Integer.parseInt(scanner.nextLine());
                if (num >= min && num <= max) {
                    return num;
                } else {
                    System.out.print("Invalid input. Enter between " + min + " and " + max + ": ");
                }
            } catch (Exception e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}
