
package com.example.demo.controller;

import com.example.demo.entities.Task;
import com.example.demo.service.Taskservice;
import org.apache.catalina.mapper.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    @Autowired
    private Taskservice taskservice;
    @Autowired
    private Mapper mapper;

    @PostMapping("createtask")
    public  Task CreateTask(@RequestBody Task task, String username){

        return taskservice.CreateTask(username,task);

    }

    @GetMapping
    public List<Task> ViewTask(String username, String status, String title){
        return  taskservice.ViewTask(username,status,title);
    }

    @PatchMapping ("update_Tasks_by_ID/{id}")
    public  Task UpdateTask(String username,@PathVariable Long id,@RequestBody Task updatedtask){
        return taskservice.UpdateTask(username, id , updatedtask);

    }

    @DeleteMapping ("Delete_Tasks_by_ID/{id}")
    public Task DeleteTask(String username, @PathVariable Long id){

        return taskservice.DeleteTask(username, id);
    }
}