package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class Tests {

    @Test
    void parseLocale_languageOnly() throws Exception {
        Locale loc = Main.parseLocale("ru", 2, "1 ru");
        assertEquals("ru", loc.getLanguage());
    }

    @Test
    void parseLocale_languageAndCountry() throws Exception {
        Locale loc = Main.parseLocale("ru_RU", 2, "1 ru_RU");
        assertEquals("ru", loc.getLanguage());
        assertEquals("RU", loc.getCountry());
    }

    @Test
    void parseLocale_languageCountryVariant() throws Exception {
        Locale loc = Main.parseLocale("ru_RU_POSIX", 2, "1 ru_RU_POSIX");
        assertEquals("ru", loc.getLanguage());
        assertEquals("RU", loc.getCountry());
        assertEquals("POSIX", loc.getVariant());
    }

    @Test
    void parseLocale_tooManyParts_throws() {
        assertThrows(InvalidDataException.class,
                () -> Main.parseLocale("ru_RU_POSIX_EXTRA", 2, "1 ru_RU_POSIX_EXTRA"));
    }

    @Test
    void parseAll_notANumber_throws() {
        List<NumberRecord> records = List.of(
                new NumberRecord("abc", Locale.US)
        );
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> Main.parseAll(records));
        assertTrue(ex.getMessage().contains("Не является числом"));
    }

    @Test
    void parseAll_garbageAfterNumber_throws() {
        List<NumberRecord> records = List.of(
                new NumberRecord("12.5abc", Locale.US)
        );
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> Main.parseAll(records));
        assertTrue(ex.getMessage().contains("Мусор после числа"));
    }

    @Test
    void parseAll_groupingDisabled_commaIsDecimalInUS_throws() {
        List<NumberRecord> records = List.of(
                new NumberRecord("1,234", Locale.US)
        );
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> Main.parseAll(records));
        assertTrue(ex.getMessage().contains("Мусор после числа"));
    }

    private Path writeTemp(Path dir, String name, String content) throws IOException {
        Path f = dir.resolve(name);
        Files.writeString(f, content, StandardCharsets.UTF_8);
        return f;
    }

    @Test
    void readFile_validFile_returnsRecords(@TempDir Path dir) throws Exception {
        Path f = writeTemp(dir, "ok.txt",
                "3\n" +
                        "1234.56 en_US\n" +
                        "1234,56 ru_RU\n" +
                        "-42.0 en_US\n");

        List<NumberRecord> records = Main.readFile(f.toString());

        assertEquals(3, records.size());
        assertEquals("1234.56", records.get(0).rawNumber());
        assertEquals(Locale.US, records.get(0).locale());
        assertEquals(new Locale("ru", "RU"), records.get(1).locale());
    }

    @Test
    void readFile_missingFile_throwsFileNotFound(@TempDir Path dir) {
        Path missing = dir.resolve("nope.txt");
        assertThrows(java.io.FileNotFoundException.class,
                () -> Main.readFile(missing.toString()));
    }

    @Test
    void readFile_emptyFile_throwsInvalidData(@TempDir Path dir) throws Exception {
        Path f = writeTemp(dir, "empty.txt", "");
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> Main.readFile(f.toString()));
        assertTrue(ex.getMessage().contains("Файл пуст"));
    }

    @Test
    void readFile_firstLineNotNumber_throwsInvalidData(@TempDir Path dir) throws Exception {
        Path f = writeTemp(dir, "badn.txt", "abc\n1.0 en_US\n");
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> Main.readFile(f.toString()));
        assertTrue(ex.getMessage().contains("количество чисел N"));
    }

    @Test
    void readFile_nNotPositive_throwsInvalidData(@TempDir Path dir) throws Exception {
        Path f = writeTemp(dir, "zero.txt", "0\n");
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> Main.readFile(f.toString()));
        assertTrue(ex.getMessage().contains("N должно быть > 0"));
    }

    @Test
    void readFile_tooFewLines_throwsInvalidData(@TempDir Path dir) throws Exception {
        Path f = writeTemp(dir, "short.txt", "3\n1.0 en_US\n");
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> Main.readFile(f.toString()));
        assertTrue(ex.getMessage().contains("файл закончился"));
    }

    @Test
    void readFile_wrongFormat_throwsInvalidData(@TempDir Path dir) throws Exception {
        Path f = writeTemp(dir, "badfmt.txt", "1\n1.0\n");
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> Main.readFile(f.toString()));
        assertTrue(ex.getMessage().contains("формат"));
    }

    @Test
    void readFile_extraData_throwsInvalidData(@TempDir Path dir) throws Exception {
        Path f = writeTemp(dir, "extra.txt",
                "1\n1.0 en_US\n2.0 en_US\n");
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> Main.readFile(f.toString()));
        assertTrue(ex.getMessage().contains("Лишние данные"));
    }

    @Test
    void endToEnd_sumAndAverage(@TempDir Path dir) throws Exception {
        Path f = writeTemp(dir, "e2e.txt",
                "3\n" +
                        "1.5 en_US\n" +
                        "2.5 en_US\n" +
                        "3,0 ru_RU\n");

        List<NumberRecord> records = Main.readFile(f.toString());
        double[] values = Main.parseAll(records);

        assertEquals(3, values.length);
        assertEquals(7.0, values[0] + values[1] + values[2], 1e-9);
        assertEquals(7.0 / 3, (values[0] + values[1] + values[2]) / 3, 1e-9);
    }
}