package Users;

import LibraryItems.Book;
import LibraryItems.LibraryItem;

import java.util.ArrayList;

public class Reader extends Users {
    // Declaration
    private ArrayList<LibraryItem> LibraryItem;

    // Author constructor
    public Reader(
            String username,
            String password
    ) {
        super(username, password);

        this.LibraryItem = new ArrayList<LibraryItem>();
    };

    // Getters and Setters
    public ArrayList<LibraryItem> getBorrowedBooks() {
        return LibraryItem;
    }

    public void setBorrowedBooks(
            ArrayList<LibraryItem> borrowedBooks
    ) {
        this.LibraryItem = borrowedBooks;
    }

    // borrow and searching and return book
    public void borrowBook(
            LibraryItem item
    ) {
        this.LibraryItem.add(item);
    }

    public boolean searchingBook(
            LibraryItem item
    ) {
        return this.LibraryItem.contains(item);
    }

    public void returnBook(
            LibraryItem item
    ) {
        this.LibraryItem.remove(item);
    }
};