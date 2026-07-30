package LibraryItems;

import Information.Address;
import Users.Author;
import Users.Reader;

import java.util.ArrayList;

public class Library {
    // Declaration
    static int numberOfLibraries;
    private int id;
    private String name;
    private ArrayList<Author> authors;
    private ArrayList<Reader> readers;
    private ArrayList<LibraryItem> items;
    private Address address;

    // LibraryItems.Library constructor
    public Library(
            String name,
            Address address
    ) {
        numberOfLibraries++;
        this.id = numberOfLibraries;
        this.name = name;
        this.address = address;

        this.readers = new ArrayList<Reader>();
        this.items = new ArrayList<LibraryItem>();
        this.authors = new ArrayList<Author>();
    }

    //Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(
            int id
    ) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(
            String name
    ) {
        this.name = name;
    }

    public ArrayList<Author> getAuthors() {
        return authors;
    }

    public void setAuthors(
            ArrayList<Author> authors
    ) {
        this.authors = authors;
    }

    public ArrayList<Reader> getReaders() {
        return readers;
    }

    public void setReaders(
            ArrayList<Reader> readers
    ) {
        this.readers = readers;
    }

    public ArrayList<LibraryItem> getBooks() {
        return items;
    }

    public void setBooks(
            ArrayList<LibraryItem> books
    ) {
        this.items = books;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(
            Address address
    ) {
        this.address = address;
    }

    // Reader Auth
    public void createNewReader(
            Reader reader
    ) {
        readers.add(reader);
        System.out.println("User is created");
    }

    public Reader loginReader(
            String username,
            String password
    ) {
        for (Reader reader : this.readers) {
            if (
                    (reader.getUsername().equals(username)) &&
                    (reader.getPassword().equals(password))
            ) {
                return reader;
            }
        }
        return null;
    }

    // printing Books and Authors in Library
    public void printBooks() {
        System.out.println("--------------------------------------------");
        for (LibraryItem item : items) {
            System.out.println(item.getId() + ". " + item.getName());
        }
        System.out.println("--------------------------------------------");
    }

    // Borrowing and returning book
    public boolean borrowBook(
            int bookID,
            Reader reader
    ) {
        for (LibraryItem item : this.items) {
            if (item.getId() == bookID) {
                if (item.isAvailable()) {
                    item.setAvailable(false);
                    reader.borrowBook(item);

                    // Message for user
                    System.out.println("Book " + item.getName() + " was borrowed successfully reader: " + reader.getUsername());
                    return true;
                } else {
                    System.out.println("I am sorry book " + item.getName() + " is already borrowed.");
                    return false;
                }
            }
        }
        System.out.println("Book with ID: " + bookID + " wasn't found.");
        return false;
    }

    public boolean returnBook(
             int bookID,
             Reader reader
    ) {
        for (LibraryItem item : this.items) {
            if (item.getId() == bookID) {
                if (!reader.searchingBook(item)) {
                    System.out.println("User " + reader.getUsername() + " didn't borrow book " + item.getName());
                    return false;
                }

                item.setAvailable(true);
                reader.returnBook(item);
                System.out.println("Book " + item.getName() + " was returned successfully from reader: " + reader.getUsername());
                return true;
            }
        }
        System.out.println("Book with ID: " + bookID + " wasn't found.");
        return false;
    }

    // add book
    public void addBook(
            Book book
    ) {
        this.items.add(book);
        System.out.println("New book " + book.getName() + "was added to the Library");
    }
}