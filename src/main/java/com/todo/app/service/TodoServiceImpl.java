package com.todo.app.service;

import com.todo.app.exception.TodoNotFoundException;
import com.todo.app.model.Priority;
import com.todo.app.model.Todo;
import com.todo.app.dto.TodoRequest;
import com.todo.app.dto.TodoResponse;
import com.todo.app.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Transactional
public class TodoServiceImpl implements TodoService {

    private final TodoRepository todoRepository;

    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }


    @Override
    @Transactional(readOnly = true)
    public List<TodoResponse> getAllTodos() {
        return todoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TodoResponse getTodoById(Long id) {
        Todo todo = findTodoOrThrow(id);
        return mapToResponse(todo);
    }

    @Override
    public TodoResponse createTodo(TodoRequest request) {
        Todo todo = new Todo();
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setCompleted(request.getCompleted() != null ? request.getCompleted() : false);
        todo.setPriority(request.getPriority() != null ? request.getPriority() : Priority.MEDIUM);

        Todo saved = todoRepository.save(todo);
        return mapToResponse(saved);
    }

    @Override
    public TodoResponse updateTodo(Long id, TodoRequest request) {
        Todo todo = findTodoOrThrow(id);

        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());

        if (request.getCompleted() != null) {
            todo.setCompleted(request.getCompleted());
        }
        if (request.getPriority() != null) {
            todo.setPriority(request.getPriority());
        }

        Todo updated = todoRepository.save(todo);
        return mapToResponse(updated);
    }

    @Override
    public void deleteTodo(Long id) {
        Todo todo = findTodoOrThrow(id);
        todoRepository.delete(todo);
    }

    @Override
    public TodoResponse toggleComplete(Long id) {
        Todo todo = findTodoOrThrow(id);
        todo.setCompleted(!todo.isCompleted());
        Todo updated = todoRepository.save(todo);
        return mapToResponse(updated);
    }


    @Override
    @Transactional(readOnly = true)
    public List<TodoResponse> getTodosByStatus(boolean completed) {
        return todoRepository.findByCompleted(completed)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TodoResponse> getTodosByPriority(Priority priority) {
        return todoRepository.findByPriority(priority)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TodoResponse> searchTodos(String keyword) {
        return todoRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private Todo findTodoOrThrow(Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException("Todo not found with id: " + id));
    }

    private TodoResponse mapToResponse(Todo todo) {
        return new TodoResponse(
                todo.getId(),
                todo.getTitle(),
                todo.getDescription(),
                todo.isCompleted(),
                todo.getPriority(),
                todo.getCreatedAt(),
                todo.getUpdatedAt()
        );
    }
}
