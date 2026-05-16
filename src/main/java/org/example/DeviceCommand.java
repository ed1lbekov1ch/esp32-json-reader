package org.example;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DeviceCommand {

    @JsonProperty("device_id")
    private String deviceId;

    private String command;
    private double temperature;
    private int    humidity;

    @JsonProperty("led_status")
    private String ledStatus;

    public String getDeviceId()    { return deviceId; }
    public String getCommand()     { return command; }
    public double getTemperature() { return temperature; }
    public int    getHumidity()    { return humidity; }
    public String getLedStatus()   { return ledStatus; }
}
