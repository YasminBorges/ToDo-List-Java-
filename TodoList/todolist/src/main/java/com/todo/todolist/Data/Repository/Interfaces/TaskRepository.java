package com.todo.todolist.Data.Repository.Interfaces;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.todo.todolist.Data.Model.Task;

@Repository
public interface TaskRepository extends MongoRepository<Task,String> {

}
