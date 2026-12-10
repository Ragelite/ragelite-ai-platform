package com.ragelite.model;

public class Project {
    private int projectId;
    private String title;
    private String description;
    private String status;
    private int ownerId;
    private String createdAt;

    public Project(int projectId, String title, String description, String status, int ownerId, String createdAt) {
        this.projectId = projectId;
        this.title = title;
        this.description = description;
        this.status = status;
        this.ownerId = ownerId;
        this.createdAt = createdAt;
    }

    public Project(String title, String description, String status, int ownerId) {
        this(-1, title, description, status, ownerId, null);
    }

    public int getProjectId() { return projectId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public int getOwnerId() { return ownerId; }
    public String getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return title + " [" + status + "]";
    }
}
