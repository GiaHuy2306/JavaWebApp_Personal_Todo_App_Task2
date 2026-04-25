package com.personal.service;

import com.personal.model.entity.Todo;

import java.util.List;

public interface TodoService {
    List<Todo> findAll();
    void save(Todo todo);
}
