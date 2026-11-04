package org.example;

import java.util.ArrayList;
import java.util.List;

public class City {
    private final String name;
    final List<Street> streets = new ArrayList<>();
    final List<Avenue> avenues = new ArrayList<>();
    final List<Square> squares = new ArrayList<>();

    public City(String name){
        this.name = name;
    }

    public static class Street{

      private final String name;
        private final String district;
        private final List<String> nameBuild = new ArrayList<>();
        private final double length;

        public Street(String name, String district, double length){
            this.name = name;
            this.district = district;
            this.length = length;
        }

        public List<String> getBuildings() { return nameBuild; }
        public void addBuilding(String b) { nameBuild.add(b); }
        public String getName()   { return name; }

        public String information() {
            return "Улица " + name + ", район " + district
                    + ", зданий: " + nameBuild.size() + " " + nameBuild
                    + ", длина: " + length;
        }
    }

    public static class Avenue{
        private final String name;
        private final String district;
        private final double length;

        public Avenue(String name, String district, double length){
            this.district = district;
            this.name = name;
            this.length = length;
        }

        public String getName() {
            return name;
        }
        public double getLength() {
            return length;
        }
        public String information() {
            return "Проспект " + name + ", район " + district
                    + ", длина: " + length;
        }
    }

    public static class Square{
        private final String name;
        private final String district;
        private final double square;

        public Square(String name, String district, double square){
            this.district = district;
            this.name = name;
            this.square = square;
        }

        public String getName() {
            return name;
        }
        public double getSquare() {
            return square;
        }
        public String information() {
            return "Площадь " + name + ", район " + district
                    + ", площадь: " + square;
        }
    }

    public Street addStreet(String n, String d, double l) {
        Street st = new Street(n, d, l);streets.add(st);return st;
    }
    public void addAvenue(String n, String d, double l) {
        Avenue a = new Avenue(n, d, l); avenues.add(a);
    }
    public void addSquare(String n, String d, double s) {
        Square sq = new Square(n, d, s); squares.add(sq);
    }

    public void showAll() {
        System.out.println("Город: " + name);
        streets.forEach(s -> System.out.println("  " + s.information()));
        avenues.forEach(a -> System.out.println("  " + a.information()));
        squares.forEach(sq -> System.out.println("  " + sq.information()));
    }

    public String getName() { return name; }
    public List<Street> getStreets() { return streets; }
    public List<Avenue> getAvenues() { return avenues; }
    public List<Square> getSquares() { return squares; }
}
