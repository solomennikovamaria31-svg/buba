package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class FileDataReader {
    private static final Logger logger = LogManager.getLogger(FileDataReader.class);

    private FileDataReader() {}

    public static Train readTrain(Path path) {
        Train train = new Train();
        try {
            List<String> lines = Files.readAllLines(path);
            int lineNo = 0;
            for (String raw : lines) {
                lineNo++;
                String line = raw.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    logger.debug("Строка {} пропущена (пустая/комментарий)", lineNo);
                    continue;
                }
                parseLine(train, line, lineNo);
            }
            logger.info("Файл {} успешно прочитан, вагонов: {}", path, train.getWagons().size());
        } catch (IOException e) {
            logger.error("Ошибка чтения файла {}: {}", path, e.getMessage());
        }
        return train;
    }

    private static void parseLine(Train train, String line, int lineNo) {
        String[] parts = line.split("\\s+");
        if (parts.length != 3) {
            logger.warn("Строка {} некорректна (ожидалось 3 поля): '{}' — пропущена",
                    lineNo, line);
            return;
        }
        try {
            int numOfVan = Integer.parseInt(parts[0]);
            int type = Integer.parseInt(parts[1]);
            int count = Integer.parseInt(parts[2]);

            if (count <= 0) {
                logger.warn("Строка {}: количество {} <= 0 — пропущена", lineNo, count);
                return;
            }

            for (int i = 0; i < count; i++) {
                WagonCreator creator = resolveCreator(type);
                if (creator == null) {
                    logger.warn("Строка {}: неизвестный тип {} — пропущена", lineNo, type);
                    return;
                }
                train.addWag(creator.createWagon(numOfVan + i));
            }
        } catch (NumberFormatException e) {
            logger.warn("Строка {}: нечисловые данные '{}' — пропущена", lineNo, line);
        }
    }

    private static WagonCreator resolveCreator(int type) {
        return switch (type) {
            case 1 -> new WagonClass.FirstClassCreator();
            case 2 -> new WagonClass.SecondClassCreator();
            case 3 -> new WagonClass.ThirdClassCreator();
            default -> null;
        };
    }
}