package com.autotrack.service;

import com.autotrack.exception.ServiceRecordNotFoundException;
import com.autotrack.exception.VehicleNotFoundException;
import com.autotrack.service.dto.ServiceRecordRequestDTO;
import com.autotrack.service.dto.ServiceRecordResponseDTO;
import com.autotrack.vehicle.Vehicle;
import com.autotrack.vehicle.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceRecordService {
    private final ServiceRecordRepository serviceRecordRepository;
    private final VehicleRepository vehicleRepository;

    public ServiceRecordService(
            ServiceRecordRepository serviceRecordRepository,
            VehicleRepository vehicleRepository) {
        this.serviceRecordRepository = serviceRecordRepository;
        this.vehicleRepository = vehicleRepository;
    }

    private ServiceRecord mapToEntity(ServiceRecordRequestDTO dto){
        ServiceRecord record = new ServiceRecord();

        record.setTitle(dto.getTitle());
        record.setDescription(dto.getDescription());
        record.setServiceDate(dto.getServiceDate());
        record.setMileage(dto.getMileage());
        record.setCost(dto.getCost());

        return record;
    }

    private ServiceRecordResponseDTO mapToDTO(ServiceRecord record){
        ServiceRecordResponseDTO dto = new ServiceRecordResponseDTO();

        dto.setId(record.getId());
        dto.setTitle(record.getTitle());
        dto.setDescription(record.getDescription());
        dto.setServiceDate(record.getServiceDate());
        dto.setMileage(record.getMileage());
        dto.setCost(record.getCost());
        dto.setVehicleId(
                record.getVehicle() != null ? record.getVehicle().getId() : null
        );

        return dto;
    }

    public ServiceRecordResponseDTO addServiceRecord(ServiceRecordRequestDTO dto){
        ServiceRecord record = mapToEntity(dto);

        Vehicle vehicle = vehicleRepository.findById(dto.getVehicleId())
                .orElseThrow(() -> new VehicleNotFoundException(dto.getVehicleId()));

        record.setVehicle(vehicle);

        ServiceRecord savedRecord = serviceRecordRepository.save(record);

        return mapToDTO(savedRecord);
    }

    public List<ServiceRecordResponseDTO> getAllServiceRecords(Long vehicleId){
        if(!vehicleRepository.existsById(vehicleId)){
            throw new VehicleNotFoundException(vehicleId);
        }

        return serviceRecordRepository.findByVehicleId(vehicleId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public ServiceRecordResponseDTO getServiceRecordById(Long id){
        ServiceRecord record = serviceRecordRepository.findById(id)
                .orElseThrow(() -> new ServiceRecordNotFoundException(id));

        return mapToDTO(record);
    }

    public ServiceRecordResponseDTO updateServiceRecord(
            Long id, ServiceRecordRequestDTO dto){

        ServiceRecord record = serviceRecordRepository.findById(id)
                .orElseThrow(() -> new ServiceRecordNotFoundException(id));

        Vehicle vehicle = vehicleRepository.findById(dto.getVehicleId())
                .orElseThrow(() -> new VehicleNotFoundException(dto.getVehicleId()));

        record.setTitle(dto.getTitle());
        record.setDescription(dto.getDescription());
        record.setServiceDate(dto.getServiceDate());
        record.setMileage(dto.getMileage());
        record.setCost(dto.getCost());
        record.setVehicle(vehicle);

        ServiceRecord savedRecord = serviceRecordRepository.save(record);

        return mapToDTO(savedRecord);
    }

    public void deleteServiceRecord(Long id){
        ServiceRecord record = serviceRecordRepository.findById(id)
                .orElseThrow(() -> new ServiceRecordNotFoundException(id));

        serviceRecordRepository.delete(record);
    }
}
