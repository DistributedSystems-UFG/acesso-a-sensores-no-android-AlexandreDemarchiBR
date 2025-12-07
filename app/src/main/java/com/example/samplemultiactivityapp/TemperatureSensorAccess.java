package com.example.samplemultiactivityapp;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.widget.TextView;

public class TemperatureSensorAccess implements SensorEventListener {
    private SensorManager sensorManager;
    private Sensor mTemp; // Renamed variable
    private TextView sensor_field;

    TemperaturePublisher tp; // Using our new publisher

    public TemperatureSensorAccess(SensorManager sm, TextView tv){
        tp = new TemperaturePublisher(tv);
        sensorManager = sm;
        sensor_field = tv;

        // 2. This is the critical change: We ask for the TEMPERATURE sensor
        mTemp = sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE);

        if (mTemp != null) {
            sensorManager.registerListener(this, mTemp, SensorManager.SENSOR_DELAY_NORMAL);
        } else {
            sensor_field.setText("Sensor indisponível");
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Do nothing
    }

    @Override
    public final void onSensorChanged(SensorEvent event) {
        // 3. Get the value
        float celsius = event.values[0];

        // Update screen
        sensor_field.setText(String.format("%.1f °C", celsius));

        // Send to MQTT
        tp.publishSensor();
    }

    @Override
    protected void finalize() {
        sensorManager.unregisterListener(this);
        if (tp != null) {
            tp.disconnect();
        }
    }
}