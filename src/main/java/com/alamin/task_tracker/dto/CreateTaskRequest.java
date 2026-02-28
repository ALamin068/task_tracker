package com.alamin.task_tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public class CreateTaskRequest {
    @NotBlank
    @Size(max = 120)
    private String title;


    private List<@Size(max=30) String> tags;

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public List<String> getTags() {return tags;}
    public void setTags(List<String> tags) {this.tags = tags;}

}
