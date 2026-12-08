package com.example.androidpracticals;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.io.File;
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
                File folder = getExternalFilesDir(null);

                if (folder == null) {
                    Toast.makeText(this, "Storage unavailable", Toast.LENGTH_SHORT).show();
                    return;
                }

                File file = new File(folder, "myfile.txt");
                FileOutputStream fout = new FileOutputStream(file);
                fout.write(text.getText().toString().getBytes());
                fout.close();

                Toast.makeText(this, "File Saved", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "Error Saving File", Toast.LENGTH_SHORT).show();
            }
        });

        read.setOnClickListener(v -> {
            try {
                File folder = getExternalFilesDir(null);

                if (folder == null) {
                    Toast.makeText(this, "Storage unavailable", Toast.LENGTH_SHORT).show();
                    return;
                }

                File file = new File(folder, "myfile.txt");
                FileInputStream fin = new FileInputStream(file);
                byte[] data = new byte[(int) file.length()];
                fin.read(data);
                fin.close();

                text.setText(new String(data));
            } catch (Exception e) {
                Toast.makeText(this, "File Not Found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
