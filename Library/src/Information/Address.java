package Information;

public class Address {
    private String street;
    private int suitNumber;
    private String city;
    private String state;
    private int postalCode;
    private String country;

    public Address(
            String city,
            String state,
            String country
    ) {
        this.city = city;
        this.state = state;
        this.country = country;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public int getSuitNumber() {
        return suitNumber;
    }

    public void setSuitNumber(int suitNumber) {
        this.suitNumber = suitNumber;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public int getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(int postalCode) {
        this.postalCode = postalCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
