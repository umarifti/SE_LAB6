package com.example.listcity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {

    /**
     * The name of the city
     */
    private String city;

    /**
     * The name of the province
     */
    private String province;

    /**
     * Constructs a City object with a city name and province name
     * @param city
     *      The name of the city
     * @param province
     *      The name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name
     * @return
     *      The name of the city
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Gets the province name
     * @return
     *      The name of the province
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Checks if two City objects are equal based on city and province names
     * @param o
     *      The object to compare with
     * @return
     *      True if the cities are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city = (City) o;
        return this.city.equals(city.getCityName()) && this.province.equals(city.getProvinceName());
    }

    /**
     * Returns the hash code for the City object
     * @return
     *      The hash code based on city and province names
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(city, province);
    }

    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }
}
