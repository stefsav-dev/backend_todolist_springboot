package com.example.todolist.service;

import com.example.todolist.dto.TodoRequest;
import com.example.todolist.dto.TodoResponse;
import java.util.List;

public interface TodoService {
    List<TodoResponse> getAllTodos();
    TodoResponse getTodoById(Long id);
    TodoResponse createTodo(TodoRequest todoRequest);
    TodoResponse updateTodo(Long id, TodoRequest todoRequest);
    void deleteTodo(Long id);
    TodoResponse toggleComplete(Long id);
    List<TodoResponse> getCompletedTodos();
    List<TodoResponse> getPendingTodos();
    List<TodoResponse> searchTodos(String keyword);
}