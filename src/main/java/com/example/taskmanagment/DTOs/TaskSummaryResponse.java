package com.example.taskmanagment.DTOs;

import com.example.taskmanagment.TaskStatus;
import com.example.taskmanagment.entities.Task;

import java.time.LocalDate;

import static java.time.LocalDate.*;

public class TaskSummaryResponse {
    private Long id;
    private String title;
    private TaskStatus status;
    private boolean overdue;

    public TaskSummaryResponse(Task task) {
        LocalDate now = LocalDate.now();
        this.setId(task.getId());
        this.setTitle(task.getTitle());
        this.setStatus(task.getStatus());
        this.setOverdue(
                task.getDueDate() != null &&
                        task.getDueDate().isBefore(now) &&
                        task.getStatus() != TaskStatus.COMPLETED
        );

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public boolean isOverdue() {
        return overdue;
    }

    public void setOverdue(boolean overdue) {
        this.overdue = overdue;
    }
}
