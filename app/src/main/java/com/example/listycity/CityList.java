package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects.
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     * Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks if the given city already exists
     * @param city
     *      City to be checked
     * @return true of false depending on if the city exists
     */
    public boolean hasCity(City city) {
        return this.cities.contains(city);
    }

    /**
     * Removes a city if it exists in this list.
     * @throws IllegalArgumentException if does not exist
     * @param city
     *      City to be removed
     */
    public void delete(City city){
        if (!this.cities.contains(city)) {
            throw  new IllegalArgumentException();
        }
        this.cities.remove(city);
    }

    /**
     * Gets the size of the city list
     * @return the number of cities in this collection
     */
    public int countCities() {
        return this.cities.size();
    }
}
