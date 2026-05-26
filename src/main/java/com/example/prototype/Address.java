package com.example.prototype;

import java.util.Objects;

public class Address implements Prototype<Address> {

    private String street;
    private String city;
    private String country;

    public Address(String street, String city, String country) {
        this.street = street;
        this.city = city;
        this.country = country;
    }

    public String getStreet()   { return street; }
    public String getCity()     { return city; }
    public String getCountry()  { return country; }

    public void setStreet(String street)   { this.street = street; }
    public void setCity(String city)       { this.city = city; }
    public void setCountry(String country) { this.country = country; }

    @Override
    public Address cloneDeep() {
        return new Address(street, city, country);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Address)) return false;
        Address a = (Address) o;
        return Objects.equals(street, a.street)
                && Objects.equals(city, a.city)
                && Objects.equals(country, a.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(street, city, country);
    }

    @Override
    public String toString() {
        return street + ", " + city + " - " + country;
    }
}
