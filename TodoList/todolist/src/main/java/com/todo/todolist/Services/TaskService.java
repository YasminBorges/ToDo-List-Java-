package com.todo.todolist.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todo.todolist.Data.Model.Task;
import com.todo.todolist.Data.Repository.Interfaces.TaskRepository;
import com.todo.todolist.Domain.Dtos.TaskDto;
import com.todo.todolist.Domain.Requests.CheckRequest;
import com.todo.todolist.Domain.Requests.TaskRequest;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    public List<TaskDto> GetAll() {
        List<Task> tasks = taskRepository.findAll();
        if (tasks.isEmpty())
            return null;
        return tasks.stream().map(TaskDto::new).toList();
    }

    public TaskDto GetById(String id) {
        Optional<Task> task = taskRepository.findById(id);
        if (!task.isPresent())
            return null;
        TaskDto taskDto = new TaskDto(task.get());
        return taskDto;
    }

    public String Post(TaskRequest task) {
        Task task1 = new Task(task);
        task1.setIsCompleted(false);
        var save = taskRepository.save(task1);
        return save.getId();
    }

    public Boolean Put(String id, TaskRequest task) {
        Optional<Task> existingTask = taskRepository.findById(id);
        if (!existingTask.isPresent())
            return false;

        Task currentTask = existingTask.get();

        BeanUtils.copyProperties(task, currentTask, "id");

        taskRepository.save(currentTask);
        return true;
    }

    public Boolean Delete(String id) {
        Optional<Task> task = taskRepository.findById(id);
        if (!task.isPresent())
            return false;
        taskRepository.delete(task.get());
        return true;
    }

    public Boolean UpdateCheck(String id, CheckRequest check) {
        Optional<Task> existingTask = taskRepository.findById(id);
        if (!existingTask.isPresent())
            return false;

        Task currentTask = existingTask.get();

        if (check.getIsCompleted() != null) {
            currentTask.setIsCompleted(check.getIsCompleted());
        }

        taskRepository.save(currentTask);
        return true;
    }

}
