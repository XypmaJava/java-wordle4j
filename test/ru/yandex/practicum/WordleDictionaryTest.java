package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryTest {

    @Test
    void compareWordsShouldWorkCorrectly() {

        String result = WordleDictionary.compareWords("гонец", "герой");

        assertEquals("+?_?_", result);
    }

    @Test
    void compareWordsShouldHandleExactMatch() {

        String result = WordleDictionary.compareWords("герой", "герой");

        assertEquals("+++++", result);
    }

    @Test
    void normalizeShouldReplaceYoAndLowerCase() {

        WordleDictionary dict = new WordleDictionary(List.of("ежик"));

        assertEquals("ежик", dict.normalize("ЁЖИК"));
    }
}