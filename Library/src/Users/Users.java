package Users;

import Information.Address;
import Information.Name;

import java.time.LocalDate;

public abstract class Users {
    // Declaration
    static int numberOfUsers = 0;
    protected int id;
    protected String username;
    protected Name name;
    protected LocalDate birthday;
    protected String password;
    protected Address address;

    public Users(
            String username,
            String password
    ) {
        numberOfUsers++;
        this.id = numberOfUsers;
        this.username = username;
        this.password = password;
    };

    // Getter and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
