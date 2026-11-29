package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);

        System.out.println("Задание 1: ");
        System.out.println("Введите текст: ");
        String text = sr.nextLine();

        System.out.print("Введите открывающий символ: ");
        char open = sr.nextLine().charAt(0);

        System.out.print("Введите закрывающий символ: ");
        char close = sr.nextLine().charAt(0);

        System.out.println("\n Результаты: ");
        System.out.println("Исходный текст: " + text);

        String result1 = Task1.removeBetweenR(text, open, close);
        System.out.println("\nМетод String: ");
        System.out.println(result1);

        String result2 = Task1.removeBetweenP(text, open, close);
        System.out.println("\nМетод Stream: ");
        System.out.println(result2);

        System.out.println("Задание 2: ");
        System.out.println("Введите стихотворение: ");
        StringBuilder sb = new StringBuilder();
        while (sr.hasNextLine()) {
            String line = sr.nextLine();
            if (line.isEmpty()) {
                break;
            }
            sb.append(line).append("\n");
        }
        String text2 = sb.toString();

        String r1 = Task2.commonLettersS(text2);
        String r2 = Task2.commonLettersP(text2);

        if (r1.isEmpty()) {
            System.out.println("Общих букв нет");
        } else {
            System.out.println("String: " + r1);
            System.out.println("Stream: " + r2);
        }
        System.out.println("Задание 3: ");
        System.out.print("Введите телефонный номер: ");
        String phone = sr.nextLine().replaceAll("\\D", "");

        System.out.println("Введите слова из словаря: ");
        List<String> dictionary = Arrays.asList(sr.nextLine().trim().split("\\s+"));

        String r3 = Task3.findWithR(phone, dictionary);
        Optional<String> s3 = Task3.findWithS(phone, dictionary);

        if (r3.isEmpty()) {
            System.out.println("Подходящих слов нет");
        } else {
            String code = Task3.toCode(r3);
            System.out.println("String: " + r3 + " -> " + code
                    + " (позиция " + phone.indexOf(code) + ")");
            System.out.println("Stream: " + s3.orElse("-"));
        }
        sr.close();
    }
}