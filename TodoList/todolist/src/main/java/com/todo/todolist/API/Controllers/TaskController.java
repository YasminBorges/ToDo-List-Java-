package com.todo.todolist.API.Controllers;

import java.net.URI;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.todo.todolist.Domain.Dtos.TaskDto;
import com.todo.todolist.Domain.Requests.CheckRequest;
import com.todo.todolist.Domain.Requests.TaskRequest;
import com.todo.todolist.Services.TaskService;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping(value = "api/")
public class TaskController {
    @Autowired
    private TaskService taskService;
    
    @GetMapping("tasks")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "204")
    })
    public ResponseEntity<List<TaskDto>> getAll(){
        var result = taskService.GetAll();

        if(result == null){
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(result);
    }

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "404")
    })
    @GetMapping("task/{id}")
    public ResponseEntity<TaskDto> GetById(@PathVariable("id") String id){
        var result = taskService.GetById(id);
        if(result  == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    @ApiResponses(value = {
        @ApiResponse(responseCode = "201"),
        @ApiResponse(responseCode = "400")
    })
    @PostMapping("task")
    public ResponseEntity<String> Post(@RequestBody TaskRequest task){
       var result = taskService.Post(task);
       if(result == null){
        return ResponseEntity.badRequest().build();
       }
        URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(result)
                    .toUri();

       return ResponseEntity.created(location).build();
    }

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "404"),
        @ApiResponse(responseCode = "400")
    })
    @PutMapping("task/{id}")
    public ResponseEntity<Boolean> Put(@PathVariable("id") String id,@RequestBody TaskRequest task){
       Boolean result = taskService.Put(id,task);
       if (result == null) {
            return ResponseEntity.badRequest().build(); 
        } else if (result) {
            return ResponseEntity.ok().build(); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "404"),
        @ApiResponse(responseCode = "400")
    })
    @PatchMapping("task/{id}")
    public ResponseEntity<Boolean> Patch(@PathVariable("id") String id,@RequestBody CheckRequest check){
        Boolean result = taskService.UpdateCheck(id,check);
        if (result == null) {
             return ResponseEntity.badRequest().build(); 
         } else if (result) {
             return ResponseEntity.ok().build(); 
         } else {
             return ResponseEntity.notFound().build(); 
         }
    }

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200"),
        @ApiResponse(responseCode = "404"),
        @ApiResponse(responseCode = "400")
    })

    @DeleteMapping("task/{id}")
    public ResponseEntity<Boolean> Delete(@PathVariable("id") String id){
        var result = taskService.Delete(id);
        if (result == null) {
            return ResponseEntity.badRequest().build(); 
        } else if (result) {
            return ResponseEntity.ok().build(); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
}
