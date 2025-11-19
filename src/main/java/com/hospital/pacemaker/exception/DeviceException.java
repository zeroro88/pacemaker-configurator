package com.hospital.pacemaker.exception;

/**
 * Custom exception for device-related errors
 */
public class DeviceException extends Exception {
    
    public DeviceException(String message) {
        super(message);
    }
    
    public DeviceException(String message, Throwable cause) {
        super(message, cause);
    }
}