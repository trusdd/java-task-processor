package com.demo.task_processor;

import org.springframework.web.bind.annotation.*;
import java.util.concurrent.*;
import java.util.*;

@RestController
public class TaskController {
    private final ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
    private final Map<String, Future<String>> tasks = new ConcurrentHashMap<>();

    @PostMapping("/process")
    public String startTask(@RequestParam String taskName, @RequestParam int durationSeconds) {
        Future<String> future = executor.submit(() -> {
            Thread.sleep(durationSeconds * 1000L);
            return "Task '" + taskName + "' completed in " + durationSeconds + "s";
        });

        String taskId = UUID.randomUUID().toString();
        tasks.put(taskId, future);
        return "Task started with ID: " + taskId;
    }

    @GetMapping("/result/{taskId}")
    public String getResult(@PathVariable String taskId) {
        Future<String> future = tasks.get(taskId);
        if (future == null) return "Task not found";

        if (future.isDone()) {
            try {
                return future.get();
            } catch (Exception e) {
                return "Error: " + e.getMessage();
            }
        }
        return "Task still processing...";
    }

    @DeleteMapping("/cancel/{taskId}")
    public String cancelTask(@PathVariable String taskId) {
        Future<String> future = tasks.get(taskId);
        if (future == null) return "Task not found";

        boolean cancelled = future.cancel(true);
        return cancelled ? "Task cancelled" : "Could not cancel task";
    }

    @GetMapping("/tasks")
    public List<String> getAllTasks() {
        return new ArrayList<>(tasks.keySet());
    }
}