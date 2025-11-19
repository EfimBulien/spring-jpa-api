package com.example.catsspringapi.exception;

public class DuplicateCatException extends RuntimeException {
    public DuplicateCatException(String name) {
        super("Кошка с именем '" + name + "' уже существует");
    }
}
