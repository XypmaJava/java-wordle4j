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

    private final LinkedHashMap<String, String> history = new LinkedHashMap<>();

    private final Set<String> usedHints = new HashSet<>();

    public WordleGame(WordleDictionary dictionary, PrintWriter log) {

        if (dictionary == null) {
            throw new IllegalArgumentException("Dictionary не может быть null");
        }

        if (log == null) {
            throw new IllegalArgumentException("Log не может быть null");
        }

        this.dictionary = dictionary;
        this.log = log;

        this.answer = dictionary.getRandomWord();

        if (answer == null || answer.isBlank()) {
            throw new GameLogicException("Словарь вернул некорректный ответ");
        }

        this.attemptsLeft = MAX_ATTEMPTS;

        log.println("=== Игра создана ===");
        log.println("Answer: " + answer);
        log.println("Max attempts: " + MAX_ATTEMPTS);
        log.println("Attempts left: " + attemptsLeft);
        log.println("Dictionary size: " + dictionary.size());
        log.println("====================");
    }

    public String makeMove(String word) throws InvalidWordFormatException, WordNotFoundInDictionaryException {

        if (isGameOver()) {
            throw new GameLogicException("Попытка сделать ход после окончания игры");
        }

        if (word == null || word.isBlank()) {
            throw new InvalidWordFormatException("Слово не может быть пустым");
        }

        word = dictionary.normalize(word);

        validate(word);

        // генерируем маску, используя answer
        String mask = WordleDictionary.compareWords(word, answer);

        // сохраняем именно маску, а не счётчик
        history.put(word, mask);

        attemptsLeft--;

        log.println("--- Ход ---");
        log.println("Word: " + word);
        log.println("Mask: " + mask);
        log.println("Attempts left: " + attemptsLeft);
        log.println("History: " + history);
        log.println("----------------");

        if (word.equals(answer)) {
            attemptsLeft = 0;
        }

        return mask;
    }

    private void validate(String word) throws InvalidWordFormatException, WordNotFoundInDictionaryException {

        if (word.length() != 5) {
            throw new InvalidWordFormatException("Слово должно состоять из 5 букв");
        }

        if (!word.matches("[а-я]+")) {
            throw new InvalidWordFormatException("Слово должно содержать только русские буквы");
        }

        if (!dictionary.contains(word)) {
            throw new WordNotFoundInDictionaryException("Слова нет в словаре");
        }
    }

    public String getHint() {

        if (isGameOver()) {
            throw new GameLogicException("Нельзя запрашивать подсказку после окончания игры");
        }

        // фильтрация ТОЛЬКО по истории (без answer!)
        List<String> candidates = dictionary.filterCandidates(history);

        candidates.removeIf(usedHints::contains);

        if (candidates.isEmpty()) {
            return "Нет вариантов";
        }

        String hint = candidates.get(new Random().nextInt(candidates.size()));

        usedHints.add(hint);

        log.println("--- Подсказка ---");
        log.println("Candidates count: " + candidates.size());
        log.println("Used hints: " + usedHints);
        log.println("Selected hint: " + hint);
        log.println("-----------------");

        return hint;
    }

    public boolean isGameOver() {
        return attemptsLeft <= 0;
    }

    public int getAttemptsLeft() {
        return attemptsLeft;
    }

    public Map<String, String> getHistory() {
        return Collections.unmodifiableMap(history);
    }

    public String getAnswer() {
        return answer;
    }
}