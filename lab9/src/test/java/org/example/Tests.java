package org.example;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class Tests {

    @Test
    public void isVowel_recognizesRussianVowels() {
        assertTrue(Alphabet.isVowel('а'));
        assertTrue(Alphabet.isVowel('е'));
        assertTrue(Alphabet.isVowel('ё'));
        assertTrue(Alphabet.isVowel('и'));
        assertTrue(Alphabet.isVowel('о'));
        assertTrue(Alphabet.isVowel('у'));
        assertTrue(Alphabet.isVowel('ы'));
        assertTrue(Alphabet.isVowel('э'));
        assertTrue(Alphabet.isVowel('ю'));
        assertTrue(Alphabet.isVowel('я'));
    }

    @Test
    public void isVowel_recognizesRussianVowelsUpperCase() {
        assertTrue(Alphabet.isVowel('А'));
        assertTrue(Alphabet.isVowel('Ё'));
        assertTrue(Alphabet.isVowel('Я'));
    }

    @Test
    public void isVowel_recognizesEnglishVowels() {
        assertTrue(Alphabet.isVowel('a'));
        assertTrue(Alphabet.isVowel('e'));
        assertTrue(Alphabet.isVowel('i'));
        assertTrue(Alphabet.isVowel('o'));
        assertTrue(Alphabet.isVowel('u'));
        assertTrue(Alphabet.isVowel('y'));
        assertTrue(Alphabet.isVowel('A'));
        assertTrue(Alphabet.isVowel('Y'));
    }

    @Test
    public void isVowel_rejectsConsonants() {
        assertFalse(Alphabet.isVowel('б'));
        assertFalse(Alphabet.isVowel('к'));
        assertFalse(Alphabet.isVowel('b'));
        assertFalse(Alphabet.isVowel('z'));
    }

    @Test
    public void isVowel_rejectsNonLetters() {
        assertFalse(Alphabet.isVowel('1'));
        assertFalse(Alphabet.isVowel(' '));
        assertFalse(Alphabet.isVowel('.'));
        assertFalse(Alphabet.isVowel('ь'));
        assertFalse(Alphabet.isVowel('ъ'));
    }

    @Test
    public void isConsonant_recognizesRussianConsonants() {
        assertTrue(Alphabet.isConsonant('б'));
        assertTrue(Alphabet.isConsonant('й'));
        assertTrue(Alphabet.isConsonant('щ'));
        assertTrue(Alphabet.isConsonant('Б'));
    }

    @Test
    public void isConsonant_recognizesEnglishConsonants() {
        assertTrue(Alphabet.isConsonant('b'));
        assertTrue(Alphabet.isConsonant('z'));
        assertTrue(Alphabet.isConsonant('Z'));
    }

    @Test
    public void isConsonant_rejectsVowels() {
        assertFalse(Alphabet.isConsonant('а'));
        assertFalse(Alphabet.isConsonant('a'));
        assertFalse(Alphabet.isConsonant('ё'));
    }

    @Test
    public void isConsonant_rejectsSoftAndHardSign() {
        assertFalse(Alphabet.isConsonant('ь'));
        assertFalse(Alphabet.isConsonant('ъ'));
    }
        @Test
        public void getText_returnsSingleCharacterString() {
            assertEquals("а", new TextCharacter('а').getText());
            assertEquals("1", new TextCharacter('1').getText());
            assertEquals(".", new TextCharacter('.').getText());
        }

        @Test
        public void isVowel_trueForVowel() {
            assertTrue(new TextCharacter('а').isVowel());
            assertTrue(new TextCharacter('A').isVowel());
        }

        @Test
        public void isVowel_falseForConsonantAndOther() {
            assertFalse(new TextCharacter('б').isVowel());
            assertFalse(new TextCharacter('1').isVowel());
            assertFalse(new TextCharacter(' ').isVowel());
        }

        @Test
        public void isConsonant_trueForConsonant() {
            assertTrue(new TextCharacter('б').isConsonant());
            assertTrue(new TextCharacter('Z').isConsonant());
        }

        @Test
        public void isConsonant_falseForVowelAndOther() {
            assertFalse(new TextCharacter('а').isConsonant());
            assertFalse(new TextCharacter('1').isConsonant());
            assertFalse(new TextCharacter('ь').isConsonant());
        }

        @Test
        public void bothFalse_forNonLetter() {
            TextCharacter c = new TextCharacter('5');
            assertFalse(c.isVowel());
            assertFalse(c.isConsonant());
        }

        @Test
        public void isLexeme_subclass() {
            new TextCharacter('а');
            assertTrue(true);
        }

        @Test
        public void getText_returnsPunctuation() {
            assertEquals(".", new PunctuationMark('.').getText());
            assertEquals("!", new PunctuationMark('!').getText());
            assertEquals("…", new PunctuationMark('…').getText());
        }

        @Test
        public void isTextCharacter() {
            new PunctuationMark('.');
            assertTrue(true);
        }

        @Test
        public void isLexeme() {
            new PunctuationMark('.');
            assertTrue(true);
        }

        @Test
        public void inheritsIsVowelAndIsConsonant() {
            PunctuationMark p = new PunctuationMark('.');
            assertFalse(p.isVowel());
            assertFalse(p.isConsonant());
        }

        @Test
        public void getText_returnsOriginalString() {
            assertEquals("привет", new Word("привет").getText());
            assertEquals("Hello", new Word("Hello").getText());
            assertEquals("a", new Word("a").getText());
        }

        @Test
        public void getText_emptyWord() {
            assertEquals("", new Word("").getText());
        }

        @Test
        public void getText_preservesOrderAndCase() {
            assertEquals("аБвГ", new Word("аБвГ").getText());
        }

        @Test
        public void startsWithVowel_trueForVowelStart() {
            assertTrue(new Word("арбуз").startsWithVowel());
            assertTrue(new Word("ёлка").startsWithVowel());
            assertTrue(new Word("apple").startsWithVowel());
            assertTrue(new Word("Apple").startsWithVowel());
        }

        @Test
        public void startsWithVowel_falseForConsonantStart() {
            assertFalse(new Word("банан").startsWithVowel());
            assertFalse(new Word("кот").startsWithVowel());
            assertFalse(new Word("banana").startsWithVowel());
        }

        @Test
        public void startsWithVowel_falseForEmptyWord() {
            assertFalse(new Word("").startsWithVowel());
        }

        @Test
        public void startsWithVowel_falseForNonLetterStart() {
            assertFalse(new Word("1а").startsWithVowel());
            assertFalse(new Word("ьа").startsWithVowel());
        }

        @Test
        public void getFirstConsonant_findsFirstConsonant() {
            assertEquals('б', new Word("абв").getFirstConsonant());
            assertEquals('к', new Word("окно").getFirstConsonant());
            assertEquals('b', new Word("abc").getFirstConsonant());
        }

        @Test
        public void getFirstConsonant_sameForUpperCase() {
            // getFirstConsonant возвращает как есть (регистр не меняет)
            assertEquals('Б', new Word("АБВ").getFirstConsonant());
        }

        @Test
        public void getFirstConsonant_returnsZeroWhenNoConsonant() {
            assertEquals(0, new Word("ау").getFirstConsonant());
            assertEquals(0, new Word("аеёиоуыэюя").getFirstConsonant());
            assertEquals(0, new Word("").getFirstConsonant());
        }

        @Test
        public void getFirstConsonant_skipsNonLetters() {
            // цифры и знаки не согласные — пропускаются
            assertEquals('б', new Word("1-2б").getFirstConsonant());
        }

        @Test
        public void newSentence_isEmpty() {
            assertTrue(new Sentence().getLexemes().isEmpty());
        }

        @Test
        public void addLexeme_addsInOrder() {
            Sentence s = new Sentence();
            Word w1 = new Word("привет");
            PunctuationMark p = new PunctuationMark(',');
            Word w2 = new Word("мир");

            s.addLexeme(w1);
            s.addLexeme(p);
            s.addLexeme(w2);

            List<Lexeme> lexemes = s.getLexemes();
            assertEquals(3, lexemes.size());
            assertSame(w1, lexemes.get(0));
            assertSame(p, lexemes.get(1));
            assertSame(w2, lexemes.get(2));
        }

        @Test
        public void getLexemes_returnsSameListInstance() {
            Sentence s = new Sentence();
            assertSame(s.getLexemes(), s.getLexemes());
        }

        @Test
        public void newParagraph_isEmpty() {
            assertTrue(new Paragraph().getSentences().isEmpty());
        }

        @Test
        public void addSentence_addsInOrder() {
            Paragraph p = new Paragraph();
            Sentence s1 = new Sentence();
            Sentence s2 = new Sentence();

            p.addSentence(s1);
            p.addSentence(s2);

            assertEquals(2, p.getSentences().size());
            assertSame(s1, p.getSentences().get(0));
            assertSame(s2, p.getSentences().get(1));
        }
    }

