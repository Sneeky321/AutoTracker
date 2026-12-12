package com.autotrack.service;

import com.autotrack.service.dto.ServiceRecordRequestDTO;
import com.autotrack.service.dto.ServiceRecordResponseDTO;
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
@Tag(name = "Service Records", description = "Service record management endpoints")
public class ServiceRecordController {
    private final ServiceRecordService serviceRecordService;

    public ServiceRecordController(ServiceRecordService serviceRecordService) {
        this.serviceRecordService = serviceRecordService;
    }

    @Operation(
            summary = "Get all service records",
            description = "Returns a list of all service records for a specific vehicle"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Service records retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @GetMapping("/vehicles/{vehicleId}/service-records")
    public ResponseEntity<List<ServiceRecordResponseDTO>> getAllServiceRecords(
            @PathVariable Long vehicleId){
        return ResponseEntity.ok(
                serviceRecordService.getAllServiceRecords(vehicleId)
        );
    }

    @Operation(
            summary = "Get service record by ID",
            description = "Retrieves a service record by its ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Service record retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Service record not found")
    })
    @GetMapping("/service-records/{id}")
    public ResponseEntity<ServiceRecordResponseDTO> getServiceRecordById(
            @PathVariable Long id){
        return ResponseEntity.ok(
                serviceRecordService.getServiceRecordById(id)
        );
    }

    @Operation(
            summary = "Add a new service record",
            description = "Adds a new service record to the collection for a specific vehicle"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Service record added successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid service record data"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @PostMapping("/vehicles/{vehicleId}/service-records")
    public ResponseEntity<ServiceRecordResponseDTO> addServiceRecord(
            @PathVariable Long vehicleId,
            @Valid @RequestBody ServiceRecordRequestDTO dto){

        dto.setVehicleId(vehicleId);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(serviceRecordService.addServiceRecord(dto));
    }

    @Operation(
            summary = "Update service record",
            description = "Updates the details of an existing service record"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Service record updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid service record data"),
            @ApiResponse(responseCode = "404", description = "Service record not found")
    })
    @PutMapping("/service-records/{id}")
    public ResponseEntity<ServiceRecordResponseDTO> updateServiceRecord(
            @PathVariable Long id,
            @Valid @RequestBody ServiceRecordRequestDTO dto){

        return ResponseEntity.ok(
                serviceRecordService.updateServiceRecord(id, dto)
        );
    }

    @Operation(
            summary = "Delete service record",
            description = "Deletes a service record from the collection"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Service record deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Service record not found")
    })
    @DeleteMapping("/service-records/{id}")
    public ResponseEntity<Void> deleteServiceRecord(
            @PathVariable Long id){
        serviceRecordService.deleteServiceRecord(id);
        return ResponseEntity.noContent().build();
    }
}
