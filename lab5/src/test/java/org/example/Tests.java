package org.example;

import org.junit.Before;
import org.junit.Test;
import java.util.Comparator;

import static org.junit.Assert.*;

public class Tests {

    private City city;

    @Before
    public void setUp() {
        city = new City("Минск");
    }

    @Test
    public void testAddStreet() {
        City.Street street = city.addStreet("Ленина", "Центральный", 1200.0);
        street.addBuilding("Дом 1");
        street.addBuilding("Дом 3");
        assertEquals(1, city.getStreets().size());
        assertEquals("Ленина", street.getName());
        String info = street.information();
        assertTrue(info.contains("зданий: 2"));
        assertTrue(info.contains("Дом 1"));
    }

    @Test
    public void testAddAvenue() {
        city.addAvenue("Независимости", "Советский", 5400.0);
        assertEquals(1, city.getAvenues().size());
        assertEquals(5400.0, city.getAvenues().get(0).getLength(), 0.001);
        assertEquals("Проспект Независимости, район Советский, длина: 5400.0",
                city.getAvenues().get(0).information());
    }

    @Test
    public void testAddSquare() {
        city.addSquare("Победы", "Центральный", 300.0);
        assertEquals(1, city.getSquares().size());
        assertEquals(300.0, city.getSquares().get(0).getSquare(), 0.001);
        assertEquals("Площадь Победы, район Центральный, площадь: 300.0",
                city.getSquares().get(0).information());
    }

    @Test
    public void testSortingWithAnonymousClass() {
        city.addStreet("Январская", "Район 1", 100.0);
        city.addStreet("Апрельская", "Район 2", 200.0);
        city.addStreet("Майская", "Район 3", 300.0);
        city.getStreets().sort(new Comparator<City.Street>() {
            @Override
            public int compare(City.Street a, City.Street b) {
                return a.getName().compareTo(b.getName());
            }
        });
    }
}