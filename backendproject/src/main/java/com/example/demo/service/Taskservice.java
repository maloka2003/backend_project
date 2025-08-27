package com.example.demo.service;

import com.example.demo.dto.Status;
import com.example.demo.entities.Task;
import com.example.demo.entities.User;
import com.example.demo.repository.TaskRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class Taskservice {
    private  final TaskRepository taskRepository ;
    //@Autowired
    private final UserRepository userRepository;

    public Taskservice(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }
    public Task CreateTask(String username,Task task) {
        User user= (User) userRepository.findByUsername(username);
        if(user==null){
            throw new RuntimeException("User not found");
        }
        else {
            task.setUser(user);
            return taskRepository.save(task);
        }
    }
        public List<Task> ViewTask(String username,String status,String title) {
        User user= (User) userRepository.findByUsername(username);
        if(user==null){
            throw new RuntimeException("User not found");

        }
        else {
            if((taskRepository.findByTitle(title) == null) || (taskRepository.findByTitle(status) == null)){
                return user.getTasks();
            }
            else {
                if (taskRepository.findByTitle(title)!=null) {
                    return taskRepository.findByTitle(title);
                }
                else {
                    return taskRepository.findByStatus(Status.valueOf(status));
                }
            }
        }
    }
    public Task UpdateTask(String username, long id, Task updatedtask){
        User user= (User) userRepository.findByUsername(username);
        if(user==null){
            throw new RuntimeException("User not found");
        }
        else {
            for(Task task:user.getTasks()){
                if(task.getId()==id){
                    task.setTitle(updatedtask.getTitle());
                    task.setDescription(updatedtask.getDescription());
                    task.setStatus(updatedtask.getStatus());
                    task.setDueDate(updatedtask.getDueDate());
                    return taskRepository.save(task);

                }
            }

        }
        return null;
    }
    public Task DeleteTask(String username, long id)
        {
            User user= (User) userRepository.findByUsername(username);
            if(user==null){
                throw new RuntimeException("User not found");
            }
            else {
                for(Task task:user.getTasks()){
                    if(task.getId()==id)
                    {
                         taskRepository.delete(task);
                         System.out.println("Task with id "+task.getId()+" deleted");
                    }
                }

            }
            return null;
        }
    }



