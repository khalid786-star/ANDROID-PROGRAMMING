package com.example.eventhandling;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {    EditText textBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        textBox = findViewById(R.id.textBox);
    }

    public void fun(View view) {
        String message = textBox.getText().toString().trim();

        if (message.isEmpty()) {
            textBox.setError("Enter a message");
            return;
        }

        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
