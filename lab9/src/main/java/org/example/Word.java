package org.example;

import java.util.ArrayList;
import java.util.List;

public class Word extends Lexeme {
    private final List<TextCharacter> characters;

    public Word(String text) {
        characters = new ArrayList<>();
        for (char c : text.toCharArray()) {
            characters.add(new TextCharacter(c));
        }
    }

    @Override
    public String getText() {
        StringBuilder sb = new StringBuilder();
        for (TextCharacter c : characters) sb.append(c.value);
        return sb.toString();
    }

    public boolean startsWithVowel() {
        return !characters.isEmpty() && characters.getFirst().isVowel();
    }

    public char getFirstConsonant() {
        for (TextCharacter c : characters) {
            if (c.isConsonant()) return c.value;
        }
        return 0;
    }
}