package com.example.taskmanager.dto;

import com.example.taskmanager.model.TaskStatus;
import com.example.taskmanager.model.TaskPriority;
import java.util.Map;

public class DashboardStatsDTO {
    private long totalTasks;
    private Map<TaskStatus, Long> tasksByStatus;
    private Map<TaskPriority, Long> tasksByPriority;

    public DashboardStatsDTO(long totalTasks, Map<TaskStatus, Long> tasksByStatus, Map<TaskPriority, Long> 
tasksByPriority) {
        this.totalTasks = totalTasks;
        this.tasksByStatus = tasksByStatus;
        this.tasksByPriority = tasksByPriority;
    }

    public long getTotalTasks() { return totalTasks; }
    public void setTotalTasks(long totalTasks) { this.totalTasks = totalTasks; }
    public Map<TaskStatus, Long> getTasksByStatus() { return tasksByStatus; }
    public void setTasksByStatus(Map<TaskStatus, Long> tasksByStatus) { this.tasksByStatus = tasksByStatus; 
}
    public Map<TaskPriority, Long> getTasksByPriority() { return tasksByPriority; }
    public void setTasksByPriority(Map<TaskPriority, Long> tasksByPriority) { this.tasksByPriority = 
tasksByPriority; }
}
