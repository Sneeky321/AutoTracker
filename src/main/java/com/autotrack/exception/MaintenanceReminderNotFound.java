package com.autotrack.exception;

public class MaintenanceReminderNotFound extends RuntimeException {
    public MaintenanceReminderNotFound(Long id)
    {
        super("Maintenance reminder with id: " + id + " not found");
    }
}
