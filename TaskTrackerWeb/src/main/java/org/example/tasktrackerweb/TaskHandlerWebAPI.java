package org.example.tasktrackerweb;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController()
@RequestMapping("/tasks")
@Tag(name = "Task Handler API", description = "An API  module to handle tasks")
public class TaskHandlerWebAPI {
    @Autowired
    TaskHandler taskHandler;

    @GetMapping("/")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<ArrayList<Task>> getTasks() {
        return ResponseEntity.ok(taskHandler.getAllTasks());
    }

    @PostMapping("/")
    public ResponseEntity<?> createTask(@RequestBody @NonNull String taskName) {
        taskHandler.addTask(new Task(taskName));
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/name")
    public ResponseEntity<?> updateTask(@PathVariable String id, @RequestBody @NonNull String taskName) {
        boolean done = taskHandler.updateTaskName(Integer.parseInt(id), taskName);
        if (!done) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable String id) {
        boolean done = taskHandler.deleteTask(Integer.parseInt(id));
        if (!done) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/done")
    public ResponseEntity<?> markDone(@PathVariable String id) {
        boolean done = taskHandler.updateTaskStatus(Integer.parseInt(id), TaskStatus.COMPLETED);
        if (!done) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/in-progress")
    public ResponseEntity<?> markInProgress(@PathVariable String id) {
        boolean done = taskHandler.updateTaskStatus(Integer.parseInt(id), TaskStatus.IN_PROGRESS);
        if (!done) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/not-started")
    public ResponseEntity<?> markNotStarted(@PathVariable String id) {
        boolean done = taskHandler.updateTaskStatus(Integer.parseInt(id), TaskStatus.NOT_STARTED);
        if (!done) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }

}
