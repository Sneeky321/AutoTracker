package com.autotrack.reminder.dto;

import java.time.LocalDate;

public class MaintenanceReminderResponseDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private Integer dueMileage;
    private boolean completed;
    private Long vehicleId;
    private boolean requiredAttention;

    public MaintenanceReminderResponseDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Integer getDueMileage() {
        return dueMileage;
    }

    public void setDueMileage(Integer dueMileage) {
        this.dueMileage = dueMileage;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public boolean isRequiredAttention() {
        return requiredAttention;
    }

    public void setRequiredAttention(boolean requiredAttention) {
        this.requiredAttention = requiredAttention;
    }
}
