import java.util.Random;
import java.util.Scanner;

public class Main {
    static String[] symbols = {"🦅", "🪼", "🦄", "🐙", "🐲"};

    static String[] spinRow() {
        Random random = new Random();
        String[] row = new String[3];

        for (int i = 0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)];
        }

        return row;
    }
    static void printRow(String[] row) {
        System.out.println("--------------------------------");
        System.out.println(" " + String.join(" | ", row));
        System.out.println("--------------------------------");
    }
    static int getPayout(String[] row, int bet) {
        boolean everythingMatch = row[0].equals(row[1]) && row[1].equals(row[2]);
        boolean firstTwoMatch = row[0].equals(row[1]);
        boolean secondTwoMatch = row[1].equals(row[2]);

        if (everythingMatch) {
            return switch (row[0]) {
                case "🦅" -> bet * 3;
                case "🪼" -> bet * 4;
                case "🦄" -> bet * 5;
                case "🐙" -> bet * 6;
                case "🐲" -> bet * 10;
                default -> 0;
            };
        } else if (firstTwoMatch || secondTwoMatch) {
            return switch (firstTwoMatch ? row[0] : row[1]) {
                case "🦅" -> bet;
                case "🪼" -> bet * 2;
                case "🦄" -> bet * 3;
                case "🐙" -> bet * 4;
                case "🐲" -> bet * 5;
                default -> 0;
            };
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int balance = 100;
        int bet;
        int payout;
        String playAgain;
        String[] row;

        System.out.println("--------------------------------");
        System.out.println("Welcome to my Java Slot Machine!");
        System.out.print("Symbols: ");
        for (String symbol : symbols) {
            System.out.print(symbol + " ");
        }
        System.out.println();
        System.out.println("--------------------------------");

        while (balance > 0) {
            System.out.println("Current balance: $" + balance);
            System.out.print("Place your bet amount: ");
            bet = scanner.nextInt();
            scanner.nextLine();

            if (bet > balance) {
                System.out.println("INSUFFICIENT FUNDS");
                continue;
            } else if (bet <= 0) {
                System.out.println("Bet must be greater than $0");
                continue;
            } else {
                balance -= bet;
            }

            System.out.println("Spinning....");
            row = spinRow();
            printRow(row);

            payout = getPayout(row, bet);
            if (payout > 0) {
                System.out.println("You won $" + payout);
                balance += payout;
            } else {
                System.out.println("Sorry you lose this time 😔");
            }

            System.out.println("Do you want to continue playing?");
            System.out.print("Please enter Y/N: ");
            playAgain = scanner.nextLine().toUpperCase();
            if (!playAgain.equals("Y")) {
                break;
            }
        }

        System.out.println("Game over! Your final balance $" + balance);
        System.out.println("Goodbye!👋");

        scanner.close();
    }
}