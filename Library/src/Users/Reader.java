package Users;

import LibraryItems.LibraryItem;

import java.util.ArrayList;

public class Reader extends User {
    // Declaration
    private ArrayList<LibraryItem> borrowedItems;

    // Author constructor
    public Reader(
            String username,
            String password
    ) {
        super(username, password);

        this.borrowedItems = new ArrayList<LibraryItem>();
    };

    // Getters and Setters
    public ArrayList<LibraryItem> getBorrowedBooks() {
        return borrowedItems;
    }

    public void setBorrowedBooks(
            ArrayList<LibraryItem> borrowedBooks
    ) {
        this.borrowedItems = borrowedBooks;
    }

    // borrow and searching and return book
    public void borrowBook(
            LibraryItem item
    ) {
        this.borrowedItems.add(item);
    }

    public boolean searchingBook(
            LibraryItem item
    ) {
        return this.borrowedItems.contains(item);
    }

    public void returnBook(
            LibraryItem item
    ) {
        this.borrowedItems.remove(item);
    }
};