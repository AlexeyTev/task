package com.example.taskmanagment.services;

import com.example.taskmanagment.DTOs.TaskRequest;
import com.example.taskmanagment.DTOs.TaskResponse;
import com.example.taskmanagment.DTOs.TaskSummaryResponse;
import com.example.taskmanagment.DTOs.TaskUpdateRequest;
import com.example.taskmanagment.TaskStatus;
import com.example.taskmanagment.entities.Task;
import com.example.taskmanagment.exceptions.ResourceNotFoundException;
import com.example.taskmanagment.repositories.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService{
    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }
    @Override
    public TaskResponse createTask(TaskRequest taskRequest) {
        Task task = new Task();
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setStatus(taskRequest.getStatus());
        task.setDueDate(taskRequest.getDueDate());

        task = taskRepository.save(task);

        return new TaskResponse(task);
    }

    @Override
    public TaskResponse getTaskById(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task with the ID: " + id + " not found"));
        return new TaskResponse(task);
    }

    @Override
    public List<TaskResponse> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        List<TaskResponse>allTasks = new ArrayList<>();
        if (!tasks.isEmpty()) {
            for (Task t : tasks) {
                allTasks.add(new TaskResponse(t));
            }
        }
        return allTasks;
    }

    @Override
    public TaskResponse updateTask(Long id, TaskRequest taskUpdateRequest) {
        Task task = taskRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Task with the ID: " + id + " not found"));
        task.setTitle(taskUpdateRequest.getTitle());
        task.setDescription(taskUpdateRequest.getDescription());
        task.setStatus(taskUpdateRequest.getStatus());
        task.setDueDate(taskUpdateRequest.getDueDate());

        return new TaskResponse(taskRepository.save(task));
    }

    @Override
    public void deleteTask(Long id) {
        if (taskRepository.existsById(id)){
        taskRepository.deleteById(id);}
        else throw new ResourceNotFoundException("Task with id:" + id + "not found");
    }

    @Override
    public List<TaskResponse> getTasksByStatus(TaskStatus status) {
        List<TaskResponse>tasks = taskRepository.findByStatus(status).stream().map(task -> new TaskResponse(task)).toList();
        return tasks;
    }

    @Override
    public List<TaskResponse> getOverDueTasks(LocalDate date, TaskStatus status) {
        return taskRepository.findOverdueTasks(date, status).stream().map(task -> new TaskResponse(task
        )).toList();
    }

    @Override
    public TaskResponse markTaskAsDone(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Not found: " + id));
        task.setStatus(TaskStatus.COMPLETED);
            return new TaskResponse(taskRepository.save(task));
    }

    @Override
    public List<TaskSummaryResponse> getAllTasksSummary() {
        return taskRepository.findAll().stream().map(task -> new TaskSummaryResponse(task)).toList();
    }

    @Override
    public TaskResponse updateTask(TaskUpdateRequest updateRequest) {

        Task task = taskRepository.findById(updateRequest.getId()).orElseThrow(()->new ResourceNotFoundException("Not found task with: " + updateRequest.getId()));
        if (updateRequest.getTitle() != null) {
            task.setTitle(updateRequest.getTitle());
        }
        if (updateRequest.getDescription() != null) {
            task.setDescription(updateRequest.getDescription());
        }
        if (updateRequest.getStatus() != null) {
            task.setStatus(updateRequest.getStatus());
        }
        if (updateRequest.getDueDate() != null) {
            task.setDueDate(updateRequest.getDueDate());
        }
        return new TaskResponse(taskRepository.save(task));
    }
}
