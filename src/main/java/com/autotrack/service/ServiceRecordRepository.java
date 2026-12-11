package com.autotrack.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ServiceRecordRepository extends JpaRepository<ServiceRecord, Long> {
    List<ServiceRecord> findByVehicleId(Long vehicleId);

    @Query("SELECT COALESCE(SUM(s.cost), 0) FROM ServiceRecord s")
    BigDecimal findTotalCost();

    @Query("""
           SELECT COALESCE(SUM(s.cost), 0)
           FROM ServiceRecord s
           WHERE YEAR(s.serviceDate) = YEAR(CURRENT_DATE)
           AND MONTH(s.serviceDate) = MONTH(CURRENT_DATE)
           """)
    BigDecimal findCurrentMonthCost();

    List<ServiceRecord> findByServiceDateGreaterThanEqualAndServiceDateLessThan(
            LocalDate startDate,
            LocalDate endDate
    );

}
