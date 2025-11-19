package com.hospital.pacemaker.model;

/**
 * 设备数据模型类
 */
public class DeviceData {
    private String paramName;
    private String currentValue;
    private String unit;
    private String description;

    public DeviceData(String paramName, String currentValue, String unit, String description) {
        this.paramName = paramName;
        this.currentValue = currentValue;
        this.unit = unit;
        this.description = description;
    }

    // Getters and Setters
    public String getParamName() {
        return paramName;
    }

    public void setParamName(String paramName) {
        this.paramName = paramName;
    }

    public String getCurrentValue() {
        return currentValue;
    }

    public void setCurrentValue(String currentValue) {
        this.currentValue = currentValue;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}