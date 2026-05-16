package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;


public class Main {
    public static void main(String[] args) throws Exception {

        // JSON в реальном виде как шлёт ESP32 (snake_case)
        String json = "{"
                + "\"device_id\": \"ESP32-001\","
                + "\"command\": \"SENSOR_DATA\","
                + "\"temperature\": 24.5,"
                + "\"humidity\": 60,"
                + "\"led_status\": \"OFF\""
                + "}";

        ObjectMapper mapper = new ObjectMapper();

        DeviceCommand command = mapper.readValue(json, DeviceCommand.class);

        System.out.println("=== Данные от ESP32 ===");
        System.out.println("Устройство : " + command.getDeviceId());
        System.out.println("Команда    : " + command.getCommand());
        System.out.println("Температура: " + command.getTemperature() + "°C");
        System.out.println("Влажность  : " + command.getHumidity() + "%");
        System.out.println("LED        : " + command.getLedStatus());

        if (command.getTemperature() > 80) {
            System.out.println("⚠ ПЕРЕГРЕВ!");
        } else {
            System.out.println("✓ Температура в норме");
        }
    }
}