package com.autotrack.dashboard.dto;

import java.math.BigDecimal;
import java.time.YearMonth;

public class MonthlyCostDTO {
    private YearMonth month;
    private BigDecimal cost;

    public MonthlyCostDTO() {
    }

    public YearMonth getMonth() {
        return month;
    }

    public void setMonth(YearMonth month) {
        this.month = month;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }
}
