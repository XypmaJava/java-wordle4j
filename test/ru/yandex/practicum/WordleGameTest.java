package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class WordleGameTest {

    private WordleGame game;

    @BeforeEach
    void setup() {

        WordleDictionary dictionary =
                new WordleDictionary(
                        List.of("герой", "гонец", "город"));

        game = new WordleGame(
                dictionary,
                new PrintWriter(System.out));
    }

    @Test
    void attemptsDecreaseAfterMove() throws Exception {

        int before = game.getAttemptsLeft();
        game.makeMove("гонец");
        int after = game.getAttemptsLeft();

        assertEquals(before - 1, after);
    }

    @Test
    void historyCountsRepeats() throws Exception {

        game.makeMove("гонец");
        game.makeMove("гонец");

        Map<String, Integer> history =
                game.getHistory();

        assertEquals(2,
                history.get("гонец"));
    }

    @Test
    void gameEndsAfterSixMoves() throws Exception {

        for (int i = 0; i < 6; i++) {
            try {
                game.makeMove("гонец");
            } catch (Exception ignored) {}
        }

        assertTrue(game.isGameOver());
    }
}