package org.example.tasktrackerweb;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

@Component
public class TaskHandler {
    ArrayList<Task> tasks = new ArrayList<Task>();
    TaskHandler() {
//        this.tasks = new ArrayList<Task>();
//        loadTasks();
        System.out.println("Initialized new TaskList");
    }

    @PostConstruct
    public void loadTasks() {
        // get from JSON file, if exists, and default to empty list

        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
            File file = new File("tasks.json");
            this.tasks = mapper.readValue(file, new TypeReference<ArrayList<Task>>() {});
            Task.lastId = tasks.getLast().id;
            System.out.println("Loaded " + tasks.size() + " tasks from JSON file");
        } catch (FileNotFoundException fnfe) {
            System.out.println("No tasks file found, defaulting to empty list");
            this.tasks = new ArrayList<Task>();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("Error loading tasks file, defaulting to empty list");
            this.tasks = new ArrayList<Task>();
        }
    }

    public void resetTasks() {
        tasks.clear();
        saveTasks();
    }

    @PreDestroy
    public void saveTasks() {
        // dump into JSON file
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
            File file = new File("tasks.json");
            mapper.writeValue(file, this.tasks);
            System.out.println("Data Written to file " + file.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("Error saving tasks to file " + e.getMessage());
        } finally {
            System.out.println("Closing TaskHandler");
        }
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    int findTaskById(int id) {
        for (Task task : tasks) {
            if (task.id == id) {
                return tasks.indexOf(task);
            }
        }
        return -1;
    }

    public boolean deleteTask(int taskId) {
        taskId = findTaskById(taskId);
        if (taskId == -1) {
            return false;
        }
        tasks.remove(taskId);
        return true;
    }

    public boolean updateTaskName(int taskId, String newName) {
        taskId = findTaskById(taskId);
        if (taskId == -1) {
            return false;
        }
        tasks.get(taskId).updateName(newName);
        return true;
    }

    public boolean updateTaskStatus(int taskId, TaskStatus newStatus) {
        taskId = findTaskById(taskId);
        if (taskId == -1) {
            return false;
        }
        tasks.get(taskId).updateStatus(newStatus);
        return true;
    }

    public void printAllTasks() {
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public ArrayList<Task> getAllTasks() {
        return tasks;
    }

    public void printTasksByStatus(TaskStatus status) {
        for (Task task : this.tasks) {
            if (task.status == status) {
                System.out.println(task);
            }
        }
    }
}
