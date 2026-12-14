package WagonClass;

import org.example.SameGenerations;
import org.example.Wagon;

public class SecondClass extends Wagon {
    private static final int MAX_SEATS = 40;

    public SecondClass(int numOfVan, int passengers, int baggage) {
        super(numOfVan, passengers, baggage);
    }

    @Override
    public int typeOfWag() { return 2; }

    public static SecondClass create(int numOfVan) {
        int people = SameGenerations.randNumOfPeople(MAX_SEATS);
        int bag = SameGenerations.randBaggage(people);
        return new SecondClass(numOfVan, people, bag);
    }
}