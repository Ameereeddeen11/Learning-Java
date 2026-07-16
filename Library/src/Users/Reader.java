package Users;

import Information.Birthday;
import Information.Name;

public class Reader {
    Name name;
    Birthday birthday;
    int borrowedBook;

    Reader(
            Name name,
            Birthday birthday,
            int borrowedBook
    ) {
        this.name = name;
        this.birthday = birthday;
        this.borrowedBook = borrowedBook;
    }
}
