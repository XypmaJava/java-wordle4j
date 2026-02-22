package ru.yandex.practicum;

import java.util.*;

/**
 * Класс словаря.
 * Хранит слова и алгоритмы сравнения.
 */
public class WordleDictionary {

    private final List<String> words;

    public WordleDictionary(List<String> words) {
        this.words = new ArrayList<>(words);
    }

    public boolean contains(String word) {
        return words.contains(word);
    }

    public String normalize(String word) {
        return word.toLowerCase().replace('ё', 'е').trim();
    }

    public String getRandomWord() {
        return words.get(new Random().nextInt(words.size()));
    }

    /**
     * Алгоритм Wordle:
     * + — буква на правильном месте
     * ^ — буква есть, но в другом месте
     * - — буквы нет
     */
    public static String compareWords(String guess, String answer) {

        StringBuilder result = new StringBuilder("_____");
        boolean[] used = new boolean[5];

        // Сначала +
        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == answer.charAt(i)) {
                result.setCharAt(i, '+');
                used[i] = true;
            }
        }

        // Затем ^
        for (int i = 0; i < 5; i++) {

            if (result.charAt(i) == '+') continue;

            char c = guess.charAt(i);
            boolean found = false;

            for (int j = 0; j < 5; j++) {
                if (!used[j] && answer.charAt(j) == c) {
                    found = true;
                    used[j] = true;
                    break;
                }
            }

            result.setCharAt(i, found ? '^' : '-');
        }

        return result.toString();
    }

    /**
     * Фильтрация слов по предыдущим попыткам.
     */
    public List<String> filterCandidates(Map<String, Integer> history, String answer) {

        List<String> filtered = new ArrayList<>(words);

        for (String guess : history.keySet()) {

            String expectedPattern = compareWords(guess, answer);

            filtered.removeIf(word -> !compareWords(guess, word).equals(expectedPattern));
        }

        return filtered;
    }
}