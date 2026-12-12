package com.autotrack.reminder.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDate;

public class MaintenanceReminderRequestDTO {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @FutureOrPresent(message = "Due date cannot be in the past")
    private LocalDate dueDate;

    @Positive(message = "Due mileage must be greater than 0")
    private Integer dueMileage;

    @AssertTrue(message = "Due mileage or due date must be provided")
    @Schema(hidden = true)
    public boolean isDueDateOrDueMileage(){
        return dueDate != null || dueMileage != null;
    }

    private boolean completed;

    @NotNull(message = "Vehicle ID is required")
    @Positive(message = "Vehicle ID must be more than 0")
    private Long vehicleId;

    public MaintenanceReminderRequestDTO() {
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
}
