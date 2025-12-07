package com.example.samplemultiactivityapp;

import android.widget.TextView;

import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient;
import com.hivemq.client.mqtt.mqtt5.Mqtt5Client;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class SensorPublisher {

    // Configurações MQTT
    private final String MQTT_BROKER = "broker.hivemq.com";  // ou seu broker
    private final int MQTT_PORT = 1883;
    private final String MQTT_TOPIC = "ufg/2025/lightlevel";

    private TextView sensorField;
    private Mqtt5BlockingClient client;
    public SensorPublisher(TextView tv) {
        sensorField = tv;
        initializeAndConnect();
    }

    public void publishSensor(){
        // Only try to publish if the client exists and is connected
        if (client != null && client.getState().isConnected()) {
            try {
                client.publishWith()
                        .topic(MQTT_TOPIC)
                        .qos(MqttQos.AT_LEAST_ONCE)
                        .payload(sensorField.getText().toString().getBytes())
                        .send();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            // Optional: Try to reconnect if connection was lost
            System.out.println("Client not connected, skipping publish.");
        }
    }

    private void initializeAndConnect() {
        // Build the client object ONCE
        client = Mqtt5Client.builder()
                .identifier(UUID.randomUUID().toString())
                .serverHost(MQTT_BROKER)
                .buildBlocking();

        // Connect ONCE.
        // Note: In a production app, this should be in a background thread to avoid freezing UI.
        try {
            client.connect();
        } catch (Exception e) {
            e.printStackTrace(); // Log error if connection fails
        }
    }
    public void disconnect() {
        if (client != null && client.getState().isConnected()) {
            client.disconnect();
        }
    }
}
