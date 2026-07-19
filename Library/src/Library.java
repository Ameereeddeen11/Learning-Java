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
    private ArrayList<Book> books;
    private Address address;

    // Library constructor
    public Library(
            String name,
            Address address
    ) {
        numberOfLibraries++;
        this.id = numberOfLibraries;
        this.name = name;
        this.address = address;
    }

    //Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Author> getAuthors() {
        return authors;
    }

    public void setAuthors(ArrayList<Author> authors) {
        this.authors = authors;
    }

    public ArrayList<Reader> getReaders() {
        return readers;
    }

    public void setReaders(ArrayList<Reader> readers) {
        this.readers = readers;
    }

    public void createNewReader(Reader reader) {
        readers.add(reader);
        System.out.println("User is created");
    }

    public boolean loginReader(String username, String password) {
        Reader searchingReader = new Reader(username, password);
        return this.readers.contains(searchingReader);
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
