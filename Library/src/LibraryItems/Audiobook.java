package LibraryItems;

import Users.Reader;
import Services.Borrowable;
import Services.Searchable;

import java.time.LocalDate;

public class Audiobook extends LibraryItem implements Borrowable, Searchable {
    // Audiobook constructor
    public Audiobook(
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
        return daysOverdue * 4;
    }

    // This are from interface Borrowable
    @Override
    public boolean borrowItem(Reader reader) {
        if (isAvailable) {
            setAvailable(false);
            return true;
        }
        return false;
    }

    @Override
    public boolean returnItem(Reader reader) {
        if (!isAvailable) {
            setAvailable(true);
            return true;
        }
        return false;
    }

    @Override
    public int getMaxLoanDays() {
        return 14;
    }

    // This is from interface Searchable
    @Override
    public boolean matchesKeyword(String keyword) {
        return this.name.toLowerCase().contains(keyword.toLowerCase());
    }
}
