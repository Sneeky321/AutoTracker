package com.autotrack.reminder;

import com.autotrack.exception.MaintenanceReminderNotFound;
import com.autotrack.exception.VehicleNotFoundException;
import com.autotrack.reminder.dto.MaintenanceReminderRequestDTO;
import com.autotrack.reminder.dto.MaintenanceReminderResponseDTO;
import com.autotrack.vehicle.Vehicle;
import com.autotrack.vehicle.VehicleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MaintenanceReminderService {
    private final MaintenanceReminderRepository maintenanceReminderRepository;
    private final VehicleRepository vehicleRepository;

    public MaintenanceReminderService(
            MaintenanceReminderRepository maintenanceReminderRepository,
            VehicleRepository vehicleRepository) {
        this.maintenanceReminderRepository = maintenanceReminderRepository;
        this.vehicleRepository = vehicleRepository;
    }

    private MaintenanceReminder mapToEntity(MaintenanceReminderRequestDTO dto){
        MaintenanceReminder reminder = new MaintenanceReminder();

        reminder.setTitle(dto.getTitle());
        reminder.setDescription(dto.getDescription());
        reminder.setDueDate(dto.getDueDate());
        reminder.setDueMileage(dto.getDueMileage());
        reminder.setCompleted(dto.isCompleted());

        return reminder;
    }

    private MaintenanceReminderResponseDTO mapToDTO(MaintenanceReminder reminder){
        MaintenanceReminderResponseDTO dto = new MaintenanceReminderResponseDTO();

        dto.setId(reminder.getId());
        dto.setTitle(reminder.getTitle());
        dto.setDescription(reminder.getDescription());
        dto.setDueDate(reminder.getDueDate());
        dto.setDueMileage(reminder.getDueMileage());
        dto.setCompleted(reminder.isCompleted());
        dto.setVehicleId(
                reminder.getVehicle() != null ? reminder.getVehicle().getId() : null
        );
        dto.setRequiredAttention(isDue(reminder));

        return dto;
    }

    public MaintenanceReminderResponseDTO addMaintenanceReminder(
            MaintenanceReminderRequestDTO dto) {

        Vehicle vehicle = vehicleRepository.findById(dto.getVehicleId())
                .orElseThrow(() -> new VehicleNotFoundException(dto.getVehicleId()));

        MaintenanceReminder reminder = mapToEntity(dto);
        reminder.setVehicle(vehicle);

        MaintenanceReminder savedReminder = maintenanceReminderRepository.save(reminder);

        return mapToDTO(savedReminder);
    }

    public List<MaintenanceReminderResponseDTO> getAllMaintenanceReminders(Long vehicleId){
        if(!vehicleRepository.existsById(vehicleId)){
            throw new VehicleNotFoundException(vehicleId);
        }

        return maintenanceReminderRepository.findByVehicleId(vehicleId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public MaintenanceReminderResponseDTO getMaintenanceReminderById(Long id){
        MaintenanceReminder reminder = maintenanceReminderRepository.findById(id)
                .orElseThrow(() -> new MaintenanceReminderNotFound(id));

        return mapToDTO(reminder);
    }

    public MaintenanceReminderResponseDTO updateMaintenanceReminder(
            Long id, MaintenanceReminderRequestDTO dto) {

        MaintenanceReminder reminder = maintenanceReminderRepository.findById(id)
                .orElseThrow(() -> new MaintenanceReminderNotFound(id));

        Vehicle vehicle = vehicleRepository.findById(dto.getVehicleId())
                .orElseThrow(() -> new VehicleNotFoundException(dto.getVehicleId()));

        reminder.setTitle(dto.getTitle());
        reminder.setDescription(dto.getDescription());
        reminder.setDueDate(dto.getDueDate());
        reminder.setDueMileage(dto.getDueMileage());
        reminder.setCompleted(dto.isCompleted());
        reminder.setVehicle(vehicle);

        MaintenanceReminder savedReminder = maintenanceReminderRepository.save(reminder);

        return mapToDTO(savedReminder);
    }

    public void deleteMaintenanceReminder(Long id){
        MaintenanceReminder reminder = maintenanceReminderRepository.findById(id)
                .orElseThrow(() -> new MaintenanceReminderNotFound(id));

        maintenanceReminderRepository.delete(reminder);
    }

    public boolean isDue(MaintenanceReminder reminder){
        if(reminder.isCompleted()){
            return false;
        }

        boolean dateReached = reminder.getDueDate() != null &&
                !reminder.getDueDate().isAfter(LocalDate.now());

        boolean mileageReached = reminder.getDueMileage() != null &&
                reminder.getVehicle().getCurrentMileage() >= reminder.getDueMileage();

        return dateReached || mileageReached;
    }
}
