package com.example.eventhandling;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {    CheckBox checkBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        checkBox = findViewById(R.id.checkBox);
    }

    public void fun(View view) {
        String message = checkBox.isChecked()
                ? "You accepted the terms."
                : "Please accept the terms.";

        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
