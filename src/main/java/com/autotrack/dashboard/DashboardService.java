package com.autotrack.dashboard;

import com.autotrack.dashboard.dto.DashboardResponseDTO;
import com.autotrack.dashboard.dto.MonthlyCostDTO;
import com.autotrack.dashboard.dto.VehicleSummaryDTO;
import com.autotrack.reminder.MaintenanceReminder;
import com.autotrack.reminder.MaintenanceReminderRepository;
import com.autotrack.reminder.MaintenanceReminderService;
import com.autotrack.service.ServiceRecord;
import com.autotrack.service.ServiceRecordRepository;
import com.autotrack.vehicle.Vehicle;
import com.autotrack.vehicle.VehicleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

@Service
public class DashboardService {
    private final VehicleRepository vehicleRepository;
    private final ServiceRecordRepository serviceRecordRepository;
    private final MaintenanceReminderRepository maintenanceReminderRepository;
    private final MaintenanceReminderService maintenanceReminderService;

    public DashboardService(VehicleRepository vehicleRepository,
                            ServiceRecordRepository serviceRecordRepository,
                            MaintenanceReminderRepository maintenanceReminderRepository,
                            MaintenanceReminderService maintenanceReminderService) {
        this.vehicleRepository = vehicleRepository;
        this.serviceRecordRepository = serviceRecordRepository;
        this.maintenanceReminderRepository = maintenanceReminderRepository;
        this.maintenanceReminderService = maintenanceReminderService;
    }

    public DashboardResponseDTO getDashboard(){
        DashboardResponseDTO dashboardDTO = new DashboardResponseDTO();

        dashboardDTO.setTotalVehicles((int) vehicleRepository.count());

        dashboardDTO.setTotalServiceCost(
                serviceRecordRepository.findTotalCost()
        );

        dashboardDTO.setCurrentMonthCost(
                serviceRecordRepository.findCurrentMonthCost()
        );

        LocalDate startDate = LocalDate.now()
                .withDayOfMonth(1)
                .minusMonths(5);

        LocalDate endDate = LocalDate.now()
                .withDayOfMonth(1)
                .plusMonths(1);

        List<ServiceRecord> serviceRecords =
                serviceRecordRepository.findByServiceDateGreaterThanEqualAndServiceDateLessThan(
                        startDate, endDate
                );

        Map<YearMonth, BigDecimal> monthlyCosts = new TreeMap<>();

        for(ServiceRecord record : serviceRecords){
            YearMonth month = YearMonth.from(record.getServiceDate());

            monthlyCosts.merge(month, record.getCost(), BigDecimal::add);
        }

        YearMonth currentMonth = YearMonth.now();

        for(int i = 5; i >= 0; i--){
            YearMonth month = currentMonth.minusMonths(i);
            monthlyCosts.putIfAbsent(month, BigDecimal.ZERO);
        }

        List<MonthlyCostDTO> monthlyCostDTOs = new ArrayList<>();

        for(Map.Entry<YearMonth, BigDecimal> entry : monthlyCosts.entrySet()){
            MonthlyCostDTO dto = new MonthlyCostDTO();

            dto.setMonth(entry.getKey());
            dto.setCost(entry.getValue());

            monthlyCostDTOs.add(dto);
        }

        dashboardDTO.setMonthlyCosts(monthlyCostDTOs);

        List<MaintenanceReminder> maintenanceReminders =
                maintenanceReminderRepository.findAll();

        int remindersRequiringAttention = 0;
        for(MaintenanceReminder reminder : maintenanceReminders){
            if(maintenanceReminderService.isDue(reminder)){
                remindersRequiringAttention++;
            }
        }

        dashboardDTO.setRemindersRequiringAttention(remindersRequiringAttention);

        List<Vehicle> vehicles =
                vehicleRepository.findAll();

        List<VehicleSummaryDTO> vehicleSummaryDTOs = new ArrayList<>();

        for(Vehicle vehicle : vehicles){
            VehicleSummaryDTO dto = new VehicleSummaryDTO();

            dto.setId(vehicle.getId());
            dto.setBrand(vehicle.getBrand());
            dto.setModel(vehicle.getModel());
            dto.setCurrentMileage(vehicle.getCurrentMileage());

            vehicleSummaryDTOs.add(dto);
        }

        dashboardDTO.setVehicles(vehicleSummaryDTOs);

        return dashboardDTO;
    }
}
