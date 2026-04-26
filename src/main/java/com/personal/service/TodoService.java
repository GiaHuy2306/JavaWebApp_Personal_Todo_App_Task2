package com.personal.service;

import com.personal.model.entity.Todo;

import java.util.List;
import java.util.Optional;

public interface TodoService {
    List<Todo> findAll();
    void save(Todo todo);
    void deleteById(Long id);
    Optional<Todo> findById(Long id);
    boolean existsById(Long id);
}
