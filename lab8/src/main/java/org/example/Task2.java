package org.example;

import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Task2 {
        private static final String DELIMITER = "[^\\p{L}]+";

        public static String commonLettersS(String text) {
            String[] words = text.toLowerCase().split(DELIMITER);

            String candidates = null;
            for (String word : words) {
                if (word.isEmpty()) {
                    continue;
                }
                if (candidates == null) {
                    candidates = word;
                } else {
                    candidates = candidates.replaceAll("[^" + word + "]", "");
                }
            }
            assert candidates != null;
            candidates = candidates.replaceAll("(.)(?=.*\\1)", "");

            char[] result = candidates.toCharArray();
            Arrays.sort(result);
            return new String(result);
        }

        public static String commonLettersP(String text) {
            List<String> words = Pattern.compile(DELIMITER)
                    .splitAsStream(text.toLowerCase())
                    .filter(w -> !w.isEmpty())
                    .toList();

            return words.getFirst().chars()
                    .mapToObj(c -> (char) c)
                    .filter(c -> words.stream().allMatch(w -> w.indexOf(c) >= 0))
                    .distinct()
                    .sorted()
                    .map(String::valueOf)
                    .collect(Collectors.joining());
    }
}
