package com.sakunov.deadlinesservice.dto;

import java.time.LocalDate;

public class DeadlineDto {

    private Long id;
    private String taskName;
    private LocalDate dueDate;

    public DeadlineDto() {
    }

    public DeadlineDto(Long id, String taskName, LocalDate dueDate) {
        this.id = id;
        this.taskName = taskName;
        this.dueDate = dueDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
