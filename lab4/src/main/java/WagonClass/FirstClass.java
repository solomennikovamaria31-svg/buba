package WagonClass;

import org.example.SameGenerations;
import org.example.Wagon;

public class FirstClass extends Wagon {
    private static final int MAX_SEATS = 20;

    public FirstClass(int numOfVan, int passengers, int baggage) {
        super(numOfVan, passengers, baggage);
    }

    @Override
    public int typeOfWag() { return 1; }

    public static FirstClass create(int numOfVan) {
        int people = SameGenerations.randNumOfPeople(MAX_SEATS);
        int bag = SameGenerations.randBaggage(people);
        return new FirstClass(numOfVan, people, bag);
    }
}