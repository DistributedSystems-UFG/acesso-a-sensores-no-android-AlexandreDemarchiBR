package com.example.samplemultiactivityapp;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TemperatureActivity extends AppCompatActivity {

    private SensorManager sensorManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        // Link to the layout we just created
        setContentView(R.layout.activity_temperature);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Sensor Logic
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        TextView textView = findViewById(R.id.txtTempValue);

        // Create the Access class
        new TemperatureSensorAccess(sensorManager, textView);
    }

    public void backButtonClickTemp(View view) {
        finish();
    }
}