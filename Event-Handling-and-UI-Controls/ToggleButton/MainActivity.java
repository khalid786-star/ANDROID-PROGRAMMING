package com.example.eventhandling;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {    ToggleButton toggleButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        toggleButton = findViewById(R.id.toggleButton);
    }

    public void fun(View view) {
        String status = toggleButton.isChecked() ? "ON" : "OFF";

        Toast.makeText(this, "Toggle is " + status,
                Toast.LENGTH_SHORT).show();
    }
}
