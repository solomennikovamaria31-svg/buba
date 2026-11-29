package org.example;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Task3 {

    protected static String toCode(String word) {
        return word.toUpperCase()
                .replaceAll("[ABC]", "2")
                .replaceAll("[DEF]", "3")
                .replaceAll("[GHI]", "4")
                .replaceAll("[JKL]", "5")
                .replaceAll("[MNO]", "6")
                .replaceAll("[PQRS]", "7")
                .replaceAll("[TUV]", "8")
                .replaceAll("[WXYZ]", "9");
    }

    public static String findWithR(String phone, List<String> dictionary) {
        String best = "";
        for (String word : dictionary) {
            if (!word.matches("[A-Za-z]+")) {
                continue;
            }
            String code = toCode(word);
            if (code.length() > best.length() && phone.contains(code)) {
                best = word;
            }
        }
        return best;
    }

    public static Optional<String> findWithS(String phone, List<String> dictionary) {
        return dictionary.stream()
                .filter(w -> w.matches("[A-Za-z]+"))
                .filter(w -> phone.contains(toCode(w)))
                .max(Comparator.comparingInt(String::length));
    }
}
