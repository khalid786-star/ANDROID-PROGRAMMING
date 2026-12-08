package com.example.eventhandling;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        String[] languages = {
            "Java", "Python", "C", "C++", "JavaScript"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                languages
        );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            String selected = languages[position];

            Toast.makeText(this, "Selected: " + selected,
                    Toast.LENGTH_SHORT).show();
        });
    }

    public void fun(View view) {
        Toast.makeText(this, "Select an item from the list.",
                Toast.LENGTH_SHORT).show();
    }
}
