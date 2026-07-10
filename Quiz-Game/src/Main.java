import java.util.Scanner;
import java.util.SimpleTimeZone;

public class Main {
    public static void main(String[] args) {
        // Questions array[]
        String[] questions = {
                "Which of the following is not a primitive data type in Java?",
                "Which keyword is used to create a subclass in Java?",
                "What does the acronym \"DNS\" stand for in networking?",
                "Which OSI layer is responsible for IP addressing and routing?",
                "In SQL, which command is used to remove all records from a table without removing the table structure?",
                "Which of the following is considered a \"symmetric\" encryption algorithm?",
                "Which component is often referred to as the \"brain\" of the computer?",
                "What is the primary purpose of a \"Heat Sink\" in a computer?"
        };

        // Options array[][]
        String[][] options = {
                {"int", "boolean", "String", "double"},  // correct answer: String
                {"implements", "extends", "super", "inherits"},  // correct answer: extends
                {"Domain Name System", "Data Network Service", "Digital Name Server", "Dynamic Network Source"},  // correct answer: Domain Name System
                {"Data Link Layer", "Transport Layer", "Network Layer", "Session Layer"},  // correct answer: Network Layer
                {"DELETE", "DROP", "REMOVE", "TRUNCATE"},  // correct answer: TRUNCATE
                {"RSA", "AES", "ECC", "Diffie-Hellman"},  // correct answer: AES
                {"GPU", "RAM", "CPU", "Motherboard"},  // correct answer: CPU
                {"To increase clock speed", "To store temporary data", "To dissipate heat from components", "To regulate voltage"}  // correct answer: To dissipate heat from components
        };

        // Answers array[]
        int[] answers = {3, 2, 1, 3, 4, 2, 3, 3};

        int score = 0;
        int guess;

        Scanner scanner = new Scanner(System.in);

        // Welcome message
        System.out.println("------------------------");
        System.out.println("Welcome to my Quiz Game!");
        System.out.println("------------------------");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);

            for (int j = 0; j < options[i].length; j++) {
                System.out.println(String.valueOf(j + 1) + ". " + options[i][j]);
            }

            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if (guess == answers[i]) {
                System.out.println("------------------------");
                System.out.println("CORRECT!🥳");
                System.out.println("------------------------");
                score++;
            } else {
                System.out.println("------------------------");
                System.out.println("WRONG!");
                System.out.println("------------------------");
            }
        }

        System.out.println("Your final score is: " + score + " out of " + questions.length);

        scanner.close();
    }
}