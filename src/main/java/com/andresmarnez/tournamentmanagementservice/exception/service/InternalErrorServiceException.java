package com.andresmarnez.tournamentmanagementservice.exception.service;

public class InternalErrorServiceException extends RuntimeException {

    public InternalErrorServiceException(String message) {
        super(message);
    }

    public InternalErrorServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
