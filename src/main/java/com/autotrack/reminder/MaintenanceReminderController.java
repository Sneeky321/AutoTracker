package com.autotrack.reminder;

import com.autotrack.reminder.dto.MaintenanceReminderRequestDTO;
import com.autotrack.reminder.dto.MaintenanceReminderResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(
            summary = "Get all maintenance reminders",
            description = "Returns a list of all maintenance reminders for a specific vehicle"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Maintenance reminders retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @GetMapping("/vehicles/{vehicleId}/reminders")
    public ResponseEntity<List<MaintenanceReminderResponseDTO>> getAllMaintenanceReminders(
            @PathVariable Long vehicleId){
        return ResponseEntity.ok(
                maintenanceReminderService.getAllMaintenanceReminders(vehicleId)
        );
    }

    @Operation(
            summary = "Get a maintenance reminder by ID",
            description = "Retrieves a maintenance reminder by its ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Maintenance reminder retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Maintenance reminder not found")
    })
    @GetMapping("/reminders/{id}")
    public ResponseEntity<MaintenanceReminderResponseDTO> getMaintenanceReminderById(
            @PathVariable Long id){
        return ResponseEntity.ok(
                maintenanceReminderService.getMaintenanceReminderById(id)
        );
    }

    @Operation(
            summary = "Add a new maintenance reminder",
            description = "Adds a new maintenance reminder for a specific vehicle"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Maintenance reminder added successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid maintenance reminder data"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @PostMapping("/vehicles/{vehicleId}/reminders")
    public ResponseEntity<MaintenanceReminderResponseDTO> addMaintenanceReminder(
            @Valid @RequestBody MaintenanceReminderRequestDTO dto,
            @PathVariable Long vehicleId){

        dto.setVehicleId(vehicleId);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(maintenanceReminderService.addMaintenanceReminder(dto));
    }

    @Operation(
            summary = "Update maintenance reminder",
            description = "Updates the details of an existing maintenance reminder"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Maintenance reminder updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid maintenance reminder data"),
            @ApiResponse(responseCode = "404", description = "Maintenance reminder not found")
    })
    @PutMapping("/reminders/{id}")
    public ResponseEntity<MaintenanceReminderResponseDTO> updateMaintenanceReminder(
            @Valid @RequestBody MaintenanceReminderRequestDTO dto,
            @PathVariable Long id) {
        return ResponseEntity.ok(
                maintenanceReminderService.updateMaintenanceReminder(
                        id, dto)
        );
    }

    @Operation(
            summary = "Delete a maintenance reminder",
            description = "Deletes a maintenance reminder from the collection"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Maintenance reminder deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Maintenance reminder not found")
    })
    @DeleteMapping("/reminders/{id}")
    public ResponseEntity<Void>  deleteMaintenanceReminder(
            @PathVariable Long id) {
        maintenanceReminderService.deleteMaintenanceReminder(id);
        return ResponseEntity.noContent().build();
    }
}
