package LibraryItems;

import java.time.LocalDate;

public class Magazine extends LibraryItem{
    // Magazine constructor
    public Magazine(
            int idLibrary,
            int[] idAuthors,
            boolean isBorrowable,
            String name,
            LocalDate releaseDate
    ) {
        super(
                idLibrary,
                idAuthors,
                isBorrowable,
                name,
                releaseDate
        );
    }

    @Override
     int calculateLateFee(int daysOverdue) {
        return daysOverdue * 5;
    }
}
