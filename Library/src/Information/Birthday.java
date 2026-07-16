package Information;

public class Birthday {
    int dayOfBirth;
    int monthOfBirth;
    int yearOfBirth;

    Birthday(
            int dayOfBirth,
            int monthOfBirth,
            int yearOfBirth
    ) {
        this.dayOfBirth = dayOfBirth;
        this.monthOfBirth = monthOfBirth;
        this.yearOfBirth = yearOfBirth;
    }

    Birthday(
            int yearOfBirth
    ) {
        this.yearOfBirth = yearOfBirth;
    }
}
