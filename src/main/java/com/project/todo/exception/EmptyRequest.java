package com.project.todo.exception;

public class EmptyRequest extends RuntimeException {
    public EmptyRequest(String message) {
        super(message);
    }
}
