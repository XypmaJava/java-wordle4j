package ru.yandex.practicum;

//Системное исключение при проблемах загрузки словаря.
public class DictionaryLoadException extends Exception {

    public DictionaryLoadException(String message) {
        super(message);
    }

    public DictionaryLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}