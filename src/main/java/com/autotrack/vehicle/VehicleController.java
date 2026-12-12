package com.autotrack.vehicle;

import com.autotrack.vehicle.dto.VehicleRequestDTO;
import com.autotrack.vehicle.dto.VehicleResponseDTO;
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

    @GetMapping
    public List<VehicleResponseDTO> getAllVehicles(){
        return vehicleService.getAllVehicles();
    }

    @GetMapping("/{id}")
    public VehicleResponseDTO getVehicleById(@PathVariable Long id){
        return vehicleService.getVehicleById(id);
    }

    @PostMapping
    public ResponseEntity<VehicleResponseDTO> addVehicle(
            @Valid @RequestBody VehicleRequestDTO dto){

        VehicleResponseDTO savedVehicle = vehicleService.addVehicle(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedVehicle);
    }

    @PutMapping("/{id}")
    public VehicleResponseDTO updateVehicle(
            @PathVariable Long id,
            @Valid @RequestBody VehicleRequestDTO dto){

        return vehicleService.updateVehicle(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id){
        vehicleService.deleteVehicle(id);

        return ResponseEntity.noContent().build();
    }
}
