package org.example;

import org.junit.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class Tests {

    @Test
    public void removeBetweenR() {
        String result = Task1.removeBetweenR("Привет (мир) и (всем)", '(', ')');
        assertEquals("Привет  и ", result);
        String result2 = Task1.removeBetweenR("Нет скобок", '(', ')');
        assertEquals("Нет скобок", result2);
        String result3 = Task1.removeBetweenR("A.B.C", '.', '.');
        assertEquals("AC", result3);
    }

    @Test
    public void removeBetweenP() {
        String result = Task1.removeBetweenP("Текст *удалить* это", '*', '*');
        assertEquals("Текст  это", result);
        String result2 = Task1.removeBetweenP("(a) и (b)", '(', ')');
        assertEquals(" и ", result2);
    }

    @Test
    public void commonLettersS() {
        String result = Task2.commonLettersS("programming");
        assertTrue("Должна содержать 'r'", result.contains("r"));
        assertTrue("Должна содержать 'g'", result.contains("g"));
        assertTrue("Должна содержать 'm'", result.contains("m"));

        String result2 = Task2.commonLettersS("hello");
        assertTrue("Должна содержать 'l'", result2.contains("l"));
    }

    @Test
    public void commonLettersP() {
        String result = Task2.commonLettersP("programming");
        assertTrue(result.contains("r"));
        assertTrue(result.contains("g"));
        assertTrue(result.contains("m"));
    }

    @Test
    public void findWithR() {
        String phone = "52829673";
        List<String> dictionary = Arrays.asList("CAT", "DOG", "JAVA", "HELLO");
        String result = Task3.findWithR(phone, dictionary);
        assertEquals("JAVA", result);
        String phone2 = "111111";
        String result2 = Task3.findWithR(phone2, dictionary);
        assertEquals("", result2);
    }

    @Test
    public void findWithS() {
        String phone = "52829673";
        List<String> dictionary = Arrays.asList("CAT", "DOG", "JAVA", "HELLO");
        Optional<String> result = Task3.findWithS(phone, dictionary);
        assertTrue("Результат должен присутствовать", result.isPresent());
        assertEquals("JAVA", result.get());
        String phone2 = "111111";
        Optional<String> result2 = Task3.findWithS(phone2, dictionary);
        assertTrue("Результат должен быть пустым", result2.isEmpty());
    }
}