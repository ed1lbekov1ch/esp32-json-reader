# ESP32 JSON Reader 🔌

Java Maven проект для чтения JSON-команд от IoT устройства ESP32.

## Стек
- Java 17
- Maven
- Jackson 2.15.2 (парсинг JSON)

## Что делает
Читает JSON-команду от ESP32 устройства и обрабатывает данные:
- температура, влажность, статус LED
- предупреждение при перегреве (> 80°C)

## Пример JSON от устройства
{"device_id": "ESP32-001", "command": "SENSOR_DATA", 
 "temperature": 24.5, "humidity": 60, "led_status": "OFF"}
