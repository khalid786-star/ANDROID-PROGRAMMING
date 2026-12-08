package com.example.deployingapkfiles;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);
    }

    public void fun(View view) {
        textView.setText("APK deployment process completed.");
        Toast.makeText(this, "APK Information Displayed",
                Toast.LENGTH_SHORT).show();
    }
}
