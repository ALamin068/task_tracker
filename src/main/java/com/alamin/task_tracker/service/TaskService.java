package com.alamin.task_tracker.service;

import com.alamin.task_tracker.dto.CreateTaskRequest;
import com.alamin.task_tracker.model.Task;
import com.alamin.task_tracker.repo.TaskRepo;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepo repo;

    public TaskService(TaskRepo repo){
        this.repo = repo;
    }

    public Task create(CreateTaskRequest req){
        Task t = new Task(
                null,
                req.getTitle(),
                req.getTags(),
                "TODO",
                Instant.now()
        );

        return repo.save(t);
    }

    public List<Task> list(){
        return repo.findAll();
    }

}
