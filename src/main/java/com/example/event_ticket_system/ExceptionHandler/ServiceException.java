package com.example.event_ticket_system.ExceptionHandler;

public class ServiceException extends RuntimeException {
    public ServiceException(String message) {
        super(message);
    }
}
