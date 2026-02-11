package com.example.listycity;

/**
 * This is a class that defines a City with a city name and a province name.
 */
public class City implements Comparable<City> {

    /** The city name */
    private String city;

    /** The province name */
    private String province;

    /**
     * Create a City object.
     *
     * @param city The city name
     * @param province The province name
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Get the city name.
     *
     * @return The city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Get the province name.
     *
     * @return The province name
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compare this City with another City by city name (alphabetical order).
     *
     * @param other The other City to compare to
     * @return negative if this city name comes first, 0 if equal, positive otherwise
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }
}
