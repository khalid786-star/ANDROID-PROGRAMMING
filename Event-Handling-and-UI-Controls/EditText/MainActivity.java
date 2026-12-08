package com.example.eventhandling;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {    EditText editText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editText = findViewById(R.id.editText);
    }

    public void fun(View view) {
        String value = editText.getText().toString().trim();

        if (value.isEmpty()) {
            editText.setError("Enter some text");
            return;
        }

        Toast.makeText(this, value, Toast.LENGTH_LONG).show();
    }
}
