package com.project.todo.service;

import com.project.todo.dto.request.CreateTodoRequest;
import com.project.todo.dto.request.UpdateTodoRequest;
import com.project.todo.dto.response.TodoResponse;
import com.project.todo.entity.TodoEntity;
import com.project.todo.exception.EmptyRequest;
import com.project.todo.exception.TodoNotFound;
import com.project.todo.repository.TodoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements TodoService {
    private final TodoRepository todoRepository;

    @Override
    public List<TodoResponse> getAllTodos() {
        List<TodoEntity> todoEntityList = todoRepository.findAll();

        List<TodoResponse> todoResponseList = new ArrayList<>();

        for (TodoEntity todoEntity : todoEntityList) {
            TodoResponse todoResponse = TodoResponse.builder()
                    .title(todoEntity.getTitle())
                    .description(todoEntity.getDescription())
                    .completed(todoEntity.getCompleted())
                    .createdAt(todoEntity.getCreatedAt())
                    .updatedAt(todoEntity.getUpdatedAt())
                    .build();

            todoResponseList.add(todoResponse);
        }

        return todoResponseList;
    }

    @Override
    @Transactional
    public TodoResponse createTodo(CreateTodoRequest request) {
        if (Objects.isNull(request)) {
            throw new EmptyRequest("Request data cannot be empty!");
        }

        TodoEntity todoEntity = TodoEntity.builder()
                .title(request.title())
                .description(request.description())
                .completed(false)
                .build();

        TodoEntity savedTodoEntity = todoRepository.save(todoEntity);

        return TodoResponse.builder()
                .title(savedTodoEntity.getTitle())
                .description(savedTodoEntity.getDescription())
                .completed(savedTodoEntity.getCompleted())
                .createdAt(savedTodoEntity.getCreatedAt())
                .updatedAt(savedTodoEntity.getUpdatedAt())
                .build();
    }

    @Override
    @Transactional
    public TodoResponse updateTodo(UpdateTodoRequest request, Integer id) {
        TodoEntity todoEntity = todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFound("Todo not found! ID: " + id));

        if (Objects.isNull(request)) {
            throw new EmptyRequest("Request data cannot be empty!");
        }

        if (!Objects.isNull(request.title())) {
            todoEntity.setTitle(request.title());
        } if (!Objects.isNull(request.description())) {
            todoEntity.setDescription(request.description());
        } if (!Objects.isNull(request.completed())) {
            todoEntity.setCompleted(request.completed());
        }

        TodoEntity savedTodoEntity = todoRepository.save(todoEntity);

        return TodoResponse.builder()
                .title(savedTodoEntity.getTitle())
                .description(savedTodoEntity.getDescription())
                .completed(savedTodoEntity.getCompleted())
                .createdAt(savedTodoEntity.getCreatedAt())
                .updatedAt(savedTodoEntity.getUpdatedAt())
                .build();
    }

    @Override
    @Transactional
    public void deleteTodo(Integer id) {
        if (todoRepository.existsById(id)) {
            todoRepository.deleteById(id);
        } else  {
            throw new TodoNotFound("Todo not found! ID: " + id);
        }
    }
}
