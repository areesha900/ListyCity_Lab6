package com.example.listycity_lab6;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the CityList class.
 */
public class CityListTest {

    private CityList cityList;
    private City edmonton;

    /**
     * Runs before each test — sets up a fresh CityList with one city.
     */
    @BeforeEach
    void setUp() {
        edmonton = new City("Edmonton", "Alberta");
        cityList = new CityList();
        cityList.add(edmonton);
    }

    /**
     * Tests that a city is successfully added to the list.
     */
    @Test
    void testAdd() {
        assertEquals(1, cityList.getCities().size());
        City regina = new City("Regina", "Saskatchewan");
        cityList.add(regina);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(regina));
    }

    /**
     * Tests that adding a duplicate city throws an IllegalArgumentException.
     */
    @Test
    void testAddException() {
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(new City("Edmonton", "Alberta"));
        });
    }

    /**
     * Tests that getCities() returns cities sorted alphabetically.
     */
    @Test
    void testGetCities() {
        // Edmonton should be first
        assertEquals(0, edmonton.compareTo(cityList.getCities().get(0)));
        City charlottetown = new City("Charlottetown", "Prince Edward Island");
        cityList.add(charlottetown);
        assertEquals(0, charlottetown.compareTo(cityList.getCities().get(0)));
        assertEquals(0, edmonton.compareTo(cityList.getCities().get(1)));
    }

    /**
     * Tests that hasCity() returns true when the city exists in the list.
     */
    @Test
    void testHasCityTrue() {
        assertTrue(cityList.hasCity(new City("Edmonton", "Alberta")));
    }

    /**
     * Tests that hasCity() returns false when the city does not exist in the list.
     */
    @Test
    void testHasCityFalse() {
        assertFalse(cityList.hasCity(new City("Toronto", "Ontario")));
    }

    /**
     * Tests that hasCity() returns false when the list is empty.
     */
    @Test
    void testHasCityEmptyList() {
        CityList empty = new CityList();
        assertFalse(empty.hasCity(new City("Edmonton", "Alberta")));
    }

    /**
     * Tests that delete() successfully removes a city from the list.
     */
    @Test
    void testDelete() {
        cityList.delete(new City("Edmonton", "Alberta"));
        assertFalse(cityList.hasCity(new City("Edmonton", "Alberta")));
    }

    /**
     * Tests that delete() throws an IllegalArgumentException when city is not found.
     */
    @Test
    void testDeleteException() {
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(new City("Vancouver", "BC"));
        });
    }

    /**
     * Tests that countCities() returns the correct number of cities in the list.
     */
    @Test
    void testCountCities() {
        assertEquals(1, cityList.countCities());
        cityList.add(new City("Calgary", "Alberta"));
        assertEquals(2, cityList.countCities());
    }

    /**
     * Tests that countCities() returns 0 for an empty list.
     */
    @Test
    void testCountCitiesEmpty() {
        CityList empty = new CityList();
        assertEquals(0, empty.countCities());
    }
}