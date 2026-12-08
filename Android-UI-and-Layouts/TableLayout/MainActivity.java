package com.example.androidpracticals;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        Button button = findViewById(R.id.button1);

        if (button != null) {
            button.setOnClickListener(v -> {
                EditText editText = findViewById(R.id.editText);

                if (editText != null) {
                    Toast.makeText(this,
                        editText.getText().toString(),
                        Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this,
                        "Button Clicked",
                        Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}
