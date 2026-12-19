package org.example;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    private static final double max_allowed = 1e300;
    private static final double min_allowed = -1e300;
    private static final int line_offset = 2;
    private static final int expected_parts = 2;

    public static void main(String[] args) {
        String filePath = (args.length > 0) ? args[0] : null;

        try {
            List<NumberRecord> records = readFile(filePath);
            double[] values = parseAll(records);

            double sum = 0.0;
            for (double v : values) {
                sum += v;
            }
            double avg = sum / values.length;

            logger.info("Успешно прочитано чисел: " + values.length);
            logger.info(String.format(Locale.US, "Сумма   = %.6g", sum));
            logger.info(String.format(Locale.US, "Среднее = %.6g", avg));

        } catch (FileNotFoundException e) {
            logger.log(Level.SEVERE, "Файл не найден: " + e.getMessage(), e);
        } catch (InvalidDataException e) {
            logger.log(Level.WARNING, "Ошибка в данных: " + e.getMessage(), e);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Ошибка ввода-вывода: " + e.getMessage(), e);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Непредвиденная ошибка: " + e.getMessage(), e);
        } catch (OutOfMemoryError e) {
            logger.log(Level.SEVERE, "Нехватка памяти при чтении файла", e);
        }
    }

    static List<NumberRecord> readFile(String path)
            throws IOException, InvalidDataException {

        List<NumberRecord> records = new ArrayList<>();

        try (BufferedReader br = openReader(path)) {
            String firstLine = br.readLine();
            if (firstLine == null) {
                throw new InvalidDataException("Файл пуст, ожидалось число N", 1, "");
            }
            firstLine = firstLine.trim();

            int n;
            try {
                n = Integer.parseInt(firstLine);
            } catch (NumberFormatException ex) {
                throw new InvalidDataException(
                        "Первая строка должна содержать количество чисел N", 1, firstLine);
            }
            if (n <= 0) {
                throw new InvalidDataException("N должно быть > 0", 1, firstLine);
            }

            logger.fine("Ожидается записей: " + n);

            for (int i = line_offset; i <= n + line_offset - 1; i++) {
                String line = br.readLine();
                if (line == null) {
                    throw new InvalidDataException(
                            "Ожидалось " + n + " записей, но файл закончился на строке " + i,
                            i, "");
                }
                line = line.trim();
                if (line.isEmpty()) {
                    throw new InvalidDataException("Пустая строка", i, line);
                }

                String[] parts = line.split("\\s+");
                if (parts.length != expected_parts) {
                    throw new InvalidDataException(
                            "Ожидается формат: <число> <локаль>", i, line);
                }

                String rawNumber = parts[0];
                Locale locale = parseLocale(parts[1], i, line);
                records.add(new NumberRecord(rawNumber, locale));
            }

            String extra = br.readLine();
            if (extra != null && !extra.trim().isEmpty()) {
                throw new InvalidDataException(
                        "Лишние данные после " + n + " записей", n + line_offset, extra);
            }
        }
        return records;
    }

    static BufferedReader openReader(String path) throws IOException  {
        if (path != null) {
            File file = new File(path);
            if (!file.exists()) {
                throw new FileNotFoundException(path);
            }
            return new BufferedReader(new FileReader(file, StandardCharsets.UTF_8));
        }

        InputStream is = Main.class.getResourceAsStream("/numbers.txt");
        if (is == null) {
            throw new FileNotFoundException("Ресурс /numbers.txt не найден в classpath");
        }
        return new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
    }

    static Locale parseLocale(String locStr, int lineNum, String rawLine)
            throws InvalidDataException {
        String[] parts = locStr.split("_");
        if (parts.length == 0 || parts.length > 3) {
            throw new InvalidDataException("Некорректная локаль: " + locStr, lineNum, rawLine);
        }
        if (parts.length == 1) {
            return new Locale(parts[0]);
        }
        if (parts.length == 2) {
            return new Locale(parts[0], parts[1]);
        }
        return new Locale(parts[0], parts[1], parts[2]);
    }

    static double[] parseAll(List<NumberRecord> records)
            throws InvalidDataException {

        double[] result = new double[records.size()];

        for (int i = 0; i < records.size(); i++) {
            NumberRecord rec = records.get(i);
            int lineNum = i + line_offset;
            String raw = rec.rawNumber();
            Locale loc = rec.locale();

            NumberFormat nf = NumberFormat.getInstance(loc);
            nf.setGroupingUsed(false);

            ParsePosition pp = new ParsePosition(0);
            Number parsed = nf.parse(raw, pp);

            if (parsed == null || pp.getIndex() == 0) {
                throw new InvalidDataException(
                        "Не является числом для локали " + loc, lineNum, raw);
            }
            if (pp.getIndex() != raw.length()) {
                throw new InvalidDataException(
                        "Мусор после числа для локали " + loc, lineNum, raw);
            }

            double value = parsed.doubleValue();

            if (Double.isNaN(value)) {
                throw new InvalidDataException("Результат — NaN", lineNum, raw);
            }
            if (Double.isInfinite(value)) {
                throw new InvalidDataException(
                        "Число выходит за пределы допустимых значений (бесконечность)",
                        lineNum, raw);
            }
            if (value > max_allowed || value < min_allowed) {
                throw new InvalidDataException(
                        "Число выходит за допустимые пределы ["
                                + min_allowed + "; " + max_allowed + "]",
                        lineNum, raw);
            }
            result[i] = value;
            logger.fine("Разобрано: " + raw + " -> " + value);
        }
        return result;
    }
}