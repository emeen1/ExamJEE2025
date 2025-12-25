package com.example.examjee2025.web;

import com.example.examjee2025.service.ITaskCreationService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@AllArgsConstructor


public class TaskController {

    private ITaskCreationService iTaskCreationService;

    @PostMapping("/task/create")
    public String createTask(@RequestParam("title") String title,
                             @RequestParam("username") String username) {

        iTaskCreationService.createTask(title, username);
        return "success";

    }

    @GetMapping("/task/")
    public String showCreateForm() {
        return "createTask";
    }
}
