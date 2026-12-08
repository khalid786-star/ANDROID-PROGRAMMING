package com.example.eventhandling;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {    ProgressBar progressBar;
    int progress = 50;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        progressBar = findViewById(R.id.progressBar);
        progressBar.setProgress(progress);
    }

    public void fun(View view) {
        progress += 10;

        if (progress > 100) {
            progress = 0;
        }

        progressBar.setProgress(progress);

        Toast.makeText(this, "Progress: " + progress + "%",
                Toast.LENGTH_SHORT).show();
    }
}
