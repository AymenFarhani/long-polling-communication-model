package com.long_poll.controller;

import com.long_poll.service.TaskService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/start")
    public String startTask() {
        String handle = taskService.createTask();
        return handle;
    }

    @GetMapping("/status/{handle}")
    public String getStatus(@PathVariable(name = "handle") String handle) {
        return taskService.getStatusTask(handle);
    }
}
