package org.example;

import java.util.ArrayList;
import java.util.List;

public class Sentence {
    private final List<Lexeme> lexemes;

    public Sentence() {
        this.lexemes = new ArrayList<>();
    }

    public void addLexeme(Lexeme lexeme) {
        lexemes.add(lexeme);
    }

    public List<Lexeme> getLexemes() {
        return lexemes;
    }
}