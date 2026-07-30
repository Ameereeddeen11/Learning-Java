package Services;

import Users.Reader;

public interface Borrowable {
    boolean borrowItem(Reader reader);
    boolean returnItem(Reader reader);
    boolean isAvailable();
    int getMaxLoanDays();
}
