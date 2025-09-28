package com.ty.to_do_list;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final UserRepository userRepository;

    public TaskController(TaskService taskService, UserRepository userRepository) {
        this.taskService = taskService;
        this.userRepository = userRepository;
    }

    // Display tasks with optional search
    @GetMapping
    public String tasks(@RequestParam(value = "search", required = false) String search,
                        Model model, Authentication auth) {

        User user = userRepository.findByUsername(auth.getName());
        List<Task> tasks;

        if (search != null && !search.isEmpty()) {
            tasks = taskService.searchTasks(user, search);
        } else {
            tasks = taskService.getTasksByUser(user);
        }

        model.addAttribute("tasks", tasks);
        model.addAttribute("search", search != null ? search : "");
        return "tasks";
    }

    // Show add task form
    @GetMapping("/add")
    public String addForm(Task task) {
        return "add-task";
    }

    // Add new task
    @PostMapping("/add")
    public String add(Task task, Authentication auth) {
        User user = userRepository.findByUsername(auth.getName());
        task.setUser(user);
        taskService.save(task);
        return "redirect:/tasks";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Task task = taskService.getTaskById(id)
                               .orElseThrow(() -> new IllegalArgumentException("Invalid task Id:" + id));
        model.addAttribute("task", task);
        return "edit-task";
    }

    // Update task
    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Task updatedTask) {
        Task task = taskService.getTaskById(id)
                               .orElseThrow(() -> new IllegalArgumentException("Invalid task Id:" + id));
        task.setDescription(updatedTask.getDescription());
        taskService.save(task);
        return "redirect:/tasks";
    }

    // Delete task
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        taskService.delete(id);
        return "redirect:/tasks";
    }

    // Mark task as completed
    @PostMapping("/complete/{id}")
    public String complete(@PathVariable Long id) {
        taskService.markCompleted(id);
        return "redirect:/tasks";
    }
}