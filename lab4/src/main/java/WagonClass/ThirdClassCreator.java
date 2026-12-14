package WagonClass;

import org.example.Wagon;
import org.example.WagonCreator;

public class ThirdClassCreator extends WagonCreator {
    @Override
    public Wagon createWagon(int numOfVan) {
        return ThirdClass.create(numOfVan);
    }
}