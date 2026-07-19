import Information.Address;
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

    static void loginUser() {
        String username;
        String password;
        boolean login;

        System.out.print("Enter your username: ");
        username = scanner.nextLine();
        scanner.nextLine();

        System.out.print("Enter password: ");
        password = scanner.nextLine();
        scanner.nextLine();

        login = library.loginReader(username, password);

        if (login) {
            System.out.println("----------------------");
            System.out.println("You are logged in!");
            System.out.println("----------------------");
        } else {
            System.out.println("----------------------");
            System.out.println("user doesn't exists");
            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {
        boolean isNewUser;

        // Welcome message
        System.out.println("----------------------");
        System.out.println("Welcome to my Library!");
        System.out.println("----------------------");

        System.out.print("Are you new here? (Y-yes. Every other responses is no): ");
        isNewUser = scanner.nextLine().equalsIgnoreCase("y");

        if (isNewUser) {
            Reader newReader = createUser();
            library.createNewReader(newReader);
        } else {
            loginUser();
        }

        scanner.close();
    }
}