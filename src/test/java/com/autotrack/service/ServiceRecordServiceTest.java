package com.autotrack.service;

import com.autotrack.exception.ServiceRecordNotFoundException;
import com.autotrack.service.dto.ServiceRecordRequestDTO;
import com.autotrack.service.dto.ServiceRecordResponseDTO;
import com.autotrack.vehicle.Vehicle;
import com.autotrack.vehicle.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServiceRecordServiceTest {

    @Mock
    private ServiceRecordRepository serviceRecordRepository;

    @Mock
    private VehicleRepository vehicleRepository;

    private ServiceRecordService serviceRecordService;

    @BeforeEach
    void setUp(){
        serviceRecordService = new ServiceRecordService(
                serviceRecordRepository,
                vehicleRepository
        );
    }

    @Test
    void shouldReturnAllServiceRecordsForVehicle(){
        Vehicle vehicle = new Vehicle("BMW", "M3", "WA12345", 2020, 45000);

        ServiceRecord record1 = new ServiceRecord();
        record1.setTitle("Oil change");
        record1.setVehicle(vehicle);

        ServiceRecord record2 = new ServiceRecord();
        record2.setTitle("Brake replacement");
        record2.setVehicle(vehicle);

        when(vehicleRepository.existsById(1L)).thenReturn(true);
        when(serviceRecordRepository.findByVehicleId(1L))
                .thenReturn(List.of(record1, record2));

        List<ServiceRecordResponseDTO> result =
                serviceRecordService.getAllServiceRecords(1L);

        assertEquals(2, result.size());
        assertEquals("Oil change", result.get(0).getTitle());
        assertEquals("Brake replacement", result.get(1).getTitle());
    }

    @Test
    void shouldReturnServiceRecordById(){
        ServiceRecord record = new ServiceRecord();
        record.setTitle("Oil change");
        record.setDescription("Engine oil and filter replacement");
        record.setMileage(45000);

        when(serviceRecordRepository.findById(1L))
                .thenReturn(Optional.of(record));

        ServiceRecordResponseDTO result =
                serviceRecordService.getServiceRecordById(1L);

        assertEquals("Oil change", result.getTitle());
        assertEquals("Engine oil and filter replacement", result.getDescription());
        assertEquals(45000, result.getMileage());
    }

    @Test
    void shouldThrowExceptionWhenServiceRecordDoesNotExist() {
        when(serviceRecordRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                ServiceRecordNotFoundException.class,
                () -> serviceRecordService.getServiceRecordById(999L)
        );
    }

    @Test
    void shouldAddServiceRecord(){
        Vehicle vehicle = new Vehicle("BMW", "M3", "WA12345", 2020, 45000);

        ServiceRecordRequestDTO dto = new ServiceRecordRequestDTO();
        dto.setVehicleId(1L);
        dto.setTitle("Oil change");
        dto.setDescription("Engine oil replacement");
        dto.setServiceDate(LocalDate.of(2026, 12, 10));
        dto.setMileage(45000);
        dto.setCost(new BigDecimal("350.00"));

        when(vehicleRepository.findById(1L))
                .thenReturn(Optional.of(vehicle));

        when(serviceRecordRepository.save(any(ServiceRecord.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ServiceRecordResponseDTO result = serviceRecordService.addServiceRecord(dto);

        assertEquals("Oil change", result.getTitle());
        assertEquals("Engine oil replacement", result.getDescription());
        assertEquals(45000, result.getMileage());
        assertEquals(new BigDecimal("350.00"), result.getCost());
    }

    @Test
    void shouldUpdateServiceRecord(){
        Vehicle vehicle = new Vehicle("BMW", "M3", "WA12345", 2020, 45000);

        ServiceRecord record = new ServiceRecord();
        record.setTitle("Old title");
        record.setVehicle(vehicle);

        ServiceRecordRequestDTO dto = new ServiceRecordRequestDTO();
        dto.setVehicleId(1L);
        dto.setTitle("Oil change");
        dto.setDescription("Engine oil replacement");
        dto.setServiceDate(LocalDate.of(2026, 12, 10));
        dto.setMileage(45000);
        dto.setCost(new BigDecimal("350.00"));

        when(serviceRecordRepository.findById(1L))
                .thenReturn(Optional.of(record));
        when(vehicleRepository.findById(1L))
                .thenReturn(Optional.of(vehicle));
        when(serviceRecordRepository.save(any(ServiceRecord.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ServiceRecordResponseDTO result =
                serviceRecordService.updateServiceRecord(1L, dto);

        assertEquals("Oil change", result.getTitle());
        assertEquals("Engine oil replacement", result.getDescription());
        assertEquals(45000, result.getMileage());
        assertEquals(new BigDecimal("350.00"), result.getCost());
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistingServiceRecord() {
        ServiceRecordRequestDTO dto = new ServiceRecordRequestDTO();

        when(serviceRecordRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                ServiceRecordNotFoundException.class,
                () -> serviceRecordService.updateServiceRecord(999L, dto)
        );
    }

    @Test
    void shouldDeleteServiceRecord() {
        ServiceRecord record = new ServiceRecord();
        record.setTitle("Oil change");

        when(serviceRecordRepository.findById(1L))
                .thenReturn(Optional.of(record));

        serviceRecordService.deleteServiceRecord(1L);

        verify(serviceRecordRepository, times(1)).delete(record);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistingServiceRecord() {
        when(serviceRecordRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                ServiceRecordNotFoundException.class,
                () -> serviceRecordService.deleteServiceRecord(999L)
        );
    }
}
