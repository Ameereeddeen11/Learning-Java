package LibraryItems;

import java.time.LocalDate;

public class Book {
    // Declaration
    static int numberOfBooks = 0;
    private int id;
    private int idLibrary;
    private int[] idAuthors;
    private String name;
    private String aboutBook;
    private LocalDate releaseDate;
    private boolean isAvailable;

    // Book constructor
    public Book(
            int idLibrary,
            int[] idAuthors,
            String name,
            LocalDate releaseDate
    ) {
        numberOfBooks++;
        this.id = numberOfBooks;
        this.idLibrary = idLibrary;
        this.idAuthors = idAuthors;
        this.name = name;
        this.releaseDate = releaseDate;
        this.isAvailable = true;
    }

    //Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdLibrary() {
        return idLibrary;
    }

    public void setIdLibrary(int idLabrary) {
        this.idLibrary = idLabrary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int[] getIdAuthors() {
        return idAuthors;
    }

    public void setIdAuthors(int[] idAuthors) {
        this.idAuthors = idAuthors;
    }

    public String getAboutBook() {
        return aboutBook;
    }

    public void setAboutBook(String aboutBook) {
        this.aboutBook = aboutBook;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
