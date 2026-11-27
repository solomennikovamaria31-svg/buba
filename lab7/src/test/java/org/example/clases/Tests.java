package org.example.clases;

import org.junit.Test;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class Tests {

    @Test
    public void build_n3_returnsSpiral() {
        int[][] expected = {
                {1, 2, 3},
                {8, 9, 4},
                {7, 6, 5}
        };
        assertArrayEquals(expected, SpiralMatrix.build(3));
    }

    @Test
    public void build_n1_returnsSingleCell() {
        assertArrayEquals(new int[]{1}, SpiralMatrix.build(1)[0]);
    }

    @Test
    public void toString_formatsMatrix() {
        int[][] m = {{1, 2}, {4, 3}};
        String expected = String.format("%2d%2d%n%2d%2d%n", 1, 2, 4, 3);
        assertEquals(expected, SpiralMatrix.toString(m));
    }

    @Test
    public void countWords_countsOccurrences() {
        Map<String, Integer> r = WordCount.countWords(
                "Кот пёс кот", List.of("кот", "пёс", "рыба"));
        assertEquals(Integer.valueOf(2), r.get("кот"));
        assertEquals(Integer.valueOf(1), r.get("пёс"));
        assertEquals(Integer.valueOf(0), r.get("рыба")); // отсутствует → 0
    }

    @Test
    public void format_formatsMap() {
        Map<String, Integer> m = new java.util.LinkedHashMap<>();
        m.put("кот", 2);
        m.put("пёс", 1);
        assertEquals("[кот-2, пёс-1]", WordCount.format(m));
    }

    @Test
    public void sum_mixedNumbers() {
        Number[] nums = {1, 2.5, 3L, 4.0f, (short) 5, (byte) 6};
        assertEquals(21.5, SumCalc.sum(nums), 1e-9);
    }

    @Test
    public void sum_empty_returnsZero() {
        assertEquals(0.0, SumCalc.sum(), 1e-9);
    }
}