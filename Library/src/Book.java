import Users.Author;

public class Book {
    int id;
    String name;
    int releaseDate;
    Author author;

    Book(
            int id,
            String name,
            int releaseDate,
            Author author
    ) {
        this.id = id;
        this.name = name;
        this.releaseDate = releaseDate;
        this.author = author;
    }
}
