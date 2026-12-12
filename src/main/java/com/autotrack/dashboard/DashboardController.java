package com.autotrack.dashboard;

import com.autotrack.dashboard.dto.DashboardResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Tag(name = "Dashboard", description = "Dashboard statistics endpoints")
public class DashboardController {
    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @Operation(
            summary = "Get dashboard statistics",
            description = "Returns an overview of vehicle statistics, service costs and maintenance reminders."
    )
    @ApiResponse(responseCode = "200", description = "Dashboard statistics retrieved successfully")
    @GetMapping("/dashboard")
    public ResponseEntity<DashboardResponseDTO> getDashboard(){
        return ResponseEntity.ok(
                dashboardService.getDashboard()
        );
    }
}
