import Information.Address;
import LibraryItems.Book;
import LibraryItems.Library;
import Users.Reader;

import java.util.Scanner;

public class Main {
    static String libraryName = "Mestska knihovna";
    static Address address = new Address(
            "Prague 1",
            "Prague",
            "Czech Republic"
    );

    static Library library = new Library(libraryName, address);

    static Scanner scanner = new Scanner(System.in);

    static Reader createUser() {
        String newUsername, newPassword;

        System.out.print("Enter username: ");
        newUsername = scanner.nextLine();

        System.out.print("Enter password: ");
        newPassword = scanner.nextLine();

        return new Reader(newUsername, newPassword);
    };

    static Reader loginUser() {
        String username;
        String password;
        Reader login;

        System.out.print("Enter your username: ");
        username = scanner.nextLine();
        scanner.nextLine();

        System.out.print("Enter password: ");
        password = scanner.nextLine();
        scanner.nextLine();

        login = library.loginReader(username, password);

        if (login != null) {
            System.out.println("----------------------");
            System.out.println("You are logged in!");
            System.out.println("----------------------");
            return login;
        } else {
            System.out.println("----------------------");
            System.out.println("User doesn't exists");
            System.out.println("----------------------");
            return null;
        }
    }

    public static void main(String[] args) {
        boolean isNewUser;
        boolean running = true;
        int libraryMenuChoice;
        int borrowedID;
        int returnID;
        Reader loggedInReader = null;

        // Welcome message
        System.out.println("----------------------");
        System.out.println("Welcome to my Library!");
        System.out.println("----------------------");

        System.out.print("Are you new here? (Y-yes. Every other responses is no): ");
        isNewUser = scanner.nextLine().equalsIgnoreCase("y");

        if (isNewUser) {
            loggedInReader = createUser();
            library.createNewReader(loggedInReader);
        } else {
            loggedInReader = loginUser();
        }

        if (loggedInReader != null) {
            while (running) {
                // Library menu
                System.out.println("---------- Library Menu ------------");
                System.out.println("1. Borrow a book.");
                System.out.println("2. Return a book.");
                System.out.println("3. Show my borrowed books.");
                System.out.println("4. Exit.");

                libraryMenuChoice = scanner.nextInt();
                scanner.nextLine();

                switch (libraryMenuChoice) {
                    case 1:
                        System.out.print("Enter Book ID to borrow: ");
                        borrowedID = scanner.nextInt();
                        scanner.nextLine();
                        library.borrowBook(borrowedID, loggedInReader);
                        break;
                    case 2:
                        System.out.println("Enter Book ID to return: ");
                        returnID = scanner.nextInt();
                        scanner.nextLine();
                        library.returnBook(returnID, loggedInReader);
                        break;
                    case 3:
                        System.out.println("Your books: ");
                        for (Book book : loggedInReader.getBorrowedBooks()) {
                            System.out.println("-" + book.getName() + " (ID: " + book.getId() + ")");
                        }
                        break;
                    case 4:
                        running = false;
                        System.out.println("Thank you for visiting. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid input option. Try again.");
                }
            }
        }

        scanner.close();
    }
}