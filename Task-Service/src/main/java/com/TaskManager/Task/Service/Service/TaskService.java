package com.TaskManager.Task.Service.Service;

import com.TaskManager.Task.Service.Model.Task;
import com.TaskManager.Task.Service.Repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> getAll(){
        return repo.findAll();
    }

    public Task save(Task task){
        return save(task);
    }
}
