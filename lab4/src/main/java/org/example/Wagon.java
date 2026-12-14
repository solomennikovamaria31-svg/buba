package org.example;

public abstract class Wagon {
    protected int numOfVan;
    protected int passengers;
    protected int baggage;

    public Wagon(int numOfVan, int passengers, int baggage) {
        this.numOfVan = numOfVan;
        this.passengers = passengers;
        this.baggage = baggage;
    }

    public abstract int typeOfWag();

    public int getNumOfVan() { return numOfVan; }
    public int getPassengers() { return passengers; }
    public int getBaggage() { return baggage; }
}