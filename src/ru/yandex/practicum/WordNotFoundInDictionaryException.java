package ru.yandex.practicum;

//Игровое исключение — слово отсутствует в словаре.
public class WordNotFoundInDictionaryException extends Exception {

    public WordNotFoundInDictionaryException(String message) {
        super(message);
    }
}