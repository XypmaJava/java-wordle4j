package ru.yandex.practicum;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Класс словаря.
 * Хранит слова и алгоритмы сравнения.
 */
public class WordleDictionary {

    private final List<String> words;

    private static final int WORD_LENGTH = 5;

    public WordleDictionary(List<String> words) {
        if (words == null || words.isEmpty()) {
            throw new IllegalArgumentException("Словарь пуст");
        }

        this.words = words.stream().map(String::toLowerCase).collect(Collectors.toList());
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
    public static String compareWords(String attempt, String answer) {

        char[] result = new char[WORD_LENGTH];
        boolean[] used = new boolean[WORD_LENGTH];

        // Сначала +
        for (int i = 0; i < WORD_LENGTH; i++) {
            if (attempt.charAt(i) == answer.charAt(i)) {
                result[i] = '+';
                used[i] = true;
            }
        }

        // Потом ?
        for (int i = 0; i < WORD_LENGTH; i++) {

            if (result[i] == '+') continue;

            boolean found = false;

            for (int j = 0; j < WORD_LENGTH; j++) {
                if (!used[j] && attempt.charAt(i) == answer.charAt(j)) {

                    found = true;
                    used[j] = true;
                    break;
                }
            }

            result[i] = found ? '?' : '_';
        }

        return new String(result);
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

    public List<String> filterCandidates(Map<String, String> history) {

        List<String> candidates = new ArrayList<>();

        for (String candidate : words) {

            boolean fits = true;

            for (Map.Entry<String, String> entry : history.entrySet()) {

                String attempt = entry.getKey();
                String expectedMask = entry.getValue();

                // симулируем, что candidate — правильный ответ
                String simulated = compareWords(attempt, candidate);

                if (!simulated.equals(expectedMask)) {
                    fits = false;
                    break;
                }
            }

            if (fits) {
                candidates.add(candidate);
            }
        }

        return candidates;
    }

    public int size() {
        return words.size();
    }
}