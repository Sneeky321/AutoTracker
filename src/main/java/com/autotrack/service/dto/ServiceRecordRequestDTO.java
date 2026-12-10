package com.autotrack.service.dto;

import com.autotrack.vehicle.Vehicle;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ServiceRecordRequestDTO {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotNull(message = "Service date is required")
    private LocalDate serviceDate;

    @NotNull(message = "Mileage is required")
    @PositiveOrZero(message = "Mileage must be at least 0")
    private Integer mileage;

    @NotNull(message = "Cost is required")
    @PositiveOrZero(message = "Cost must be at least 0")
    private BigDecimal cost;

    @NotNull(message = "Vehicle ID is required")
    @Positive(message = "Vehicle ID must be more than 0")
    private Long vehicleId;

    public ServiceRecordRequestDTO() {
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

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public Integer getMileage() {
        return mileage;
    }

    public void setMileage(Integer mileage) {
        this.mileage = mileage;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }
}
