package org.example.tasktrackerweb;

import java.time.LocalDateTime;

public class Task {
    static int lastId = 0;
    public int id;
    public String name;
    public TaskStatus status;
    public LocalDateTime createdAt;
    public LocalDateTime modifiedAt;

    Task() {
        this.id = lastId + 1;
        lastId++;
        this.name = "";
        this.status = TaskStatus.NOT_STARTED;
        this.createdAt = LocalDateTime.now();
    }

    Task (String newName) {
        this();
        this.name = newName;
    }

    Task (String newName, TaskStatus newStatus) {
        this(newName);
        this.status = newStatus;
    }

    Task (String newName, TaskStatus newStatus, int newId, LocalDateTime newCreatedAt, LocalDateTime newModifiedAt) {
        this.id = newId;
        this.name = newName;
        this.status = newStatus;
        this.createdAt = newCreatedAt;
        this.modifiedAt = newModifiedAt;
    }

    void logModifiedTime() {
        this.modifiedAt = LocalDateTime.now();
    }

    Task updateStatus(TaskStatus newStatus) {
        logModifiedTime();
        this.status = newStatus;
        return this;
    }

    Task updateName(String newName) {
        logModifiedTime();
        this.name = newName;
        return this;
    }

    Task markInProgress() {
        logModifiedTime();
        return this.updateStatus(TaskStatus.IN_PROGRESS);
    }

    Task markCompleted() {
        logModifiedTime();
        return this.updateStatus(TaskStatus.COMPLETED);
    }

    @Override
    public String toString() {
        return this.id + " " + this.name + " " + this.status +  " " + this.createdAt + " " + this.modifiedAt;
    }
}
