package com.hospital.pacemaker.model;

/**
 * Represents a pacemaker device with its configuration and settings
 */
public class PacemakerDevice {
    private String deviceId;
    private String model;
    private String firmwareVersion;
    
    // TODO: Add pacemaker-specific fields
    
    public PacemakerDevice(String deviceId, String model, String firmwareVersion) {
        this.deviceId = deviceId;
        this.model = model;
        this.firmwareVersion = firmwareVersion;
    }
    
    // Getters and setters
    public String getDeviceId() {
        return deviceId;
    }
    
    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }
    
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public String getFirmwareVersion() {
        return firmwareVersion;
    }
    
    public void setFirmwareVersion(String firmwareVersion) {
        this.firmwareVersion = firmwareVersion;
    }
}