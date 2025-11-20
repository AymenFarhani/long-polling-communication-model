package com.long_poll.service;

import com.long_poll.model.Task;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TaskService {

    private final Map<String, Task> tasks = new ConcurrentHashMap<>();


    //create a new Task and return handle
    public String createTask() {
        String handle = UUID.randomUUID().toString();
        Task task = new Task(handle);
        tasks.put(handle, task);

        //simulate background processing
        new Thread(() -> processTask(task)).start();
        return handle;
    }

    private void processTask(Task task) {
        try{
            //simulate long-running task (example, 20 seconds)
            Thread.sleep(20000);
            task.getFuture().complete("Task " + task.getHandle() + " completed successfully");
        } catch (InterruptedException e) {
            task.getFuture().completeExceptionally(e);
        }
    }

    //check status of a task
    public String getStatusTask(String handle) {
        Task task = tasks.get(handle);
        if(task == null) {
            return "Invalid handle";
        }
        if(!task.getFuture().isDone()) {
            return  "Processing...";
        }
        return task.getFuture().join();
    }
}
