package com.andresmarnez.tournamentmanagementservice.exception.service;

public class BadRequestServiceException extends RuntimeException {

    public BadRequestServiceException(String message) {
        super(message);
    }

    public BadRequestServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
