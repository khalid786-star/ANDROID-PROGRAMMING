package com.example.explicitintents;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void fun(View view) {
        Intent intent = new Intent(MainActivity.this, MainActivity.class);
        Toast.makeText(this, "Explicit Intent Created", Toast.LENGTH_SHORT).show();
        startActivity(intent);
    }
}
