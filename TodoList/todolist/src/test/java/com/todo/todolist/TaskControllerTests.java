package com.todo.todolist;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;


import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.todo.todolist.API.Controllers.TaskController;
import com.todo.todolist.Domain.Dtos.TaskDto;
import com.todo.todolist.Domain.Requests.TaskRequest;
import com.todo.todolist.Services.TaskService;


@SpringBootTest
public class TaskControllerTests {
    @Mock
    private TaskService taskService;

    @InjectMocks
    private TaskController taskController;

    @Test
    public void getAll_should_returnOk_whenListTasksNoEmpty(){
       List<TaskDto> mocksTasks = new ArrayList<>();
       mocksTasks.add(new TaskDto("1", "Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",true));
       mocksTasks.add(new TaskDto("2", "Task 2", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false));

       when(taskService.GetAll()).thenReturn(mocksTasks);
       ResponseEntity<List<TaskDto>> response = taskController.getAll();

       assert response.getStatusCode() == HttpStatus.OK;
       assert response.getBody() != null;
       assert response.getBody().size() == 2;
    }

    @Test
    public void getAll_should_returnNoContent_whenListTaskIsNull(){
        when(taskService.GetAll()).thenReturn(null);
        ResponseEntity<List<TaskDto>> response = taskController.getAll();

        assert response.getStatusCode() == HttpStatus.NO_CONTENT;
        assert response.getBody() == null;
    }

    @Test
    public void getById_should_returnOk_whenTaskIsFind(){
        TaskDto task = new TaskDto("1", "Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);

        when(taskService.GetById("1")).thenReturn(task);
        ResponseEntity<TaskDto> response = taskController.GetById("1");

        assert response.getStatusCode() == HttpStatus.OK;
        assert response.getBody() != null;
    }

    @Test
    public void getById_should_returnNotFound_whenTaskIsNoFind(){
        TaskDto task = new TaskDto("1", "Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);

        when(taskService.GetById("2")).thenReturn(task);
        ResponseEntity<TaskDto> response = taskController.GetById("1");

        assert response.getStatusCode() == HttpStatus.NOT_FOUND;
        assert response.getBody() == null;
    }

    @Test
    public void post_should_returnBadRequest_whenTaskIsNoSave(){
        TaskRequest task  = new TaskRequest("Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);

        when(taskService.Post(task)).thenReturn(null);
        ResponseEntity<String> response = taskController.Post(task);

        assert response.getStatusCode() == HttpStatus.BAD_REQUEST;
        assert response.getBody() == null;
    }

    @Test
    public void post_should_returnCreated_whenTaskIsSave(){
        TaskRequest task = new TaskRequest("Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);
        String taskId = "12a";

        when(taskService.Post(any(TaskRequest.class))).thenReturn(taskId);

        URI location = ServletUriComponentsBuilder
                        .fromCurrentRequest()
                        .path("/{id}")
                        .buildAndExpand(taskId)
                        .toUri();

        ResponseEntity<String> response = taskController.Post(task);

        assert response.getStatusCode() == HttpStatus.CREATED;
        assert response.getHeaders().getLocation().equals(location);

    }

    @Test
    public void put_should_returnNotFound_whenTaskIsNoFind(){
        TaskRequest task = new TaskRequest("Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);
        String taskId = "12a";

        when(taskService.Put(taskId, task)).thenReturn(false);
        ResponseEntity<Boolean> response = taskController.Put(taskId, task);

        assert response.getStatusCode() == HttpStatus.NOT_FOUND;
        assert response.getBody() == null;
    }

    @Test
    public void put_should_returnBadRequest_whenTaskIsNoUpdate(){
        TaskRequest task = new TaskRequest(null, LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);
        String taskId = "12a";

        when(taskService.Put(taskId,task)).thenReturn(null);
        ResponseEntity<Boolean> response = taskController.Put(taskId,task);

        assert response.getStatusCode() == HttpStatus.BAD_REQUEST;
        assert response.getBody() == null;
    }

    @Test
    public void put_shoud_returnOk_whenTaskIsUpdate(){
        TaskRequest task = new TaskRequest("Task 1", LocalDateTime.of(2023, 6, 1, 10, 0), "High", "Work",false);
        String taskId = "12a";

        when(taskService.Put(taskId,task)).thenReturn(true);
        ResponseEntity<Boolean> response = taskController.Put(taskId,task);

        assert response.getStatusCode() == HttpStatus.OK;
    }

    @Test
    public void delete_should_returnNotFound_whenTaskIsNotFind(){
        String task = "12a";

        when(taskService.Delete(task)).thenReturn(false);
        ResponseEntity<Boolean> response = taskController.Delete(task);

        assert response.getStatusCode() == HttpStatus.NOT_FOUND;
        assert response.getBody() == null;
    }

    @Test
    public void delete_should_returnBadRequest_whenTaskIsNotDelete(){
        String task = "12a";

        when(taskService.Delete(task)).thenReturn(null);
        ResponseEntity<Boolean> response = taskController.Delete(task);

        assert response.getStatusCode() == HttpStatus.BAD_REQUEST;
        assert response.getBody() == null;

    }

    @Test
    public void delete_should_returnOk_whenTaskIsDelete(){
        String task = "12a";

        when(taskService.Delete(task)).thenReturn(true);
        ResponseEntity<Boolean> response = taskController.Delete(task);

        assert response.getStatusCode() == HttpStatus.OK;
    }



}
