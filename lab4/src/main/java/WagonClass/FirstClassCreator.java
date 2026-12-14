package WagonClass;

import org.example.Wagon;
import org.example.WagonCreator;

public class FirstClassCreator extends WagonCreator {
    @Override
    public Wagon createWagon(int numOfVan) {
        return FirstClass.create(numOfVan);
    }
}