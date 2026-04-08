package com.todo.app.service;

import com.todo.app.model.Priority;
import com.todo.app.dto.TodoRequest;
import com.todo.app.dto.TodoResponse;

import java.util.List;


public interface TodoService {

    List<TodoResponse> getAllTodos();

    TodoResponse getTodoById(Long id);

    TodoResponse createTodo(TodoRequest request);

    TodoResponse updateTodo(Long id, TodoRequest request);

    void deleteTodo(Long id);

    TodoResponse toggleComplete(Long id);

    List<TodoResponse> getTodosByStatus(boolean completed);

    List<TodoResponse> getTodosByPriority(Priority priority);

    List<TodoResponse> searchTodos(String keyword);
}
