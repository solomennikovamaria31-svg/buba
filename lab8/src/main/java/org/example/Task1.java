package org.example;

import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Task1 {
    public static String removeBetweenP(String text, char open, char close) {
        Pattern pattern = Pattern.compile(
                Pattern.quote(String.valueOf(open)) + ".*?" + Pattern.quote(String.valueOf(close)),
                Pattern.DOTALL);

        return pattern.splitAsStream(text)
                .collect(Collectors.joining());
    }

    public static String removeBetweenR(String text, char open, char close) {
        String regex = "(?s)" + Pattern.quote(String.valueOf(open))
                + ".*?"
                + Pattern.quote(String.valueOf(close));
        return text.replaceAll(regex, "");
    }
}
