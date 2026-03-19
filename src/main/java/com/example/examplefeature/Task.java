package com.example.examplefeature;

import java.time.Instant;
import java.time.LocalDate;

public class Task {

    private final String description;
    private final Instant creationDate;
    private final LocalDate dueDate;

    public Task(String description, Instant creationDate, LocalDate dueDate) {
        this.description = description;
        this.creationDate = creationDate;
        this.dueDate = dueDate;
    }

    public String getDescription() {
        return description;
    }

    public Instant getCreationDate() {
        return creationDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}