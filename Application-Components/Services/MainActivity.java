package com.example.androidpracticals;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button startButton = findViewById(R.id.startButton);
        Button stopButton = findViewById(R.id.stopButton);

        startButton.setOnClickListener(v ->
            startService(new Intent(this, MyService.class))
        );

        stopButton.setOnClickListener(v ->
            stopService(new Intent(this, MyService.class))
        );
    }
}
