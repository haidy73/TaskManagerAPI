package com.example.task_api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.task_api.entity.Task;
import com.example.task_api.DTOs.*;
import com.example.task_api.repository.TaskRepository;

@Service
public class TaskService {
    
    private TaskRepository taskRepository;

    TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Get All Tasks
    public List<TaskDTO> getAllTasks() {
        
        List<Task> tasks = taskRepository.findAll();
        
        return tasks.stream()
                .map(task -> new TaskDTO(
                    task.getTitle(),
                    task.getDescription(),
                    task.isCompleted(),
                    task.getDueDate()
                ))
                .toList();
    }

    // Create Task
    public TaskDTO createTask(TaskDTO newTaskDto) {
        
        Task newTask = new Task();

        newTask.setTitle(newTaskDto.title());
        newTask.setDescription(newTaskDto.description());
        newTask.setCompleted(newTaskDto.isCompleted());
        newTask.setDueDate(newTaskDto.dueDate());

        Task savedTask = taskRepository.save(newTask);

        return new TaskDTO(
            savedTask.getTitle(),
            savedTask.getDescription(),
            savedTask.isCompleted(),
            savedTask.getDueDate()
        );
    }

    // Get Task By ID
    public TaskDTO getTaskById(Long id) {

        return taskRepository.findById(id)
            .map(task -> new TaskDTO(
                task.getTitle(),
                task.getDescription(),
                task.isCompleted(),
                task.getDueDate()
            ))
            .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

    }

    // Update a task
    public TaskDTO updateTask(Long id, TaskDTO updatedTaskDto) {

        Task oldTask = taskRepository.findById(id)
                            .orElseThrow(() -> new RuntimeException("Cannot update. Task with ID " + id + " not found."));

        oldTask.setTitle(updatedTaskDto.title());
        oldTask.setDescription(updatedTaskDto.description());
        oldTask.setDueDate(updatedTaskDto.dueDate());
        oldTask.setCompleted(updatedTaskDto.isCompleted());

        Task updatedTask = taskRepository.save(oldTask);
        
        return new TaskDTO(
            updatedTask.getTitle(),
            updatedTask.getDescription(),
            updatedTask.isCompleted(),
            updatedTask.getDueDate()
        );
    }

    // Deletes a task
    public void deleteTask(Long id) {

        Task task = taskRepository.findById(id)
                            .orElseThrow(() -> new RuntimeException("Cannot Delete. Task with ID " + id + " not found."));;
        
        taskRepository.delete(task);
    }


}
