import Information.Address;
import Information.Name;
import LibraryItems.Book;
import LibraryItems.Library;
import LibraryItems.LibraryItem;
import Users.Author;
import Users.Reader;

import java.time.LocalDate;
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

        // Creating names
        Name name1 = new Name("Amir", "Mira");
        Name name2 = new Name("Karel", "Čapek");
        Name name3 = new Name("Erich", "Remarque");
        name3.setMiddleName("Maria");

        // Creating authors
        Author author1 = new Author(
                name1,
                "Phd.",
                name1.getFirstName() + name1.getLastName(),
                "12345"
        );

        Author author2 = new Author(
                name2,
                "PhDr.",
                name2.getFirstName() + name2.getLastName(),
                "asdf"
        );

        Author author3 = new Author(
                name3,
                "",
                name3.getFirstName() + name3.getMiddleName() + name3.getLastName(),
                "09876"
        );

        // Adding books to Library
        Book book1 = new Book(
                library.getId(),
                new int[]{author1.getId()},
                true,
                "Amir's book",
                LocalDate.of(2026, 7, 19)
        );

        Book book2 = new Book(
                library.getId(),
                new int[]{author2.getId()},
                true,
                "R.U.R",
                // I don't know the exact day the book was released, so I made up
                LocalDate.of(1920, 10, 9)
        );

        Book book3 = new Book(
                library.getId(),
                new int[]{author3.getId()},
                false,
                "All Quiet on the Western Front",
                // I don't know the exact day the book was released, so I made up
                LocalDate.of(1929, 1, 10)
        );

        // Adding books to Library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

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
                System.out.println("0. Show books in Library.");
                System.out.println("1. Borrow a book.");
                System.out.println("2. Return a book.");
                System.out.println("3. Show my borrowed books.");
                System.out.println("4. Exit.");

                System.out.print("Choose an option: ");
                libraryMenuChoice = scanner.nextInt();
                scanner.nextLine();

                switch (libraryMenuChoice) {
                    case 0:
                        library.printBooks();
                        break;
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
                        for (LibraryItem item : loggedInReader.getBorrowedBooks()) {
                            System.out.println("-" + item.getName() + " (ID: " + item.getId() + ")");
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