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

        WordleDictionary dictionary = new WordleDictionary(List.of("герой", "гонец", "город"));

        // Лог можно "глушить", чтобы не засорять тесты
        game = new WordleGame(dictionary, new PrintWriter(System.out));
    }

    @Test
    void attemptsDecreaseAfterMove() throws Exception {

        int before = game.getAttemptsLeft();

        // выбираем слово, отличное от ответа
        String answer = game.getAnswer();

        String move = List.of("герой", "гонец", "город").stream().filter(w -> !w.equals(answer)).findFirst().orElseThrow();

        game.makeMove(move);

        int after = game.getAttemptsLeft();

        assertEquals(before - 1, after);
    }

    @Test
    void historyStoresMask() throws Exception {

        String mask = game.makeMove("гонец");

        Map<String, String> history = game.getHistory();

        assertTrue(history.containsKey("гонец"));
        assertEquals(mask, history.get("гонец"));
    }

    @Test
    void repeatedWordOverridesMask() throws Exception {

        String firstMask = game.makeMove("гонец");

        // делаем ещё один ход тем же словом
        // если игра не завершилась
        if (!game.isGameOver()) {
            String secondMask = game.makeMove("гонец");

            Map<String, String> history = game.getHistory();

            // ключ остаётся один
            assertEquals(1, history.size());

            // маска перезаписана
            assertEquals(secondMask, history.get("гонец"));
        }
    }

    @Test
    void gameEndsAfterSixMoves() {

        for (int i = 0; i < 6; i++) {
            try {
                game.makeMove("гонец");
            } catch (Exception ignored) {
            }
        }

        assertTrue(game.isGameOver());
    }
}