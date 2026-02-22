package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.*;

/**
 * Игровая логика.
 * Не взаимодействует с консолью.
 */
public class WordleGame {

    private static final int MAX_ATTEMPTS = 6;

    private final WordleDictionary dictionary;
    private final PrintWriter log;

    private final String answer;
    private int attemptsLeft;

    /**
     * История слов и количество повторений.
     * LinkedHashMap сохраняет порядок ввода.
     */
    private final LinkedHashMap<String, Integer> history = new LinkedHashMap<>();

    private final Set<String> usedHints = new HashSet<>();

    public WordleGame(WordleDictionary dictionary, PrintWriter log) {

        this.dictionary = dictionary;
        this.log = log;
        this.answer = dictionary.getRandomWord();
        this.attemptsLeft = MAX_ATTEMPTS;

        log.println("Ответ: " + answer);
    }

    public String makeMove(String word) throws InvalidWordFormatException, WordNotFoundInDictionaryException {

        word = dictionary.normalize(word);
        validate(word);

        history.put(word, history.getOrDefault(word, 0) + 1);

        attemptsLeft--;

        String result = WordleDictionary.compareWords(word, answer);

        if (word.equals(answer)) {
            attemptsLeft = 0;
        }

        return result;
    }

    private void validate(String word) throws InvalidWordFormatException, WordNotFoundInDictionaryException {

        if (word.length() != 5 || !word.matches("[а-я]+")) {
            throw new InvalidWordFormatException("Слово должно состоять из 5 русских букв");
        }

        if (!dictionary.contains(word)) {
            throw new WordNotFoundInDictionaryException("Слова нет в словаре");
        }
    }

    public String getHint() {

        List<String> candidates = dictionary.filterCandidates(history, answer);

        candidates.removeIf(usedHints::contains);

        if (candidates.isEmpty()) {
            return "Нет вариантов";
        }

        String hint = candidates.get(new Random().nextInt(candidates.size()));

        usedHints.add(hint);
        return hint;
    }

    public boolean isGameOver() {
        return attemptsLeft <= 0;
    }

    public int getAttemptsLeft() {
        return attemptsLeft;
    }

    public Map<String, Integer> getHistory() {
        return Collections.unmodifiableMap(history);
    }

    public String getAnswer() {
        return answer;
    }
}