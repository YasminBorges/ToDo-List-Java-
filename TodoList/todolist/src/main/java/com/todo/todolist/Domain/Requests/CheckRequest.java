package com.todo.todolist.Domain.Requests;

import org.springframework.beans.BeanUtils;

import com.todo.todolist.Data.Model.Task;

public class CheckRequest {
    private Boolean isCompleted;

    public CheckRequest(Boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    public CheckRequest() {
       
    }

    public Boolean getIsCompleted() {
        return isCompleted;
    }

    public void setIsCompleted(Boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    public CheckRequest(Task task) {
        BeanUtils.copyProperties(task, this);
    }
    
}
