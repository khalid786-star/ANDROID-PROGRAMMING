package com.example.androidpracticals;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class MainActivity extends Activity {

    EditText text;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        text = findViewById(R.id.editText);
        Button save = findViewById(R.id.saveButton);
        Button read = findViewById(R.id.readButton);

        save.setOnClickListener(v -> {
            try {
                FileOutputStream fout = openFileOutput("myfile.txt", MODE_PRIVATE);
                fout.write(text.getText().toString().getBytes());
                fout.close();
                Toast.makeText(this, "File Saved", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "Error Saving File", Toast.LENGTH_SHORT).show();
            }
        });

        read.setOnClickListener(v -> {
            try {
                FileInputStream fin = openFileInput("myfile.txt");
                byte[] data = new byte[fin.available()];
                fin.read(data);
                fin.close();
                text.setText(new String(data));
            } catch (Exception e) {
                Toast.makeText(this, "File Not Found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
