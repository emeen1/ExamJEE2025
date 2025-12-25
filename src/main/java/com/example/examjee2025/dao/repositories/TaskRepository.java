package com.example.examjee2025.dao.repositories;

import com.example.examjee2025.dao.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,Long> {

}
