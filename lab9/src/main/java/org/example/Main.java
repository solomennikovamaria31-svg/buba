package org.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    private static final Path input_path  = Paths.get("input_text.txt");
    private static final Path output_path = Paths.get("output_sorted_words.txt");
    private static final Pattern token_pattern =
            Pattern.compile("([а-яА-ЯёЁa-zA-Z]+)|([^\\w\\s])");

    public static void main(String[] args) {
        try {
            String rawText = Files.readString(input_path, StandardCharsets.UTF_8);
            String normalizedText = normalize(rawText);

            List<Paragraph> paragraphs = parseText(normalizedText);

            List<Word> targetWords = collectVowelStartingWords(paragraphs);
            targetWords.sort(WordComparator.INSTANCE);

            String result = renderWords(targetWords);
            Files.writeString(output_path, result, StandardCharsets.UTF_8);

            System.out.println("Обработка завершена. Найдено слов: " + targetWords.size());
            System.out.println("Результат сохранён в " + output_path.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлами: " + e.getMessage());
        }
    }

    private static String normalize(String text) {
        String unixLineEndings = text.replaceAll("\\r\\n?", "\n");
        return unixLineEndings.replaceAll("[\\t ]+", " ");
    }

    private static List<Word> collectVowelStartingWords(List<Paragraph> paragraphs) {
        List<Word> result = new ArrayList<>();
        for (Paragraph p : paragraphs) {
            for (Sentence s : p.getSentences()) {
                for (Lexeme l : s.getLexemes()) {
                    if (l instanceof Word w && w.startsWithVowel()) {
                        result.add(w);
                    }
                }
            }
        }
        return result;
    }

    private static String renderWords(List<Word> words) {
        StringBuilder sb = new StringBuilder();
        for (Word w : words) {
            sb.append(w.getText()).append('\n');
        }
        return sb.toString();
    }

    private static List<Paragraph> parseText(String text) {
        List<Paragraph> paragraphs = new ArrayList<>();

        String[] rawParagraphs = text.split("\\n\\s*\\n");
        if (rawParagraphs.length == 1 && text.contains("\n")) {
            rawParagraphs = text.split("\\n");
        }

        for (String pText : rawParagraphs) {
            Paragraph paragraph = new Paragraph();
            String[] rawSentences = pText.split("(?<=[.!?…])\\s+");

            for (String sText : rawSentences) {
                Sentence sentence = new Sentence();
                Matcher matcher = token_pattern.matcher(sText);

                while (matcher.find()) {
                    String token = matcher.group();
                    if (matcher.group(1) != null) {
                        sentence.addLexeme(new Word(token));
                    } else if (matcher.group(2) != null) {
                        sentence.addLexeme(new PunctuationMark(token.charAt(0)));
                    }
                }
                paragraph.addSentence(sentence);
            }
            paragraphs.add(paragraph);
        }
        return paragraphs;
    }
    private enum WordComparator implements Comparator<Word> {
        INSTANCE;

        @Override
        public int compare(Word w1, Word w2) {
            char c1 = w1.getFirstConsonant();
            char c2 = w2.getFirstConsonant();
            if (c1 == 0 && c2 == 0) {
                return w1.getText().compareToIgnoreCase(w2.getText());
            }
            if (c1 == 0) return 1;
            if (c2 == 0) return -1;
            int byConsonant = Character.compare(
                    Character.toLowerCase(c1),
                    Character.toLowerCase(c2));
            if (byConsonant != 0) return byConsonant;
            return w1.getText().compareToIgnoreCase(w2.getText());
        }
    }
}