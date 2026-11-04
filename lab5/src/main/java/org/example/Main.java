package org.example;

import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);

        System.out.println("Введите название города: ");
        String nameCity = sr.nextLine();
        City city = new City(nameCity);

        System.out.println("Сколько улиц: ");
        int streetCount = Integer.parseInt(sr.nextLine());

        for (int i = 1; i <= streetCount; i++) {
            System.out.println("\nУлица " + i + ":");
            System.out.println("Введите название улицы: ");
            String nameStreet = sr.nextLine();
            System.out.println("Введите район улицы: ");
            String nameDis = sr.nextLine();
            System.out.println("Введите длину улицы: ");
            double length = Double.parseDouble(sr.nextLine());

            City.Street street = city.addStreet(nameStreet, nameDis, length);

            System.out.println("Сколько зданий на улице: ");
            int buildingCount = Integer.parseInt(sr.nextLine());
            for (int j = 1; j <= buildingCount; j++) {
                System.out.println("Введите название здания " + j + ":");
                String buildingName = sr.nextLine();
                street.addBuilding(buildingName);
            }
        }

        System.out.println("Сколько проспектов: ");
        int avenueCount = Integer.parseInt(sr.nextLine());

        for (int i = 1; i <= avenueCount; i++) {
            System.out.println("\nПроспект " + i + ":");
            System.out.println("Введите название проспекта: ");
            String avenueName = sr.nextLine();
            System.out.println("Введите район проспекта: ");
            String avenueDistrict = sr.nextLine();
            System.out.println("Введите длину проспекта: ");
            double avenueLength = Double.parseDouble(sr.nextLine());

            city.addAvenue(avenueName, avenueDistrict, avenueLength);
        }

        System.out.println("Сколько площадей добавить: ");
        int squareCount = Integer.parseInt(sr.nextLine());

        for (int i = 1; i <= squareCount; i++) {
            System.out.println("\nПлощадь " + i + ":");
            System.out.println("Введите название площади: ");
            String squareName = sr.nextLine();
            System.out.println("Введите район площади: ");
            String squareDistrict = sr.nextLine();
            System.out.println("Введите размер площади: ");
            double squareSize = Double.parseDouble(sr.nextLine());

            city.addSquare(squareName, squareDistrict, squareSize);
        }

        city.streets.sort(new Comparator<City.Street>() {
            public int compare(City.Street a, City.Street b) {
                return a.getName().compareTo(b.getName());
            }
        });

        city.squares.sort(new Comparator<City.Square>() {
            public int compare(City.Square a, City.Square b) {
                return a.getName().compareTo(b.getName());
            }
        });

        city.avenues.sort(new Comparator<City.Avenue>() {
            public int compare(City.Avenue a, City.Avenue b) {
                return a.getName().compareTo(b.getName());
            }
        });

        System.out.println("Результат");
        city.showAll();

        sr.close();
    }
}