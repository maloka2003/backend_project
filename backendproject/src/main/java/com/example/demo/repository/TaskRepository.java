package com.example.demo.repository;


import com.example.demo.dto.Status;
import com.example.demo.entities.Task;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends CrudRepository<Task, Long> {
    List<Task> findByTitle(String title);
    List<Task> findByDescription(String description);
    List<Task> findByStatus(Status status);
}