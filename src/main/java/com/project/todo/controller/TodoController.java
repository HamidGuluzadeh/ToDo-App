package com.project.todo.controller;

import com.project.todo.dto.request.CreateTodoRequest;
import com.project.todo.dto.request.UpdateTodoRequest;
import com.project.todo.dto.response.TodoResponse;
import com.project.todo.service.TodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
@RequiredArgsConstructor
public class TodoController {
    private final TodoService todoService;

    @GetMapping("/all")
    public ResponseEntity<List<TodoResponse>> getAllTodos() {
        List<TodoResponse> todoResponseList = todoService.getAllTodos();
        return new ResponseEntity<>(todoResponseList, HttpStatus.OK);
    }

    @PostMapping("/new")
    public ResponseEntity<TodoResponse> createTodo(@RequestBody @Valid CreateTodoRequest request) {
        TodoResponse todoResponse = todoService.createTodo(request);
        return new ResponseEntity<>(todoResponse, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoResponse> updateTodo(@RequestBody @Valid UpdateTodoRequest request,
                                                   @PathVariable Integer id) {
        TodoResponse todoResponse = todoService.updateTodo(request, id);
        return new ResponseEntity<>(todoResponse, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Integer id) {
        todoService.deleteTodo(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
