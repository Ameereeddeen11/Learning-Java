import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {
                "rock",
                "paper",
                "scissors"
        };
        String playerChoice;
        String programChoice;
        String playResponse;
        boolean playAgain = true;

        System.out.println("Welcome to Rock Paper Scissors game!");

        do{
            System.out.print("Enter your more (rock, paper, scissors): ");
            playerChoice = scanner.nextLine().toLowerCase();

            if (!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissors")) {
                System.out.println("Invalid choice");
                continue;
            } else {
                programChoice = choices[random.nextInt(3)];
                System.out.println("Computer choice: " + programChoice);
                System.out.println("Your choice: " + playerChoice);

                boolean result = (
                        (playerChoice.equals("rock") && programChoice.equals("scissors"))
                                || (playerChoice.equals("paper") && programChoice.equals("rock"))
                                || (playerChoice.equals("scissors") && programChoice.equals("paper"))
                );

                if (playerChoice.equals(programChoice)) {
                    System.out.println("It's a tie!");
                } else if(result) {
                    System.out.println("You win!");
                } else {
                    System.out.println("You lose!");
                }
            }

            System.out.print("Do you want to play again? ");
            playResponse = scanner.nextLine().toLowerCase();
            playAgain = playResponse.equals("yes") || playResponse.equals("y");
        } while (playAgain);

        System.out.println("Thanks for playing! Goodbye");

        scanner.close();
    }
}