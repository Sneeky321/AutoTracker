package com.autotrack.vehicle;

import com.autotrack.exception.VehicleNotFoundException;
import com.autotrack.vehicle.dto.VehicleRequestDTO;
import com.autotrack.vehicle.dto.VehicleResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    private VehicleService vehicleService;

    @BeforeEach
    void setUp(){
        vehicleService = new VehicleService(vehicleRepository);
    }

    @Test
    void shouldReturnAllVehicles(){
        Vehicle vehicle1 = new Vehicle("BMW", "M3", "WA12345", 2020, 45000);
        Vehicle vehicle2 = new Vehicle("Audi", "RS6", "WA54321", 2022, 30000);

        List<Vehicle> vehicles = List.of(vehicle1, vehicle2);

        when(vehicleRepository.findAll()).thenReturn(vehicles);

        List<VehicleResponseDTO> result = vehicleService.getAllVehicles();

        assertEquals(2, result.size());
        assertEquals("BMW", result.get(0).getBrand());
        assertEquals("M3", result.get(0).getModel());
    }

    @Test
    void shouldThrowExceptionWhenVehicleDoesNotExist(){
        when(vehicleRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(
                VehicleNotFoundException.class,
                () -> vehicleService.getVehicleById(999L)
        );
    }

    @Test
    void shouldReturnVehicleById(){
        Vehicle vehicle = new Vehicle("Mercedes", "W205", "WK24449", 2018, 64000);

        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));

        VehicleResponseDTO result = vehicleService.getVehicleById(1L);

        assertEquals("Mercedes", result.getBrand());
        assertEquals("W205", result.getModel());
        assertEquals("WK24449", result.getRegistrationNumber());
    }

    @Test
    void shouldAddVehicle(){
        VehicleRequestDTO dto = new VehicleRequestDTO();
        dto.setBrand("Toyota");
        dto.setModel("Supra");
        dto.setRegistrationNumber("WA12345");
        dto.setProductionYear(2021);
        dto.setCurrentMileage(25000);

        when(vehicleRepository.save(any(Vehicle.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        VehicleResponseDTO result = vehicleService.addVehicle(dto);

        assertEquals("Toyota", result.getBrand());
        assertEquals("Supra", result.getModel());
        assertEquals("WA12345", result.getRegistrationNumber());
        assertEquals(25000, result.getCurrentMileage());

        verify(vehicleRepository, times(1)).save(any(Vehicle.class));
    }

    @Test
    void shouldUpdateVehicle(){
        Vehicle vehicle = new Vehicle("BMW", "M3", "WA12345", 2020, 45000);

        VehicleRequestDTO dto = new VehicleRequestDTO();
        dto.setBrand("Mercedes");
        dto.setModel("C63");
        dto.setRegistrationNumber("WA54321");
        dto.setProductionYear(2022);
        dto.setCurrentMileage(50000);

        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));
        when(vehicleRepository.save(any(Vehicle.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        VehicleResponseDTO result = vehicleService.updateVehicle(1L, dto);

        assertEquals("Mercedes", result.getBrand());
        assertEquals("WA54321", result.getRegistrationNumber());
        assertEquals(2022, result.getProductionYear());

        verify(vehicleRepository, times(1)).save(any(Vehicle.class));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistingVehicle(){
        VehicleRequestDTO dto = new VehicleRequestDTO();

        when(vehicleRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(
                VehicleNotFoundException.class,
                () -> vehicleService.updateVehicle(999L, dto)
        );
    }

    @Test
    void shouldDeleteVehicle(){
        Vehicle vehicle = new Vehicle("BMW", "M2", "WK29132", 2020, 45000);

        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));

        vehicleService.deleteVehicle(1L);

        verify(vehicleRepository, times(1)).delete(vehicle);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistingVehicle(){
        when(vehicleRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(
                VehicleNotFoundException.class,
                () -> vehicleService.deleteVehicle(999L)
        );
    }
}
