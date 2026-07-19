package Users;

import java.awt.print.Book;
import java.time.LocalDate;

public class Reader extends Users {
    // Declaration
    private Book[] borrowedBooks;

    // Author constructor
    public Reader(
            String username,
            String password
    ) {
        super(username, password);
    };

    // Getters and Setters
    public Book[] getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(Book[] borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
};