package com.autotrack.vehicle;

import com.autotrack.vehicle.dto.VehicleRequestDTO;
import com.autotrack.vehicle.dto.VehicleResponseDTO;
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
@RequestMapping("/api/vehicles")
@Tag(name = "Vehicles", description = "Vehicle management endpoints")
public class VehicleController {
    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService){
        this.vehicleService = vehicleService;
    }

    @Operation(
            summary = "Get all vehicles",
            description = "Returns a list of all registered vehicles"
    )
    @ApiResponse(responseCode = "200", description = "List of all registered vehicles returned successfully")
    @GetMapping
    public List<VehicleResponseDTO> getAllVehicles(){
        return vehicleService.getAllVehicles();
    }

    @Operation(
            summary = "Get vehicle by ID",
            description = "Retrieves a vehicle by its ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Vehicle retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @GetMapping("/{id}")
    public VehicleResponseDTO getVehicleById(@PathVariable Long id){
        return vehicleService.getVehicleById(id);
    }

    @Operation(
            summary = "Add a new vehicle",
            description = "Adds a new vehicle to the collection"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Vehicle added successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid vehicle data")
    })
    @PostMapping
    public ResponseEntity<VehicleResponseDTO> addVehicle(
            @Valid @RequestBody VehicleRequestDTO dto){

        VehicleResponseDTO savedVehicle = vehicleService.addVehicle(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedVehicle);
    }

    @Operation(
            summary = "Update vehicle",
            description = "Updates the details of an existing vehicle"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Vehicle updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid vehicle data"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @PutMapping("/{id}")
    public VehicleResponseDTO updateVehicle(
            @PathVariable Long id,
            @Valid @RequestBody VehicleRequestDTO dto){

        return vehicleService.updateVehicle(id, dto);
    }

    @Operation(
            summary = "Delete vehicle",
            description = "Deletes a vehicle from the collection"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Vehicle deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id){
        vehicleService.deleteVehicle(id);

        return ResponseEntity.noContent().build();
    }
}
