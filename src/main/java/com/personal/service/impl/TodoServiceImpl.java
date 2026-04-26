package com.personal.service.impl;

import com.personal.model.entity.Todo;
import com.personal.repository.TodoRepository;
import com.personal.service.TodoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoServiceImpl implements TodoService {
    private final TodoRepository todoRepository;

    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Override
    public List<Todo> findAll() {
        return todoRepository.findAll();
    }

    @Override
    public void save(Todo todo) {
        todoRepository.save(todo);
    }

    @Override
    public Optional<Todo> findById(Long id) {
        return todoRepository.findById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return todoRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        todoRepository.deleteById(id);
    }
}
