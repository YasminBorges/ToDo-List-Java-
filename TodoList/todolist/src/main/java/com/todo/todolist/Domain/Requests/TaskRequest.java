package com.todo.todolist.Domain.Requests;

import java.time.LocalDateTime;

import org.springframework.beans.BeanUtils;

import com.todo.todolist.Data.Model.Task;

public class TaskRequest {
    private String description;
    private LocalDateTime date;
    private String priority;
    private String category;
    private Boolean isCompleted;

    public TaskRequest(String description, LocalDateTime date, String priority, String category, Boolean isCompleted) {
        this.description = description;
        this.date = date;
        this.priority = priority;
        this.category = category;
        this.isCompleted = isCompleted;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Boolean getIsCompleted() {
        return isCompleted;
    }

    public void setIsCompleted(Boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    public TaskRequest(Task task) {
        BeanUtils.copyProperties(task, this);
    }

}
