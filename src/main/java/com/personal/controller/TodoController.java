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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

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
        return "form";
    }

    @PostMapping("add")
    public String addTodo(@Valid @ModelAttribute("todo") Todo todo, BindingResult result, Model model, RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("statuses", TodoStatus.values());
            model.addAttribute("priorities", Priority.values());
            return "form";
        }
        todoService.save(todo);
        redirectAttributes.addFlashAttribute("message", "Lưu thành công!");
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable ("id") Long id,
                       Model model,
                       RedirectAttributes redirectAttributes) {

        Optional<Todo> optional = todoService.findById(id);

        if (optional.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "Không tìm thấy!");
            return "redirect:/";
        }

        model.addAttribute("todo", optional.get());
        model.addAttribute("statuses", TodoStatus.values());
        model.addAttribute("priorities", Priority.values());

        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id,
                         RedirectAttributes redirectAttributes) {

        if (!todoService.existsById(id)) {
            redirectAttributes.addFlashAttribute("message", "Không tồn tại!");
            return "redirect:/";
        }

        todoService.deleteById(id);

        redirectAttributes.addFlashAttribute("message", "Xóa thành công!");
        return "redirect:/";
    }

}
