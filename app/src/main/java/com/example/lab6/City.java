package com.example.lab6;


/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    private String city;
    private String province;

    /**
     * This is a constructor that creates a city object
     * @param city
     *      This is the name of the city
     * @param province
     *      This is the name of the province
     */
    public City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * This gets the name of the city
     * @return
     *      Return the city name
     */
    public String getCityName(){
        return this.city;
    }

    /**
     * This gets the name of the province
     * @return
     *      Return the province name
     */
    public String getProvinceName(){
        return this.province;
    }

    /**
     * This compares city names alphabetically
     * @param o
     *      This is another city object
     * @return
     *      Return comparison result
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * This checks if two city objects are equal
     * @param obj
     *      This is another object to compare
     * @return
     *      Return true if both city and province are equal
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof City)) {
            return false;
        }
        City cityObj = (City) obj;
        return this.city.equals(cityObj.city) && this.province.equals(cityObj.province);
    }

    /**
     * This returns a hash code for the city
     * @return
     *      Return hash code
     */
    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}
