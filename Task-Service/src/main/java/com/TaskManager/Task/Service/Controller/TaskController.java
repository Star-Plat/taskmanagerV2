package com.TaskManager.Task.Service.Controller;

import com.TaskManager.Task.Service.Model.Task;
import com.TaskManager.Task.Service.Repository.TaskRepository;
import com.TaskManager.Task.Service.Service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }
    @GetMapping
    public List<Task> getAll(){
        return service.getAll();
    }
    @PostMapping
    public Task save(@RequestBody Task task){
        return service.save(task);
    }
}
