package com.autotrack.reminder;

import com.autotrack.exception.MaintenanceReminderNotFound;
import com.autotrack.reminder.dto.MaintenanceReminderRequestDTO;
import com.autotrack.reminder.dto.MaintenanceReminderResponseDTO;
import com.autotrack.vehicle.Vehicle;
import com.autotrack.vehicle.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MaintenanceReminderServiceTest {

    @Mock
    private MaintenanceReminderRepository maintenanceReminderRepository;

    @Mock
    private VehicleRepository vehicleRepository;

    private MaintenanceReminderService maintenanceReminderService;

    @BeforeEach
    void setUp() {
        maintenanceReminderService = new MaintenanceReminderService(
                maintenanceReminderRepository,
                vehicleRepository
        );
    }

    @Test
    void shouldReturnAllMaintenanceRemindersForVehicle() {
        MaintenanceReminder reminder1 = new MaintenanceReminder();
        reminder1.setTitle("Oil change");

        MaintenanceReminder reminder2 = new MaintenanceReminder();
        reminder2.setTitle("Technical inspection");

        when(vehicleRepository.existsById(1L)).thenReturn(true);
        when(maintenanceReminderRepository.findByVehicleId(1L))
                .thenReturn(List.of(reminder1, reminder2));

        List<MaintenanceReminderResponseDTO> result =
                maintenanceReminderService.getAllMaintenanceReminders(1L);

        assertEquals(2, result.size());
        assertEquals("Oil change", result.get(0).getTitle());
        assertEquals("Technical inspection", result.get(1).getTitle());
    }

    @Test
    void shouldReturnMaintenanceReminderById() {
        Vehicle vehicle = new Vehicle("BMW", "M3", "WA12345", 2020, 45000);

        MaintenanceReminder reminder = new MaintenanceReminder();
        reminder.setTitle("Oil change");
        reminder.setDescription("Replace engine oil");
        reminder.setDueMileage(50000);
        reminder.setVehicle(vehicle);

        when(maintenanceReminderRepository.findById(1L))
                .thenReturn(Optional.of(reminder));

        MaintenanceReminderResponseDTO result =
                maintenanceReminderService.getMaintenanceReminderById(1L);

        assertEquals("Oil change", result.getTitle());
        assertEquals("Replace engine oil", result.getDescription());
        assertEquals(50000, result.getDueMileage());
        assertEquals(false, result.isCompleted());
    }

    @Test
    void shouldThrowExceptionWhenMaintenanceReminderDoesNotExist() {
        when(maintenanceReminderRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                MaintenanceReminderNotFound.class,
                () -> maintenanceReminderService.getMaintenanceReminderById(999L)
        );
    }

    @Test
    void shouldAddMaintenanceReminder() {
        Vehicle vehicle = new Vehicle("BMW", "M3", "WA12345", 2020, 45000);

        MaintenanceReminderRequestDTO dto = new MaintenanceReminderRequestDTO();
        dto.setVehicleId(1L);
        dto.setTitle("Oil change");
        dto.setDescription("Replace engine oil");
        dto.setDueMileage(50000);

        when(vehicleRepository.findById(1L))
                .thenReturn(Optional.of(vehicle));

        when(maintenanceReminderRepository.save(any(MaintenanceReminder.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        MaintenanceReminderResponseDTO result =
                maintenanceReminderService.addMaintenanceReminder(dto);

        assertEquals("Oil change", result.getTitle());
        assertEquals("Replace engine oil", result.getDescription());
        assertEquals(50000, result.getDueMileage());
        assertEquals(false, result.isCompleted());
        assertEquals(false, result.isRequiredAttention());
    }

    @Test
    void shouldUpdateMaintenanceReminder() {
        Vehicle vehicle = new Vehicle("BMW", "M3", "WA12345", 2020, 45000);

        MaintenanceReminder reminder = new MaintenanceReminder();
        reminder.setTitle("Old title");
        reminder.setVehicle(vehicle);

        MaintenanceReminderRequestDTO dto = new MaintenanceReminderRequestDTO();
        dto.setVehicleId(1L);
        dto.setTitle("Oil change");
        dto.setDescription("Replace engine oil");
        dto.setDueMileage(50000);

        when(maintenanceReminderRepository.findById(1L))
                .thenReturn(Optional.of(reminder));
        when(vehicleRepository.findById(1L))
                .thenReturn(Optional.of(vehicle));
        when(maintenanceReminderRepository.save(any(MaintenanceReminder.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        MaintenanceReminderResponseDTO result =
                maintenanceReminderService.updateMaintenanceReminder(1L, dto);

        assertEquals("Oil change", result.getTitle());
        assertEquals("Replace engine oil", result.getDescription());
        assertEquals(50000, result.getDueMileage());
        assertEquals(false, result.isCompleted());
        assertEquals(false, result.isRequiredAttention());
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistingMaintenanceReminder() {
        MaintenanceReminderRequestDTO dto = new MaintenanceReminderRequestDTO();

        when(maintenanceReminderRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                MaintenanceReminderNotFound.class,
                () -> maintenanceReminderService.updateMaintenanceReminder(999L, dto)
        );
    }

    @Test
    void shouldDeleteMaintenanceReminder() {
        MaintenanceReminder reminder = new MaintenanceReminder();
        reminder.setTitle("Oil change");

        when(maintenanceReminderRepository.findById(1L))
                .thenReturn(Optional.of(reminder));

        maintenanceReminderService.deleteMaintenanceReminder(1L);

        verify(maintenanceReminderRepository, times(1)).delete(reminder);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistingMaintenanceReminder() {
        when(maintenanceReminderRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                MaintenanceReminderNotFound.class,
                () -> maintenanceReminderService.deleteMaintenanceReminder(999L)
        );
    }

    @Test
    void shouldReturnTrueWhenDueDateIsReached() {
        MaintenanceReminder reminder = new MaintenanceReminder();
        reminder.setDueDate(LocalDate.now());

        boolean result = maintenanceReminderService.isDue(reminder);

        assertEquals(true, result);
    }

    @Test
    void shouldReturnTrueWhenDueMileageIsReached() {
        Vehicle vehicle = new Vehicle("BMW", "M3", "WA12345", 2020, 50000);

        MaintenanceReminder reminder = new MaintenanceReminder();
        reminder.setVehicle(vehicle);
        reminder.setDueMileage(50000);

        boolean result = maintenanceReminderService.isDue(reminder);

        assertEquals(true, result);
    }

    @Test
    void shouldReturnFalseWhenDueDateAndMileageAreNotReached() {
        Vehicle vehicle = new Vehicle("BMW", "M3", "WA12345", 2020, 45000);

        MaintenanceReminder reminder = new MaintenanceReminder();
        reminder.setVehicle(vehicle);
        reminder.setDueDate(LocalDate.now().plusDays(30));
        reminder.setDueMileage(50000);

        boolean result = maintenanceReminderService.isDue(reminder);

        assertEquals(false, result);
    }

    @Test
    void shouldReturnTrueWhenOnlyMileageIsReached() {
        Vehicle vehicle = new Vehicle("BMW", "M3", "WA12345", 2020, 55000);

        MaintenanceReminder reminder = new MaintenanceReminder();
        reminder.setVehicle(vehicle);
        reminder.setDueDate(LocalDate.now().plusDays(30));
        reminder.setDueMileage(50000);

        boolean result = maintenanceReminderService.isDue(reminder);

        assertEquals(true, result);
    }

    @Test
    void shouldReturnFalseWhenReminderIsCompleted() {
        MaintenanceReminder reminder = new MaintenanceReminder();
        reminder.setDueDate(LocalDate.now().minusDays(1));
        reminder.setCompleted(true);

        boolean result = maintenanceReminderService.isDue(reminder);

        assertEquals(false, result);
    }
}
