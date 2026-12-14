package org.example;

public class TextCharacter extends Lexeme {
    protected char value;

    public TextCharacter(char value) {
        this.value = value;
    }

    @Override
    public String getText() {
        return String.valueOf(value);
    }

    public boolean isVowel() {
        return Alphabet.isVowel(value);
    }

    public boolean isConsonant() {
        return Alphabet.isConsonant(value);
    }
}