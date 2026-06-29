package com.project.todo.service;

import com.project.todo.dto.request.CreateTodoRequest;
import com.project.todo.dto.request.UpdateTodoRequest;
import com.project.todo.dto.response.TodoResponse;
import com.project.todo.entity.TodoEntity;

import java.time.Instant;

public class MockData {
    public static CreateTodoRequest createTodoRequest() {
        return CreateTodoRequest.builder()
                .title("title")
                .description("description")
                .build();
    }

    public static UpdateTodoRequest updateTodoRequest() {
        return UpdateTodoRequest.builder()
                .title("title")
                .description("description")
                .completed(true)
                .build();
    }

    public static TodoResponse todoResponse() {
        return TodoResponse.builder()
                .title("title")
                .description("description")
                .completed(false)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }

    public static TodoEntity todoEntity() {
        return TodoEntity.builder()
                .id(1)
                .title("title")
                .description("description")
                .completed(false)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }
}
