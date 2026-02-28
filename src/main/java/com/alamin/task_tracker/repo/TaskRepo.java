package com.alamin.task_tracker.repo;

import com.alamin.task_tracker.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TaskRepo {

    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong idGen = new AtomicLong(1);


    public Task save(Task task) {
        if (task.getId() == null) {
            task.setId(idGen.getAndIncrement());
            tasks.add(task);
            return task;
        }
    tasks.add(task);
    return task;
}

public List<Task> findAll(){
        return new ArrayList<>(tasks); //defensive copy
}

public Optional<Task> findById(Long id){
        return tasks.stream().filter(task -> task.getId().equals(id)).findFirst();
}



}
