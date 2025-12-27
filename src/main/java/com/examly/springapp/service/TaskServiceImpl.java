package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Task;
import com.examly.springapp.repository.TaskRepository;

import lombok.NonNull;

@Service
public class TaskServiceImpl implements TaskService {
 @Autowired
 private TaskRepository taskRepository;
 @Override
 public Task getTaskByTask(long id){
    return taskRepository.findById(id).orElse(null);
 }    
 @Override
  @NonNull  
 public Task createTask( @NonNull Task task){
    return taskRepository.save(task);
 }
 @Override
 public List<Task> getAllTasks(){
   return taskRepository.findAll();  
 }
 @Override
 public Task updateTaskById(Long id,Task task){
   Optional<Task>existingTask = taskRepository.findById(id);
   if(existingTask.isPresent()){
      Task isTask = existingTask.get();
      isTask.setTitle(task.getTitle());
      isTask.setDescription(task.getDescription());
      isTask.setDueDate(task.getDueDate());
      isTask.setPriority(task.getPriority());
      isTask.setStatus(task.getStatus());
      return taskRepository.save(isTask);

   }
   return null;
 }
 @Override
 public void  deleteTaskById(Long id){
   taskRepository.deleteById(id);
 }
 
 @Override
 public Task updateTaskStatus(Long id, String status) {
     Optional<Task> existingTask = taskRepository.findById(id);
     if (existingTask.isPresent()) {
         Task task = existingTask.get();
         task.setStatus(status);
         return taskRepository.save(task);
     }
     return null;
 }
 
 @Override
 public List<Task> getTasksByUser(Long userId) {
     return taskRepository.findByCreatedById(userId);
 }
 
 @Override
 public List<Task> getTasksByStatus(String status) {
     return taskRepository.findByStatus(status);
 }
}
