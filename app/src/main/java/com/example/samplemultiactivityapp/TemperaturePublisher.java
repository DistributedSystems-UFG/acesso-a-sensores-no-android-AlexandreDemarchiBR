package com.example.samplemultiactivityapp;

import android.widget.TextView;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient;
import com.hivemq.client.mqtt.mqtt5.Mqtt5Client;
import java.util.UUID;

public class TemperaturePublisher {

    // 1. Change the topic here
    private final String MQTT_TOPIC = "ufg/2025/temperature";
    private final String MQTT_BROKER = "broker.hivemq.com";

    private TextView sensorField;
    private Mqtt5BlockingClient client;

    public TemperaturePublisher(TextView tv) {
        sensorField = tv;
        initializeAndConnect();
    }

    private void initializeAndConnect() {
        try {
            client = Mqtt5Client.builder()
                    .identifier(UUID.randomUUID().toString())
                    .serverHost(MQTT_BROKER)
                    .buildBlocking();
            client.connect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void publishSensor() {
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
        }
    }

    public void disconnect() {
        if (client != null && client.getState().isConnected()) {
            client.disconnect();
        }
    }
}