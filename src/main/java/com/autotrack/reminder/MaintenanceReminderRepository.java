package com.autotrack.reminder;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaintenanceReminderRepository extends JpaRepository<MaintenanceReminder, Long> {
    List<MaintenanceReminder> findByVehicleId(Long vehicleId);
}
