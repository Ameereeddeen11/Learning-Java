package LibraryItems;

import Users.Author;

import java.time.LocalDate;

public abstract class LibraryItem {
    // Declaration
    static int totalItemsCount = 0;
    protected int id;
    protected int idLibrary;
    protected Author[] authors;
    protected String name;
    protected String aboutItem;
    protected LocalDate releaseDate;
    protected boolean isBorrowable;
    protected boolean isAvailable;

    // LibraryItem constructor
    public LibraryItem(
            int idLibrary,
            Author[] authors,
            boolean isBorrowable,
            String name,
            LocalDate releaseDate
    ) {
        this.id = ++totalItemsCount;
        this.idLibrary = idLibrary;
        this.authors = authors;
        this.isBorrowable = isBorrowable;
        this.name = name;
        this.releaseDate = releaseDate;
        this.isAvailable = true;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdLibrary() {
        return idLibrary;
    }

    public void setIdLibrary(int idLibrary) {
        this.idLibrary = idLibrary;
    }

    public Author[] getAuthors() {
        return authors;
    }

    public void setAuthors(Author[] authors) {
        this.authors = authors;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAboutItem() {
        return aboutItem;
    }

    public void setAboutItem(String aboutItem) {
        this.aboutItem = aboutItem;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public boolean isBorrowable() {
        return isBorrowable;
    }

    public void setBorrowable(boolean borrowable) {
        isBorrowable = borrowable;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Abstract and overridden method
    abstract int calculateLateFee(int daysOverdue);

    @Override
    public String toString() {
        return this.id + " "
                + this.name + " "
                + this.isBorrowable + " "
                + this.isAvailable + " "
                + this.releaseDate;
    }
}