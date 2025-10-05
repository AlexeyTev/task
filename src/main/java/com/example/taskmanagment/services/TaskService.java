package com.example.taskmanagment.services;

import com.example.taskmanagment.DTOs.TaskRequest;
import com.example.taskmanagment.DTOs.TaskResponse;
import com.example.taskmanagment.DTOs.TaskSummaryResponse;
import com.example.taskmanagment.DTOs.TaskUpdateRequest;
import com.example.taskmanagment.TaskStatus;
import com.example.taskmanagment.entities.Task;

import java.time.LocalDate;
import java.util.List;

public interface TaskService {
    public TaskResponse createTask (TaskRequest taskRequest);
    public TaskResponse getTaskById (Long id);
    public List<TaskResponse> getAllTasks();
    public TaskResponse updateTask (Long id, TaskRequest taskUpdateRequest);
    public void deleteTask(Long id);
    public List<TaskResponse> getTasksByStatus (TaskStatus status);

    public List<TaskResponse> getOverDueTasks(LocalDate date, TaskStatus status);

    public TaskResponse markTaskAsDone(Long id);

    List<TaskSummaryResponse> getAllTasksSummary();
    public TaskResponse updateTask(TaskUpdateRequest updateRequest);
}
