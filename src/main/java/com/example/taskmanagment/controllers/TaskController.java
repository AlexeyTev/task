package com.example.taskmanagment.controllers;


import com.example.taskmanagment.DTOs.*;
import com.example.taskmanagment.TaskStatus;
import com.example.taskmanagment.services.TaskService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;
    public TaskController(TaskService taskService)
    {this.taskService = taskService;}

    @PostMapping("/add")
    public ResponseEntity<TaskResponse> addTask(@RequestBody TaskRequest taskRequest){
        TaskResponse created = taskService.createTask(taskRequest);
        ResponseEntity<TaskResponse> result;
        if (created != null){
            result = ResponseEntity.ok(created);
        }else result = ResponseEntity.badRequest().build();
        return result;
    }
    @PutMapping("/update")
    public ResponseEntity<TaskResponse> updateTask(@RequestParam Long id,@RequestBody TaskRequest taskUpdateRequest){
        TaskResponse updated = taskService.updateTask(id, taskUpdateRequest);
        ResponseEntity<TaskResponse>result;
        if (updated != null){
            result = ResponseEntity.ok(updated);
        }else result = ResponseEntity.badRequest().build();

        return result;
    }
    @PutMapping("/update-part")
    public ResponseEntity<TaskResponse> updateTask(@Valid @RequestBody TaskUpdateRequest updateRequest){
        return ResponseEntity.ok(taskService.updateTask(updateRequest));
    }

    @DeleteMapping("/delete")
    public ResponseEntity deleteTask (@RequestParam Long id){
        taskService.deleteTask(id);
        return ResponseEntity.ok().body("Item with id: " + id + " deleted successfully");
    }
    @GetMapping("/get-task")
    public ResponseEntity<TaskResponse> getTaskById(@RequestParam Long id){
        TaskResponse taskResponse = taskService.getTaskById(id);
        ResponseEntity <TaskResponse> result;
        if (taskResponse != null){
            result = ResponseEntity.ok(taskResponse);
        }else result = ResponseEntity.notFound().build();
        return result;
    }
    @GetMapping("/get-all-tasks")
    public ResponseEntity<List<TaskResponse>> getAllTasks(){
        return ResponseEntity.ok(taskService.getAllTasks());
    }
    @GetMapping("/get-by-status")
    public ResponseEntity<List<TaskResponse>> getTasksByStatus(@RequestParam TaskStatus status){
        return ResponseEntity.ok(taskService.getTasksByStatus(status));
    }
    @GetMapping("/get-overdue-tasks")
    public ResponseEntity<List<TaskResponse>>getOverDueTasks(@RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date, @RequestParam TaskStatus status){
        return ResponseEntity.ok(taskService.getOverDueTasks(date, status));
    }
    @PutMapping("/mark-task-as-done")
    public ResponseEntity<TaskResponse> markTaskAsDone(@RequestParam Long id){
        return ResponseEntity.ok(taskService.markTaskAsDone(id));
    }
    @GetMapping("/summary")
    public ResponseEntity<List<TaskSummaryResponse>>tasksSummary(){
        List<TaskSummaryResponse> summaryResponses = taskService.getAllTasksSummary();
        return ResponseEntity.ok(summaryResponses);
    }
}
