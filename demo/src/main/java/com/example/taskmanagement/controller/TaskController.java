package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.MessageResponse;
import com.example.taskmanagement.dto.Taskrequest;
import com.example.taskmanagement.dto.Taskresponse;
import com.example.taskmanagement.model.Task.TaskStatus;
import com.example.taskmanagement.model.Task.TaskPriority;
import com.example.taskmanagement.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*", maxAge = 3600)
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    @PostMapping
    public ResponseEntity<Taskresponse> createTask(@Valid @RequestBody Taskrequest Taskrequest) {
        Taskresponse response = taskService.createTask(Taskrequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Taskresponse>> getAllTasks() {
        List<Taskresponse> tasks = taskService.getAllTasks();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Taskresponse> getTaskById(@PathVariable Long id) {
        Taskresponse task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Taskresponse>> getTasksByStatus(@PathVariable TaskStatus status) {
        List<Taskresponse> tasks = taskService.getTasksByStatus(status);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<Taskresponse>> getTasksByPriority(@PathVariable TaskPriority priority) {
        List<Taskresponse> tasks = taskService.getTasksByPriority(priority);
        return ResponseEntity.ok(tasks);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Taskresponse> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody Taskrequest Taskrequest) {
        Taskresponse response = taskService.updateTask(id, Taskrequest);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok(new MessageResponse("Task deleted successfully"));
    }
}