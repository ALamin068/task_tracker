package com.alamin.task_tracker.dto;

import java.time.Instant;
import java.util.List;

public class TaskResponse {
    private Long id;
    private String title;
    private List<String> tags;
    private String status;
    private Instant createdAt;

    public TaskResponse(Long id, String title, List<String> tags, String status, Instant createdAt) {
        this.id = id;
        this.title = title;
        this.tags = tags;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
