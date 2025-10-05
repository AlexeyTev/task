package com.example.taskmanagment.repositories;

import com.example.taskmanagment.TaskStatus;
import com.example.taskmanagment.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
     List<Task> findByStatus(TaskStatus status);
     List<Task> findByTitleContainingIgnoreCase(String keyword);

     @Query("SELECT t FROM Task t WHERE t.dueDate < :date AND t.status != :status")
     List<Task> findOverdueTasks(LocalDate date, TaskStatus status);
}
