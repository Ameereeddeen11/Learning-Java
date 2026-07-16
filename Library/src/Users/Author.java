package Users;

import Information.Birthday;
import Information.Name;

import java.awt.print.Book;

public class Author {
    Name name;
    Birthday birthday;
    Book[] books;
    String aboutAuthor;

    Author(
            Name name,
            Birthday birthday,
            String aboutAuthor
    ) {
        this.name = name;
        this.birthday = birthday;
        this.aboutAuthor = aboutAuthor;
    }
}
