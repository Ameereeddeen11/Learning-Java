package Users;

import LibraryItems.Book;
import java.util.ArrayList;

public class Reader extends Users {
    // Declaration
    private ArrayList<Book> borrowedBooks;

    // Author constructor
    public Reader(
            String username,
            String password
    ) {
        super(username, password);
    };

    // Getters and Setters
    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(
            ArrayList<Book> borrowedBooks
    ) {
        this.borrowedBooks = borrowedBooks;
    }

    // borrow and searching and return book
    public void borrowBook(
            Book book
    ) {
        this.borrowedBooks.add(book);
    }

    public boolean searchingBook(
            Book book
    ) {
        return this.borrowedBooks.contains(book);
    }

    public void returnBook(
            Book book
    ) {
        this.borrowedBooks.remove(book);
    }
};