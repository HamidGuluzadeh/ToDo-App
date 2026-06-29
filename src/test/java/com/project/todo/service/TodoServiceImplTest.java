package com.project.todo.service;

import com.project.todo.dto.request.CreateTodoRequest;
import com.project.todo.dto.request.UpdateTodoRequest;
import com.project.todo.dto.response.TodoResponse;
import com.project.todo.entity.TodoEntity;
import com.project.todo.exception.EmptyRequest;
import com.project.todo.exception.TodoNotFound;
import com.project.todo.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoServiceImplTest {
    @Mock
    TodoRepository todoRepository;

    @InjectMocks
    TodoServiceImpl todoServiceImpl;

    CreateTodoRequest createTodoRequest;
    CreateTodoRequest emptyCreateRequest;
    UpdateTodoRequest updateTodoRequest;
    UpdateTodoRequest emptyUpdateRequest;
    TodoResponse todoResponse;
    TodoEntity todoEntity;

    @BeforeEach
    void setUp() {
        createTodoRequest = MockData.createTodoRequest();
        emptyCreateRequest = null;
        updateTodoRequest = MockData.updateTodoRequest();
        emptyUpdateRequest = null;
        todoResponse = MockData.todoResponse();
        todoEntity = MockData.todoEntity();
    }

    @Test
    void testWhenGetAllTodos() {
        List<TodoEntity> todoEntityList = List.of(todoEntity);
        when(todoRepository.findAll()).thenReturn(todoEntityList);

        List<TodoResponse> result = todoServiceImpl.getAllTodos();

        assertNotNull(result);
        assertEquals(result.size(), todoEntityList.size());

        verify(todoRepository).findAll();
    }

    @Test
    void testWhenCreateTodoSuccessful() {
        when(todoRepository.save(any(TodoEntity.class))).thenReturn(todoEntity);

        TodoResponse result = todoServiceImpl.createTodo(createTodoRequest);

        assertNotNull(result);

        verify(todoRepository).save(any(TodoEntity.class));
    }

    @Test
    void testWhenCreateTodoEmptyRequest() {
        assertThrows(EmptyRequest.class, () -> todoServiceImpl.createTodo(emptyCreateRequest));

        verify(todoRepository, never()).save(any(TodoEntity.class));
    }

    @Test
    void testWhenUpdateTodoSuccessful() {
        when(todoRepository.findById(anyInt())).thenReturn(Optional.of(todoEntity));
        when(todoRepository.save(any(TodoEntity.class))).thenReturn(todoEntity);

        TodoResponse result = todoServiceImpl.updateTodo(updateTodoRequest, anyInt());

        assertNotNull(result);

        verify(todoRepository).findById(anyInt());
        verify(todoRepository).save(any(TodoEntity.class));
    }

    @Test
    void testWhenUpdateTodoNotFound() {
        when(todoRepository.findById(anyInt())).thenReturn(Optional.empty());

        assertThrows(TodoNotFound.class, () -> todoServiceImpl.updateTodo(updateTodoRequest, anyInt()));

        verify(todoRepository).findById(anyInt());
        verify(todoRepository, never()).save(any(TodoEntity.class));
    }

    @Test
    void testWhenUpdateTodoEmptyRequest() {
        when(todoRepository.findById(anyInt())).thenReturn(Optional.of(todoEntity));

        assertThrows(EmptyRequest.class, () -> todoServiceImpl.updateTodo(emptyUpdateRequest, anyInt()));

        verify(todoRepository).findById(anyInt());
        verify(todoRepository, never()).save(any(TodoEntity.class));
    }

    @Test
    void testWhenDeleteTodoSuccessful() {
        when(todoRepository.existsById(anyInt())).thenReturn(true);
        doNothing().when(todoRepository).deleteById(anyInt());

        todoServiceImpl.deleteTodo(anyInt());

        verify(todoRepository).existsById(anyInt());
        verify(todoRepository).deleteById(anyInt());
    }

    @Test
    void testWhenDeleteTodoNotFound() {
        when(todoRepository.existsById(anyInt())).thenReturn(false);

        assertThrows(TodoNotFound.class, () -> todoServiceImpl.deleteTodo(anyInt()));

        verify(todoRepository).existsById(anyInt());
        verify(todoRepository, never()).deleteById(anyInt());
    }
}