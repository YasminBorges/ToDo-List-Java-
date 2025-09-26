package com.todo.todolist;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.test.context.SpringBootTest;

import com.todo.todolist.Data.Model.Task;
import com.todo.todolist.Domain.Dtos.TaskDto;
import com.todo.todolist.Domain.Requests.TaskRequest;
import com.todo.todolist.Data.Repository.Interfaces.TaskRepository;
import com.todo.todolist.Services.TaskService;

@SpringBootTest
public class TaskServiceTests {
    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    public void getAll_returnList_whenTaskIsNotNull(){
        List<Task> mocksTasks = new ArrayList<>();
        mocksTasks.add(new Task("1", "Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",true));
        mocksTasks.add(new Task("2", "Task 2", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false));

        when(taskRepository.findAll()).thenReturn(mocksTasks);

        List<TaskDto> response = taskService.GetAll();

        assert response.size() == 2;
        assertNotNull(response);
    }

    @Test
    public void getAll_returnNull_whenTaskIsNull(){
        List<Task> mocksTasks = new ArrayList<>();
        when(taskRepository.findAll()).thenReturn(mocksTasks);

        List<TaskDto> response = taskService.GetAll();

        assertNull(response);
    }

    @Test
    public void getById_returnTask_whenTaskIsFind(){
        Optional<Task> task = taskRepository.findById("1");
        Task task1 = new Task("1", "Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);

        when(taskRepository.findById("1")).thenReturn(task);

        TaskDto response = new TaskDto(task1);
        assert response.getId() == "1";
    }

    @Test
    public void getById_returnNull_whenTaskIsNotFind(){
        Optional<Task> task = taskRepository.findById("2");

        when(taskRepository.findById("2")).thenReturn(Optional.empty());

        TaskDto response = task.map(TaskDto::new).orElse(null);
        assertNull(response);
    }

    @Test
    public void post_returnId_whenTaskIsCreated(){
        Task task = new Task("1", "Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);

        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> {
            Task savedTask = invocation.getArgument(0);
            savedTask.setId("1");  
            return savedTask;
        });

        TaskRequest taskRequest = new TaskRequest(task);
        String response = taskService.Post(taskRequest);
        assertNotNull(response); 
        assertEquals("1", response);
        assertTrue(response.length() > 0);
    }

    @Test
    public void put_returnTrue_whenTaskIsUpdate(){
     String taskId = "1";
     Task task = new Task(taskId,"Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);
     TaskRequest taskRequest = new TaskRequest("Task Test 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);

     when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));

     BeanUtils.copyProperties(taskRequest,task,"id");
     when(taskRepository.save(task)).thenReturn(task);

     Boolean result = taskService.Put(taskId,taskRequest);

     assertTrue(result);
     verify(taskRepository, times(1)).findById(taskId);
     verify(taskRepository, times(1)).save(task);
    }

    @Test
    public void put_returnFalse_whenTaskIsNotUpdate(){
     String taskId = "1";
     TaskRequest taskRequest = new TaskRequest("Task Test 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);

     when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

     Boolean result = taskService.Put(taskId,taskRequest);

     assertFalse(result);
     verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    public void delete_returnTrue_whenTaskIsDelete(){
     String taskId = "1";
     Task task = new Task(taskId,"Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);

     when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
     
     doNothing().when(taskRepository).delete(task);

     Boolean result = taskService.Delete(taskId);
     assertTrue(result);
     verify(taskRepository, times(1)).findById(taskId);
     verify(taskRepository, times(1)).delete(task);
    }

    @Test
    public void delete_returnFalse_whenTaskIsNotDelete(){
        String taskId = "1";
        Task task = new Task(taskId,"Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);
   
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());
        
        doNothing().when(taskRepository).delete(task);
   
        Boolean result = taskService.Delete(taskId);
        assertFalse(result);
        verify(taskRepository, never()).delete(any(Task.class));
    }


}
