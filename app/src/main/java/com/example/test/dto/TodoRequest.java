package com.example.test.dto;

public class TodoRequest {
    private String title;
    private String description;
    private String status;
    private Boolean completed;
    private String dueDate;

    public TodoRequest() {
    }

    public TodoRequest(String title, String description, String status, Boolean completed, String dueDate) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.completed = completed;
        this.dueDate = dueDate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }
}
