package com.autotrack.exception;

public class ServiceRecordNotFoundException extends RuntimeException {
    public ServiceRecordNotFoundException(Long id) {
        super("Service record with id: " + id + " not found");
    }
}
