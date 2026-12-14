package org.example;

public class SameGenerations {
    public static int randNumOfPeople(int maxSeats) {
        int min = maxSeats / 2;
        int range = maxSeats - min + 1;
        return (int) (Math.random() * range + min);
    }

    public static int randBaggage(int passengers) {
        int sum = 0;
        for (int i = 0; i < passengers; i++) {
            sum += (int) (Math.random() * 3);
        }
        return sum;
    }
}