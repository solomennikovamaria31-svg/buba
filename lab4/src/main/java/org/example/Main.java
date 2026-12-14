package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Path;
import java.util.List;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Запуск приложения");

        Path dataPath = Path.of(args.length > 0 ? args[0] : "src/main/resources/data.txt");
        Train train = FileDataReader.readTrain(dataPath);

        logger.info("Всего пассажиров: {}", train.totalPeople());
        logger.info("Всего багажа: {}", train.totalBaggage());

        train.sortByType();
        logger.info("Отсортировано по уровню комфортности");
        train.print();

        List<Wagon> found = train.findByPassengers(10, 40);
        logger.info("Вагоны с пассажирами 10..40: {}", found);

        logger.info("Завершение приложения");
    }
}