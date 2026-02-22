package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryTest {

    @Test
    void compareWordsShouldWorkCorrectly() {

        String result =
                WordleDictionary.compareWords(
                        "гонец", "герой");

        assertEquals("+^-^-", result);
    }

    @Test
    void normalizeShouldReplaceYo() {

        WordleDictionary dict =
                new WordleDictionary(
                        List.of("ежик"));

        assertEquals("ежик",
                dict.normalize("ЁЖИК"));
    }
}