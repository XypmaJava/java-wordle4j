package ru.yandex.practicum;

//Игровое исключение — неверный формат слова.
public class InvalidWordFormatException extends Exception {

    public InvalidWordFormatException(String message) {
        super(message);
    }
}