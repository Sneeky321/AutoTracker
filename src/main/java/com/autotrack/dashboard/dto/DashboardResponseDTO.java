package com.autotrack.dashboard.dto;

import java.math.BigDecimal;
import java.util.List;

public class DashboardResponseDTO {
    private Integer totalVehicles;
    private BigDecimal totalServiceCost;
    private BigDecimal currentMonthCost;
    private Integer remindersRequiringAttention;
    private List<MonthlyCostDTO> monthlyCosts;
    private List<VehicleSummaryDTO> vehicles;

    public DashboardResponseDTO() {
    }

    public Integer getTotalVehicles() {
        return totalVehicles;
    }

    public void setTotalVehicles(Integer totalVehicles) {
        this.totalVehicles = totalVehicles;
    }

    public BigDecimal getTotalServiceCost() {
        return totalServiceCost;
    }

    public void setTotalServiceCost(BigDecimal totalServiceCost) {
        this.totalServiceCost = totalServiceCost;
    }

    public BigDecimal getCurrentMonthCost() {
        return currentMonthCost;
    }

    public void setCurrentMonthCost(BigDecimal currentMonthCost) {
        this.currentMonthCost = currentMonthCost;
    }

    public Integer getRemindersRequiringAttention() {
        return remindersRequiringAttention;
    }

    public void setRemindersRequiringAttention(Integer remindersRequiringAttention) {
        this.remindersRequiringAttention = remindersRequiringAttention;
    }

    public List<MonthlyCostDTO> getMonthlyCosts() {
        return monthlyCosts;
    }

    public void setMonthlyCosts(List<MonthlyCostDTO> monthlyCosts) {
        this.monthlyCosts = monthlyCosts;
    }

    public List<VehicleSummaryDTO> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<VehicleSummaryDTO> vehicles) {
        this.vehicles = vehicles;
    }
}
