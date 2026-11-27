package org.example;

import org.example.clases.SpiralMatrix;
import org.example.clases.SumCalc;
import org.example.clases.WordCount;
import org.example.interfaces.SpiralIncrease;
import org.example.interfaces.SumCalculator;
import org.example.interfaces.WordsCount;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.function.IntFunction;
import java.util.function.ToDoubleFunction;

import static org.example.clases.WordCount.format;

public class Main {

    public static void main(String[] args) throws IOException {
        System.out.println(" Задание 1 ");
        Path textPath = Path.of("text.txt");
        if (!Files.exists(textPath)) {
            System.err.println("Файл text.txt не найден: " + textPath.toAbsolutePath());
            return;
        }
        String text = Files.readString(textPath, StandardCharsets.UTF_8);
        Scanner sr = new Scanner(System.in);
        System.out.println("Введите слова для поиска (через пробел или запятую):");
        String line = sr.nextLine().trim();
        if (line.isEmpty()) {
            System.err.println("Список слов пуст");
            return;
        }

        List<String> wordsToFind = Arrays.stream(line.split("[,\\s]+"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .distinct()
                .toList();

        if (wordsToFind.isEmpty()) {
            System.err.println("Не удалось распознать ни одного слова");
            return;
        }
        System.out.println("Ищем: " + wordsToFind);

        WordsCount customCounter = WordCount::countWords;
        System.out.println("Способ 1 (Свой интерфейс): "
                + format(customCounter.count(text, wordsToFind)));

        BiFunction<String, List<String>, Map<String, Integer>> stdCounter = WordCount::countWords;
        System.out.println("Способ 2 (BiFunction): "
                + format(stdCounter.apply(text, wordsToFind)));

        System.out.println("\n Задание 2 ");
        System.out.println("Введите числа для сложения (через пробел или запятую):");
        String numbersLine = sr.nextLine().trim();
        if (numbersLine.isEmpty()) {
            System.err.println("Список чисел пуст");
            return;
        }

        Number[] mixedNumbers;
        try {
            mixedNumbers = Arrays.stream(numbersLine.split("[,\\s]+"))
                    .filter(s -> !s.isEmpty())
                    .map(s -> s.contains(".") || s.contains("e") || s.contains("E")
                            ? (Number) Double.parseDouble(s)
                            : (Number) Integer.parseInt(s))
                    .toArray(Number[]::new);
        } catch (NumberFormatException e) {
            System.err.println("Некорректное число: " + e.getMessage());
            return;
        }

        System.out.println("Числа: " + Arrays.toString(mixedNumbers));

        SumCalculator customSum = SumCalc::sum;
        System.out.println("Способ 1 (Свой интерфейс): " + customSum.sum(mixedNumbers));

        ToDoubleFunction<Number[]> stdSum = SumCalc::sum;
        System.out.println("Способ 2 (ToDoubleFunction): " + stdSum.applyAsDouble(mixedNumbers));

        System.out.println("\n Задание 3 ");
        System.out.print("Введите размер матрицы N: ");
        int n = sr.nextInt();

        SpiralIncrease customSpiral = SpiralMatrix::build;
        System.out.println("\nСпособ 1 (Свой интерфейс SpiralIncrease):");
        SpiralMatrix.print(customSpiral.generate(n));

        IntFunction<int[][]> stdSpiral = SpiralMatrix::build;
        System.out.println("\nСпособ 2 (Стандартный IntFunction<int[][]>):");
        SpiralMatrix.print(stdSpiral.apply(n));
    }
}