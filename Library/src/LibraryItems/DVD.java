package LibraryItems;

import Services.Borrowable;
import Services.Searchable;
import Users.Reader;

import java.time.LocalDate;

public class DVD extends LibraryItem implements Borrowable, Searchable {
    // DVD constructor
    public DVD(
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
        return daysOverdue * 3;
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
