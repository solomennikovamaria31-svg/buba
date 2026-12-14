package WagonClass;

import org.example.Wagon;
import org.example.WagonCreator;

public class SecondClassCreator extends WagonCreator {
    @Override
    public Wagon createWagon(int numOfVan) {
        return SecondClass.create(numOfVan);
    }
}