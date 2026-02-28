package com.alamin.task_tracker.controller;


import com.alamin.task_tracker.dto.CreateTaskRequest;
import com.alamin.task_tracker.dto.TaskResponse;
import com.alamin.task_tracker.model.Task;
import com.alamin.task_tracker.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service){
        this.service = service;
    }

    @PostMapping
    public TaskResponse create(@Valid @RequestBody CreateTaskRequest req){
        Task t = service.create(req);
        return  toResponse(t);
    }

    @GetMapping
    public List<TaskResponse> list(){
        return service.list().stream().map(this::toResponse).toList();
    }

    private TaskResponse toResponse(Task t){
        return new TaskResponse(
                t.getId(),
                t.getTitle(),
                t.getTags(),
                t.getStatus(),
                t.getCreated_At()
        );
    }
}
