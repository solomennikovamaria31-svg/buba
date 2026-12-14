package org.example;

import org.junit.jupiter.api.Test;
import WagonClass.FirstClass;
import WagonClass.SecondClass;
import WagonClass.ThirdClass;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TrainTest {

    @Test
    void totalPeopleAndBaggage() {
        Train t = new Train();
        t.addWag(new FirstClass(1, 10, 5));
        t.addWag(new SecondClass(2, 20, 10));
        assertEquals(30, t.totalPeople());
        assertEquals(15, t.totalBaggage());
    }

    @Test
    void sortByType() {
        Train t = new Train();
        t.addWag(new ThirdClass(1, 50, 10));
        t.addWag(new FirstClass(2, 10, 2));
        t.addWag(new SecondClass(3, 30, 5));
        t.sortByType();
        List<Wagon> wagons = t.getWagons();
        assertEquals(1, wagons.get(0).typeOfWag());
        assertEquals(2, wagons.get(1).typeOfWag());
        assertEquals(3, wagons.get(2).typeOfWag());
    }

    @Test
    void findByPassengers() {
        Train t = new Train();
        t.addWag(new FirstClass(1, 10, 1));
        t.addWag(new SecondClass(2, 25, 2));
        t.addWag(new ThirdClass(3, 45, 3));
        List<Wagon> found = t.findByPassengers(15, 30);
        assertEquals(1, found.size());
        assertEquals(2, found.get(0).typeOfWag());
    }

    @Test
    void findByPassengers_emptyResult() {
        Train t = new Train();
        t.addWag(new FirstClass(1, 10, 1));
        List<Wagon> found = t.findByPassengers(100, 200);
        assertTrue(found.isEmpty());
    }

    @Test
    void addWag_nullIgnored() {
        Train t = new Train();
        t.addWag(null);
        assertEquals(0, t.getWagons().size());
    }

    @Test
    void wagonGetters() {
        FirstClass w = new FirstClass(7, 15, 4);
        assertEquals(7, w.getNumOfVan());
        assertEquals(15, w.getPassengers());
        assertEquals(4, w.getBaggage());
    }

    @Test
    void typeOfWagForAllClasses() {
        assertEquals(1, new FirstClass(1, 1, 1).typeOfWag());
        assertEquals(2, new SecondClass(1, 1, 1).typeOfWag());
        assertEquals(3, new ThirdClass(1, 1, 1).typeOfWag());
    }

    @Test
    void factoryMethod() {
        WagonCreator c = new WagonClass.SecondClassCreator();
        Wagon w = c.createWagon(5);
        assertInstanceOf(SecondClass.class, w);
        assertEquals(2, w.typeOfWag());
    }

    @Test
    void staticCreateMethods() {
        assertInstanceOf(FirstClass.class, FirstClass.create(1));
        assertInstanceOf(SecondClass.class, SecondClass.create(2));
        assertInstanceOf(ThirdClass.class, ThirdClass.create(3));
    }

    @Test
    void randNumOfPeople_inRange() {
        for (int i = 0; i < 100; i++) {
            int p = SameGenerations.randNumOfPeople(40);
            assertTrue(p >= 20 && p <= 40, "ожидалось 20..40, получено " + p);
        }
    }

    @Test
    void randBaggage_nonNegativeAndBounded() {
        for (int i = 0; i < 100; i++) {
            int b = SameGenerations.randBaggage(10);
            assertTrue(b >= 0 && b <= 30, "ожидалось 0..30, получено " + b);
        }
    }

    @Test
    void randBaggage_zeroPassengers() {
        assertEquals(0, SameGenerations.randBaggage(0));
    }
}