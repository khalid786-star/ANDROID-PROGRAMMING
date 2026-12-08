package com.example.eventhandling;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {    EditText nameInput;
    CheckBox checkBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        checkBox = findViewById(R.id.checkBox);
    }

    public void fun(View view) {
        String name = nameInput.getText().toString().trim();

        if (name.isEmpty()) {
            nameInput.setError("Enter your name");
            return;
        }

        String message = "Welcome, " + name;

        if (checkBox.isChecked()) {
            message += ". You agreed.";
        } else {
            message += ". You have not agreed.";
        }

        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
