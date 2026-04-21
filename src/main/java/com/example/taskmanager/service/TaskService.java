package com.example.taskmanager.service;

import com.example.taskmanager.dto.*;
import com.example.taskmanager.model.*;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.Map;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional
    public Task createTask(Long userId, TaskRequest request) {
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus())
                .priority(request.getPriority())
                .dueDate(request.getDueDate())
                .user(User.builder().id(userId).build())
                .build();
        return taskRepository.save(task);
    }

    @Transactional
    public Task updateTask(Long taskId, Long userId, TaskRequest request) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found"));
        if (!task.getUser().getId().equals(userId)) throw new RuntimeException("Unauthorized");
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());
        return taskRepository.save(task);
    }

    @Transactional
    public void deleteTask(Long taskId, Long userId) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found"));
        if (!task.getUser().getId().equals(userId)) throw new RuntimeException("Unauthorized");
        taskRepository.delete(task);
    }

    public Page<Task> getUserTasks(Long userId, TaskStatus status, TaskPriority priority, String search, 
Pageable pageable) {
        return taskRepository.searchTasks(userId, status, priority, search, pageable);
    }

    public DashboardStatsDTO getDashboardStats(Long userId) {
        long total = taskRepository.countByUserId(userId);
        Map<TaskStatus, Long> byStatus = new HashMap<>();
        for (TaskStatus s : TaskStatus.values()) {
            byStatus.put(s, taskRepository.countByUserIdAndStatus(userId, s));
        }
        Map<TaskPriority, Long> byPriority = new HashMap<>();
        for (TaskPriority p : TaskPriority.values()) {
            byPriority.put(p, 0L);
        }
        return new DashboardStatsDTO(total, byStatus, byPriority);
    }
}
