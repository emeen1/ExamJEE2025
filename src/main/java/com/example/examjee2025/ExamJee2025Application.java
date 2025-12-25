package com.example.examjee2025;

import com.example.examjee2025.dao.repositories.TaskRepository;
import com.example.examjee2025.web.TaskController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.core.userdetails.User;

@SpringBootApplication
public class ExamJee2025Application implements CommandLineRunner {
    @Autowired

    public static void main(String[] args) {
        SpringApplication.run(ExamJee2025Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

    }
}
