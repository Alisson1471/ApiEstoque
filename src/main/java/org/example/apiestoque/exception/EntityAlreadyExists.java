package org.example.apiestoque.exception;

public class EntityAlreadyExists extends RuntimeException {
    public EntityAlreadyExists(String message) {
        super(message);
    }

    public EntityAlreadyExists() {
        super("Produto já existente.");
    }
}
