package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Task;

public interface TaskService {
    Task createTask(Task task);
    Task getTaskByTask(long id);
    List<Task> getAllTasks();
    Task updateTaskById(Long id, Task task);
    void deleteTaskById(Long id);
    Task updateTaskStatus(Long id, String status);
    List<Task> getTasksByUser(Long userId);
    List<Task> getTasksByStatus(String status);
}
