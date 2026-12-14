package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Train {
    private static final Logger logger = LogManager.getLogger(Train.class);

    private final List<Wagon> wagons = new ArrayList<>();

    public void addWag(Wagon w) {
        if (w == null) {
            logger.error("Попытка добавить null-вагон — проигнорировано");
            return;
        }
        wagons.add(w);
        logger.info("Добавлен вагон: {}", w);
    }

    public int totalBaggage() {
        int sum = wagons.stream().mapToInt(Wagon::getBaggage).sum();
        logger.debug("Общий багаж = {}", sum);
        return sum;
    }

    public int totalPeople() {
        int sum = wagons.stream().mapToInt(Wagon::getPassengers).sum();
        logger.debug("Общее число пассажиров = {}", sum);
        return sum;
    }

    public void sortByType() {
        logger.info("Сортировка вагонов по уровню комфортности");
        wagons.sort(Comparator.comparingInt(Wagon::typeOfWag));
    }

    public List<Wagon> findByPassengers(int min, int max) {
        logger.info("Поиск вагонов с пассажирами в диапазоне [{}, {}]", min, max);
        List<Wagon> result = new ArrayList<>();
        for (Wagon w : wagons) {
            if (w.getPassengers() >= min && w.getPassengers() <= max) {
                result.add(w);
            }
        }
        logger.debug("Найдено вагонов: {}", result.size());
        return result;
    }

    public List<Wagon> getWagons() {
        return wagons;
    }

    public void print() {
        logger.info("Печать поезда ({} вагонов)", wagons.size());
        System.out.println("Поезд:");
        wagons.forEach(System.out::println);
    }
}