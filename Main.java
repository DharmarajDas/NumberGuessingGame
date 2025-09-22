import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println(" 🎮 Welcome to Number Guessing Game ");
        System.out.println("==================================");

        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine().trim();

        Player player = new Player(playerName);

        while (true) {
            // Show main menu
            System.out.println("\n========= MAIN MENU =========");
            System.out.println("1. Play Game");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Exit");
            System.out.println("=============================");
            System.out.print("Choose an option: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                continue;
            }

            switch (choice) {
                case 1:
                    Game game = new Game(player);
                    game.start();
                    break;
                case 2:
                    Leaderboard.showLeaderboard();
                    break;
                case 3:
                    System.out.println("\n👋 Goodbye, " + player.getName() + "!");
                    System.out.println("⭐ Your final total score: " + player.getScore());
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
