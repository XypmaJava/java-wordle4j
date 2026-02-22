package ru.yandex.practicum;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Главный класс.
 * Только здесь работа с консолью.
 */
public class Wordle {

    public static void main(String[] args) {

        try (PrintWriter log = new PrintWriter(new OutputStreamWriter(new FileOutputStream("wordle.log"),
                StandardCharsets.UTF_8), true)) {

            WordleDictionaryLoader loader = new WordleDictionaryLoader(log);

            WordleDictionary dictionary = loader.load("words_ru.txt");

            WordleGame game = new WordleGame(dictionary, log);

            Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

            System.out.println("Игра Wordle началась! Угадайте слово из 5 букв.");

            while (!game.isGameOver()) {

                System.out.print("> ");
                String input = scanner.nextLine();

                if (input.isBlank()) {
                    System.out.println("Подсказка: " + game.getHint());
                    continue;
                }

                try {
                    System.out.println(game.makeMove(input));
                } catch (InvalidWordFormatException | WordNotFoundInDictionaryException e) {

                    System.out.println(e.getMessage());
                }
            }

            System.out.println("Ответ: " + game.getAnswer());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}