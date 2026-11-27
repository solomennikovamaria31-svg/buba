package org.example.interfaces;

import java.util.List;
import java.util.Map;

@FunctionalInterface
public interface WordsCount {
 Map<String, Integer> count(String text, List<String> words);
}