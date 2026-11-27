package org.example.clases;

import java.util.*;

public class WordCount {
    public static Map<String, Integer> countWords(String text, List<String> words) {
        String[] arrWord = text.toLowerCase(Locale.ROOT).split("[^\\p{L}\\p{N}]+");
        Map<String, Integer> frequency = new HashMap<>();
        for (String s : arrWord) {
            frequency.put(s, frequency.getOrDefault(s, 0) + 1);
        }

        Map<String, Integer> result = new LinkedHashMap<>();
        for (String s : words) {
            int count = frequency.getOrDefault(s.toLowerCase(Locale.ROOT), 0);
            result.put(s, count);
        }
    return result;
    }

    public static String format(Map<String, Integer> counts) {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(entry.getKey()).append("-").append(entry.getValue());
            first = false;
        }
        sb.append("]");
        return sb.toString();
    }
}
