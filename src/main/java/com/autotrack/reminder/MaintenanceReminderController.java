package com.autotrack.reminder;

import com.autotrack.reminder.dto.MaintenanceReminderRequestDTO;
import com.autotrack.reminder.dto.MaintenanceReminderResponseDTO;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Maintenance Reminders", description = "Maintenance reminder management endpoints")
public class MaintenanceReminderController {
    private final MaintenanceReminderService maintenanceReminderService;

    public MaintenanceReminderController(MaintenanceReminderService maintenanceReminderService) {
        this.maintenanceReminderService = maintenanceReminderService;
    }

    @GetMapping("/vehicles/{vehicleId}/reminders")
    public ResponseEntity<List<MaintenanceReminderResponseDTO>> getAllMaintenanceReminders(
            @PathVariable Long vehicleId){
        return ResponseEntity.ok(
                maintenanceReminderService.getAllMaintenanceReminders(vehicleId)
        );
    }

    @GetMapping("/reminders/{id}")
    public ResponseEntity<MaintenanceReminderResponseDTO> getMaintenanceReminderById(
            @PathVariable Long id){
        return ResponseEntity.ok(
                maintenanceReminderService.getMaintenanceReminderById(id)
        );
    }

    @PostMapping("/vehicles/{vehicleId}/reminders")
    public ResponseEntity<MaintenanceReminderResponseDTO> addMaintenanceReminder(
            @Valid @RequestBody MaintenanceReminderRequestDTO dto,
            @PathVariable Long vehicleId){

        dto.setVehicleId(vehicleId);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(maintenanceReminderService.addMaintenanceReminder(dto));
    }

    @PutMapping("/reminders/{id}")
    public ResponseEntity<MaintenanceReminderResponseDTO> updateMaintenanceReminder(
            @Valid @RequestBody MaintenanceReminderRequestDTO dto,
            @PathVariable Long id) {
        return ResponseEntity.ok(
                maintenanceReminderService.updateMaintenanceReminder(
                        id, dto)
        );
    }

    @DeleteMapping("/reminders/{id}")
    public ResponseEntity<Void>  deleteMaintenanceReminder(
            @PathVariable Long id) {
        maintenanceReminderService.deleteMaintenanceReminder(id);
        return ResponseEntity.noContent().build();
    }
}
