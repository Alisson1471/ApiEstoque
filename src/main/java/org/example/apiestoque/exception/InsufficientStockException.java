package org.example.apiestoque.exception;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }

    public InsufficientStockException() {
        super("Estoque de produto a baixo do necessário.");
    }

}
