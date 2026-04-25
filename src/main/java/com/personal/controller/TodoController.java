package com.personal.controller;

import com.personal.model.entity.Todo;
import com.personal.model.status.Priority;
import com.personal.model.status.TodoStatus;
import com.personal.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TodoController {

    @Autowired
    private TodoService todoService;

    @GetMapping("/")
    public String showTodoList(Model model) {
        model.addAttribute("todos", todoService.findAll());
        model.addAttribute("todo", new Todo());
        model.addAttribute("priorities", Priority.values());
        model.addAttribute("statuses", TodoStatus.values());
        return "index";
    }

    @GetMapping("/add")
    public String showFormAdd(Model model){
        model.addAttribute("todo", new Todo());
        model.addAttribute("statuses", TodoStatus.values());
        model.addAttribute("priorities", Priority.values());
        return "add";
    }

    @PostMapping("add")
    public String addTodo(@Valid @ModelAttribute("todo") Todo todo, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("statuses", TodoStatus.values());
            model.addAttribute("priorities", Priority.values());
            return "add";
        }
        todoService.save(todo);
        return "redirect:/";
    }

}
