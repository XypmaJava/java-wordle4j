package ru.yandex.practicum;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Отвечает только за загрузку словаря из файла.
 */
public class WordleDictionaryLoader {

    private final PrintWriter log;

    public WordleDictionaryLoader(PrintWriter log) {
        this.log = log;
    }

    public WordleDictionary load(String fileName) throws DictionaryLoadException {

        List<String> words = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(fileName),
                StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.toLowerCase().replace('ё', 'е').trim();

                if (line.length() == 5) {
                    words.add(line);
                }
            }

        } catch (IOException e) {
            log.println("Ошибка загрузки словаря");
            throw new DictionaryLoadException("Не удалось загрузить словарь", e);
        }

        if (words.isEmpty()) {
            throw new DictionaryLoadException("Словарь пуст");
        }

        return new WordleDictionary(words);
    }
}