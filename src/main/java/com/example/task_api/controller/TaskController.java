package com.example.task_api.controller;

import java.util.List;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.task_api.DTOs.TaskDTO;
import com.example.task_api.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private TaskService taskService;

    TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Get all tasks
    @GetMapping
    public ResponseEntity<List<TaskDTO>> getAllTasks() {        
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    // Create a task
    @PostMapping
    public ResponseEntity<TaskDTO> createTask(@Valid @RequestBody TaskDTO newTaskDto) {
        
        TaskDTO cretedTaskDto = taskService.createTask(newTaskDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cretedTaskDto);
    }

    @GetMapping("/{id}") 
    public ResponseEntity<TaskDTO> getTaskById(@PathVariable Long id) {
            
        TaskDTO task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);

    }

    @PutMapping("/{id}") 
    public ResponseEntity<TaskDTO> updateTask(@PathVariable Long id, @Valid @RequestBody TaskDTO updatedTaskDto) {
            
        TaskDTO task = taskService.updateTask(id, updatedTaskDto);
        return ResponseEntity.ok(task);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

}
