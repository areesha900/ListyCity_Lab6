package com.example.listycity_lab6;
import java.util.Objects;

/**
 * This class represents a City with a name and province.
 */
public class City implements Comparable<City> {

    /** The name of the city. */
    private String city;

    /** The province the city belongs to. */
    private String province;

    /**
     * Constructor for City.
     * @param city The name of the city.
     * @param province The province of the city.
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     * @return The name of the city.
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Returns the province name.
     * @return The name of the province.
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city alphabetically by city name.
     * @param other The other object to compare to.
     * @return Negative if this city comes first, positive if second, 0 if equal.
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Checks equality based on city name and province.
     * @param o The object to compare to.
     * @return true if both city name and province are equal.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof City))
            return false;
        City other = (City) o;
        return this.city.equals(other.city) && this.province.equals(other.province);
    }

    /**
     * Returns a hash code based on city name and province.
     * @return The hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}