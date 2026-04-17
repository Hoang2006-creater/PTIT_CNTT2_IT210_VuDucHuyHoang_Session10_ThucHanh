package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskController {
    List<TaskItem> tasks = new ArrayList<TaskItem>();
    public TaskController() {
        tasks.add(new TaskItem("1", "task1", LocalDate.now(), "HIGH"));
        tasks.add(new TaskItem("2", "task2", LocalDate.now(), "LOW"));
    }
    @GetMapping("/tasks")
    public String getTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }
    @GetMapping("/task-form")
    public String getTaskForm(Model model) {
        model.addAttribute("task", new TaskItem());
        return "task-form";
    }
    @PostMapping("/task-form")
    public String saveTask(@Valid @ModelAttribute("task") TaskItem task, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("task", task);
            return "task-form";
        }
        return "redirect:/tasks";
    }
}