package com.example.listycity;

public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * Constructor for a city
     * @param city
     *      City's name
     * @param province
     *      City's province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the name of this city
     * @return the city's name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Gets the city's province
     * @return the city's province
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares two city objects lexicographically.
     * @param o the object to be compared.
     */
    @Override
    public int compareTo(City o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

    /**
     * Implements the equals operator for this type.
     * @param o
     *      Object to be compared with this city.
     * @return whether the given city is the same as this instance.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        City c = (City) o;
        return c.city.equals(this.city) && c.province.equals(this.province);
    }
}
