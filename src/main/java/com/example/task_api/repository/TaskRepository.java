package com.example.task_api.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.task_api.entity.Task;


@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
}
