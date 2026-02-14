package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.Taskrequest;
import com.example.taskmanagement.dto.Taskresponse;
import com.example.taskmanagement.exception.ResourceNotFoundException;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.model.Task.TaskStatus;
import com.example.taskmanagement.model.Task.TaskPriority;
import com.example.taskmanagement.model.User;
import com.example.taskmanagement.repository.Taskrepository;
import com.example.taskmanagement.repository.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {
    
    @Autowired
    private Taskrepository taskRepository;
    
    @Autowired
    private Userrepository userRepository;
    
    private User getCurrentUser() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        return userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
    
    public Taskresponse createTask(Taskrequest taskRequest) {
        User user = getCurrentUser();
        
        Task task = new Task();
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setStatus(taskRequest.getStatus() != null ? taskRequest.getStatus() : TaskStatus.TODO);
        task.setPriority(taskRequest.getPriority() != null ? taskRequest.getPriority() : TaskPriority.MEDIUM);
        task.setDueDate(taskRequest.getDueDate());
        task.setUser(user);
        
        Task savedTask = taskRepository.save(task);
        return Taskresponse.fromTask(savedTask);
    }
    
    public List<Taskresponse> getAllTasks() {
        User user = getCurrentUser();
        List<Task> tasks = taskRepository.findByUserId(user.getId());
        return tasks.stream()
                .map(Taskresponse::fromTask)
                .collect(Collectors.toList());
    }
    
    public Taskresponse getTaskById(Long id) {
        User user = getCurrentUser();
        Task task = taskRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        return Taskresponse.fromTask(task);
    }
    
    public List<Taskresponse> getTasksByStatus(TaskStatus status) {
        User user = getCurrentUser();
        List<Task> tasks = taskRepository.findByUserIdAndStatus(user.getId(), status);
        return tasks.stream()
                .map(Taskresponse::fromTask)
                .collect(Collectors.toList());
    }
    
    public List<Taskresponse> getTasksByPriority(TaskPriority priority) {
        User user = getCurrentUser();
        List<Task> tasks = taskRepository.findByUserIdAndPriority(user.getId(), priority);
        return tasks.stream()
                .map(Taskresponse::fromTask)
                .collect(Collectors.toList());
    }
    
    public Taskresponse updateTask(Long id, Taskrequest taskRequest) {
        User user = getCurrentUser();
        Task task = taskRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        
        if (taskRequest.getTitle() != null) {
            task.setTitle(taskRequest.getTitle());
        }
        if (taskRequest.getDescription() != null) {
            task.setDescription(taskRequest.getDescription());
        }
        if (taskRequest.getStatus() != null) {
            task.setStatus(taskRequest.getStatus());
        }
        if (taskRequest.getPriority() != null) {
            task.setPriority(taskRequest.getPriority());
        }
        if (taskRequest.getDueDate() != null) {
            task.setDueDate(taskRequest.getDueDate());
        }
        
        Task updatedTask = taskRepository.save(task);
        return Taskresponse.fromTask(updatedTask);
    }
    
    @Transactional
    public void deleteTask(Long id) {
        User user = getCurrentUser();
        Task task = taskRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        taskRepository.delete(task);
    }
}