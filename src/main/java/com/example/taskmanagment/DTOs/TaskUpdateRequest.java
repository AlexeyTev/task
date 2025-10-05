package com.example.taskmanagment.DTOs;

import com.example.taskmanagment.TaskStatus;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class TaskUpdateRequest {
        private Long id;

        @Size(min = 3, max = 100)
        private String title;

        @Size(max = 500)
        private String description;

        private LocalDate dueDate;

        private TaskStatus status;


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

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public TaskStatus getStatus() {
            return status;
        }

        public void setStatus(TaskStatus status) {
            this.status = status;
        }
    }

