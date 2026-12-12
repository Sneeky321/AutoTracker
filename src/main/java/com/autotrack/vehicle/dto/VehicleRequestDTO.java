package com.autotrack.vehicle.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.time.Year;

public class VehicleRequestDTO {
    @NotBlank(message = "Brand is required")
    private String brand;

    @NotBlank(message = "Model is required")
    private String model;

    @NotBlank(message = "Registration number is required")
    private String registrationNumber;

    @NotNull(message = "Production year is required")
    @Min(value = 1900, message = "Production year must be at least 1900")
    private Integer productionYear;

    @AssertTrue(message = "Production year cannot be in the future")
    @Schema(hidden = true)
    public boolean isProductionYearValid(){
        return productionYear == null || productionYear <= Year.now().getValue();
    }

    @NotNull(message = "Current mileage is required")
    @PositiveOrZero(message = "Mileage cannot be negative")
    private Integer currentMileage;

    public VehicleRequestDTO() {
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public Integer getProductionYear() {
        return productionYear;
    }

    public void setProductionYear(Integer productionYear) {
        this.productionYear = productionYear;
    }

    public Integer getCurrentMileage() {
        return currentMileage;
    }

    public void setCurrentMileage(Integer currentMileage) {
        this.currentMileage = currentMileage;
    }
}
