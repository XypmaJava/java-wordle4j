package ru.yandex.practicum;

//Используется при нарушении внутренней логики игры.

public class GameLogicException extends RuntimeException {

    public GameLogicException(String message) {
        super(message);
    }
}