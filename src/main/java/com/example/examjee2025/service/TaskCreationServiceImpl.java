package com.example.examjee2025.service;

import com.example.examjee2025.dao.entities.Task;
import com.example.examjee2025.dao.entities.User;
import com.example.examjee2025.dao.repositories.TaskRepository;
import com.example.examjee2025.dao.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaskCreationServiceImpl implements ITaskCreationService {

    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public Task createTask(String taskTitle, String username) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            System.out.println("Utilisateur non trouvé");
        }

        Task task = new Task();
        task.setTitle(taskTitle);
        task.setUser(user);
        return taskRepository.save(task);
    }
}
