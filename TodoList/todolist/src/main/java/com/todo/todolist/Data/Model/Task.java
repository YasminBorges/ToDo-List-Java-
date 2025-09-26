package com.todo.todolist.Data.Model;



import java.time.LocalDateTime;

import org.springframework.beans.BeanUtils;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.todo.todolist.Domain.Dtos.TaskDto;
import com.todo.todolist.Domain.Requests.CheckRequest;
import com.todo.todolist.Domain.Requests.TaskRequest;

import jakarta.validation.constraints.Size;

@Document(collection = "Task")
public class Task {
    @Id
    private String id;

    @Size(max=320)
    private String description;

    private LocalDateTime date;

    @Size(max=30)
    private String priority;
    @Size(max=30)
    private String category;
    private Boolean isCompleted;

    public Task() {
    }

    public Task(String id, String description,LocalDateTime date, String priority, String category,Boolean isCompleted) {
        this.id = id;
        this.description = description;
        this.date = date;
        this.priority = priority;
        this.category = category;
        this.isCompleted = isCompleted;
    }

     public Task(TaskDto task){
        BeanUtils.copyProperties(task, this);
    }

    public Task(TaskRequest task){
        BeanUtils.copyProperties(task, this);
    }

    public Task(CheckRequest task){
        BeanUtils.copyProperties(task, this);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
        this.isCompleted= isCompleted;
    }

}
