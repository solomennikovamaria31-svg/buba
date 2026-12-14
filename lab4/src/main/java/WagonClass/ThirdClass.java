package WagonClass;

import org.example.SameGenerations;
import org.example.Wagon;

public class ThirdClass extends Wagon {
    private static final int MAX_SEATS = 54;

    public ThirdClass(int numOfVan, int passengers, int baggage) {
        super(numOfVan, passengers, baggage);
    }

    @Override
    public int typeOfWag() { return 3; }

    public static ThirdClass create(int numOfVan) {
        int people = SameGenerations.randNumOfPeople(MAX_SEATS);
        int bag = SameGenerations.randBaggage(people);
        return new ThirdClass(numOfVan, people, bag);
    }
}