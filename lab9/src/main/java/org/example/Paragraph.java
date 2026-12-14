package org.example;

import java.util.ArrayList;
import java.util.List;

public class Paragraph {
    private final List<Sentence> sentences;

    public Paragraph() {
        this.sentences = new ArrayList<>();
    }

    public void addSentence(Sentence sentence) {
        sentences.add(sentence);
    }

    public List<Sentence> getSentences() {
        return sentences;
    }
}