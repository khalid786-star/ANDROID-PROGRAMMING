package com.example.eventhandling;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {    TimePicker timePicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        timePicker = findViewById(R.id.timePicker);
    }

    public void fun(View view) {
        int hour = timePicker.getHour();
        int minute = timePicker.getMinute();

        String time = String.format("%02d:%02d", hour, minute);

        Toast.makeText(this, "Selected Time: " + time,
                Toast.LENGTH_LONG).show();
    }
}
