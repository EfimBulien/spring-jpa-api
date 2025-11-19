package com.example.catsspringapi.exception;

public class CatNotFoundException extends RuntimeException {
    public CatNotFoundException(Long id) {
        super("Кошка с ID " + id + " не найдена");
    }
}
