package com.autotrack.dashboard;

import com.autotrack.dashboard.dto.DashboardResponseDTO;
import com.autotrack.reminder.MaintenanceReminder;
import com.autotrack.reminder.MaintenanceReminderRepository;
import com.autotrack.reminder.MaintenanceReminderService;
import com.autotrack.service.ServiceRecord;
import com.autotrack.service.ServiceRecordRepository;
import com.autotrack.vehicle.Vehicle;
import com.autotrack.vehicle.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DashboardServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @Mock
    private ServiceRecordRepository serviceRecordRepository;

    @Mock
    private MaintenanceReminderRepository maintenanceReminderRepository;

    @Mock
    private MaintenanceReminderService maintenanceReminderService;

    private DashboardService dashboardService;

    @BeforeEach
    void setUp() {
        dashboardService = new DashboardService(
                vehicleRepository,
                serviceRecordRepository,
                maintenanceReminderRepository,
                maintenanceReminderService
        );
    }

    @Test
    void shouldReturnBasicDashboardStatistics() {
        when(vehicleRepository.count()).thenReturn(2L);
        when(serviceRecordRepository.findTotalCost())
                .thenReturn(new BigDecimal("1500.00"));
        when(serviceRecordRepository.findCurrentMonthCost())
                .thenReturn(new BigDecimal("500.00"));

        when(serviceRecordRepository
                .findByServiceDateGreaterThanEqualAndServiceDateLessThan(any(), any()))
                .thenReturn(List.of());

        when(maintenanceReminderRepository.findAll())
                .thenReturn(List.of());

        when(vehicleRepository.findAll())
                .thenReturn(List.of());

        DashboardResponseDTO result = dashboardService.getDashboard();

        assertEquals(2, result.getTotalVehicles());
        assertEquals(new BigDecimal("1500.00"), result.getTotalServiceCost());
        assertEquals(new BigDecimal("500.00"), result.getCurrentMonthCost());
    }

    @Test
    void shouldCalculateMonthlyServiceCosts() {
        YearMonth currentMonth = YearMonth.now();

        ServiceRecord record1 = new ServiceRecord();
        record1.setServiceDate(currentMonth.atDay(5));
        record1.setCost(new BigDecimal("100.00"));

        ServiceRecord record2 = new ServiceRecord();
        record2.setServiceDate(currentMonth.atDay(10));
        record2.setCost(new BigDecimal("150.00"));

        ServiceRecord record3 = new ServiceRecord();
        record3.setServiceDate(currentMonth.minusMonths(1).atDay(15));
        record3.setCost(new BigDecimal("200.00"));

        when(vehicleRepository.count()).thenReturn(1L);
        when(serviceRecordRepository.findTotalCost())
                .thenReturn(new BigDecimal("450.00"));
        when(serviceRecordRepository.findCurrentMonthCost())
                .thenReturn(new BigDecimal("250.00"));

        when(serviceRecordRepository
                .findByServiceDateGreaterThanEqualAndServiceDateLessThan(any(), any()))
                .thenReturn(List.of(record1, record2, record3));

        when(maintenanceReminderRepository.findAll())
                .thenReturn(List.of());

        when(vehicleRepository.findAll())
                .thenReturn(List.of());

        DashboardResponseDTO result = dashboardService.getDashboard();

        assertEquals(6, result.getMonthlyCosts().size());

        assertEquals(currentMonth.minusMonths(1),
                result.getMonthlyCosts().get(4).getMonth());
        assertEquals(new BigDecimal("200.00"),
                result.getMonthlyCosts().get(4).getCost());

        assertEquals(currentMonth,
                result.getMonthlyCosts().get(5).getMonth());
        assertEquals(new BigDecimal("250.00"),
                result.getMonthlyCosts().get(5).getCost());
    }

    @Test
    void shouldCountRemindersRequiringAttention() {
        MaintenanceReminder reminder1 = new MaintenanceReminder();
        MaintenanceReminder reminder2 = new MaintenanceReminder();
        MaintenanceReminder reminder3 = new MaintenanceReminder();

        when(vehicleRepository.count()).thenReturn(1L);
        when(serviceRecordRepository.findTotalCost())
                .thenReturn(BigDecimal.ZERO);
        when(serviceRecordRepository.findCurrentMonthCost())
                .thenReturn(BigDecimal.ZERO);

        when(serviceRecordRepository
                .findByServiceDateGreaterThanEqualAndServiceDateLessThan(any(), any()))
                .thenReturn(List.of());

        when(maintenanceReminderRepository.findAll())
                .thenReturn(List.of(reminder1, reminder2, reminder3));

        when(maintenanceReminderService.isDue(reminder1)).thenReturn(true);
        when(maintenanceReminderService.isDue(reminder2)).thenReturn(false);
        when(maintenanceReminderService.isDue(reminder3)).thenReturn(true);

        when(vehicleRepository.findAll()).thenReturn(List.of());

        DashboardResponseDTO result = dashboardService.getDashboard();

        assertEquals(2, result.getRemindersRequiringAttention());
    }

    @Test
    void shouldReturnVehicleSummaries() {
        Vehicle vehicle1 = new Vehicle(
                "BMW", "M3", "WI12345", 2020, 45000
        );

        Vehicle vehicle2 = new Vehicle(
                "Audi", "A4", "WA54321", 2019, 80000
        );

        when(vehicleRepository.count()).thenReturn(2L);
        when(serviceRecordRepository.findTotalCost())
                .thenReturn(BigDecimal.ZERO);
        when(serviceRecordRepository.findCurrentMonthCost())
                .thenReturn(BigDecimal.ZERO);

        when(serviceRecordRepository
                .findByServiceDateGreaterThanEqualAndServiceDateLessThan(any(), any()))
                .thenReturn(List.of());

        when(maintenanceReminderRepository.findAll())
                .thenReturn(List.of());

        when(vehicleRepository.findAll())
                .thenReturn(List.of(vehicle1, vehicle2));

        DashboardResponseDTO result = dashboardService.getDashboard();

        assertEquals(2, result.getVehicles().size());

        assertEquals("BMW", result.getVehicles().get(0).getBrand());
        assertEquals("M3", result.getVehicles().get(0).getModel());
        assertEquals(45000, result.getVehicles().get(0).getCurrentMileage());

        assertEquals("Audi", result.getVehicles().get(1).getBrand());
        assertEquals("A4", result.getVehicles().get(1).getModel());
        assertEquals(80000, result.getVehicles().get(1).getCurrentMileage());
    }
}
