
package com.example.democyber;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Map;

@SpringBootApplication
@RestController
public class DemocyberApplication {

    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong();

    public static void main(String[] args) {
        SpringApplication.run(DemocyberApplication.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to DevSecOps Task Manager API!";
    }

    @GetMapping("/api/status")
    public String status() {
        return "Application is running successfully!";
    }

    @GetMapping("/api/tasks")
    public Map<Long, Task> getTasks() {
        return tasks;
    }

    @PostMapping("/api/tasks")
    public Task createTask(@RequestBody Task task) {
        long id = counter.incrementAndGet();
        task.setId(id);
        tasks.put(id, task);
        return task;
    }

    @PutMapping("/api/tasks/{id}")
    public Task updateTask(@PathVariable Long id,
                           @RequestBody Task updatedTask) {
        Task task = tasks.get(id);

        if (task == null) {
            throw new RuntimeException("Task not found");
        }

        task.setTitle(updatedTask.getTitle());
        task.setCompleted(updatedTask.isCompleted());

        return task;
    }

    @DeleteMapping("/api/tasks/{id}")
    public String deleteTask(@PathVariable Long id) {
        if (tasks.remove(id) == null) {
            return "Task not found";
        }

        return "Task deleted successfully!";
    }

    public static class Task {
        private Long id;
        private String title;
        private boolean completed;

        public Task() {}

        public Task(Long id, String title, boolean completed) {
            this.id = id;
            this.title = title;
            this.completed = completed;
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public boolean isCompleted() { return completed; }
        public void setCompleted(boolean completed) {
            this.completed = completed;
        }
    }
}
