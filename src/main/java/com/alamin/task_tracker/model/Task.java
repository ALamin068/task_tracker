package com.alamin.task_tracker.model;

import java.time.Instant;
import java.util.List;

public class Task {
    private Long id;
    private String title;
    private List<String> tags;
    private String status;  //to do
    private Instant created_At;


    //constructor

    public Task(Long id, String title, List<String> tags, String status, Instant created_At){
        this.id = id;
        this.title = title;
        this.tags = tags;
        this.status = status;
        this.created_At = created_At;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getCreated_At() {
        return created_At;
    }

    public void setCreated_At(Instant created_At) {
        this.created_At = created_At;
    }
}
