package com.long_poll.model;

import java.util.concurrent.CompletableFuture;

public class Task {
    private final String handle;
    private final CompletableFuture<String> future = new CompletableFuture<>();

    public Task(String handle) {
        this.handle = handle;
    }

    public String getHandle() {
        return handle;
    }

    public CompletableFuture<String> getFuture() {
        return future;
    }
}
