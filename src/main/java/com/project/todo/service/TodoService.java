package com.project.todo.service;

import com.project.todo.dto.request.CreateTodoRequest;
import com.project.todo.dto.request.UpdateTodoRequest;
import com.project.todo.dto.response.TodoResponse;

import java.util.List;

public interface TodoService {

    List<TodoResponse> getAllTodos();

    TodoResponse createTodo(CreateTodoRequest request);

    TodoResponse updateTodo(UpdateTodoRequest request, Integer id);

    void deleteTodo(Integer id);

}
