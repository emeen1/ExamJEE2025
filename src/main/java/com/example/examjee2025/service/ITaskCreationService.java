package com.example.examjee2025.service;

import com.example.examjee2025.dao.entities.Task;

public interface ITaskCreationService {
    public Task createTask(String taskTitle, String username);
}
