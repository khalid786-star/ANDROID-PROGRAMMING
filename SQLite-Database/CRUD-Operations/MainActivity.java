package com.khalid.database;

import android.os.Bundle;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText et1, et2, et3;
    Button insbtn, disbtn, upbtn, delbtn;
    TextView tv;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        et3 = findViewById(R.id.et3);

        insbtn = findViewById(R.id.insbtn);
        disbtn = findViewById(R.id.disbtn);
        upbtn = findViewById(R.id.upbtn);
        delbtn = findViewById(R.id.delbtn);
        tv = findViewById(R.id.tv);

        db = openOrCreateDatabase("StuDB", MODE_PRIVATE, null);

        db.execSQL(
            "CREATE TABLE IF NOT EXISTS Stu (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "name TEXT, age INTEGER)"
        );

        insbtn.setOnClickListener(v -> {
            String name = et2.getText().toString().trim();
            String ageText = et3.getText().toString().trim();

            if (name.isEmpty() || ageText.isEmpty()) {
                showMessage("Enter name and age");
                return;
            }

            try {
                int age = Integer.parseInt(ageText);

                if (age <= 0) {
                    showMessage("Age must be greater than zero");
                    return;
                }

                ContentValues values = new ContentValues();
                values.put("name", name);
                values.put("age", age);

                long result = db.insert("Stu", null, values);

                if (result != -1) {
                    showMessage("Record Inserted");
                    et1.setText("");
                    et2.setText("");
                    et3.setText("");
                    displayRecords();
                } else {
                    showMessage("Record insertion failed");
                }

            } catch (NumberFormatException e) {
                showMessage("Enter valid age");
            }
        });

        disbtn.setOnClickListener(v -> displayRecords());

        upbtn.setOnClickListener(v -> {
            String id = et1.getText().toString().trim();
            String name = et2.getText().toString().trim();
            String ageText = et3.getText().toString().trim();

            if (id.isEmpty() || name.isEmpty() || ageText.isEmpty()) {
                showMessage("Enter ID, name and age");
                return;
            }

            try {
                int studentId = Integer.parseInt(id);
                int age = Integer.parseInt(ageText);

                if (studentId <= 0 || age <= 0) {
                    showMessage("Enter valid ID and positive age");
                    return;
                }

                ContentValues values = new ContentValues();
                values.put("name", name);
                values.put("age", age);

                int rows = db.update(
                    "Stu",
                    values,
                    "id=?",
                    new String[]{String.valueOf(studentId)}
                );

                if (rows > 0) {
                    showMessage("Record Updated");
                    et1.setText("");
                    et2.setText("");
                    et3.setText("");
                    displayRecords();
                } else {
                    showMessage("Record not found");
                }

            } catch (NumberFormatException e) {
                showMessage("Enter valid ID and age");
            }
        });

        delbtn.setOnClickListener(v -> {
            String id = et1.getText().toString().trim();

            if (id.isEmpty()) {
                showMessage("Enter student ID");
                return;
            }

            try {
                int studentId = Integer.parseInt(id);

                if (studentId <= 0) {
                    showMessage("Enter valid student ID");
                    return;
                }

                int rows = db.delete(
                    "Stu",
                    "id=?",
                    new String[]{String.valueOf(studentId)}
                );

                if (rows > 0) {
                    showMessage("Record Deleted");
                    et1.setText("");
                    displayRecords();
                } else {
                    showMessage("Record not found");
                }

            } catch (NumberFormatException e) {
                showMessage("Enter valid ID");
            }
        });

        displayRecords();
    }

    private void displayRecords() {
        Cursor cursor = db.rawQuery(
            "SELECT * FROM Stu ORDER BY id",
            null
        );

        StringBuilder data = new StringBuilder();

        if (cursor.moveToFirst()) {
            do {
                data.append("ID: ").append(cursor.getInt(0))
                    .append("\nName: ").append(cursor.getString(1))
                    .append("\nAge: ").append(cursor.getInt(2))
                    .append("\n\n");
            } while (cursor.moveToNext());
        } else {
            data.append("No Records Found");
        }

        cursor.close();
        tv.setText(data.toString());
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        if (db != null && db.isOpen()) {
            db.close();
        }
        super.onDestroy();
    }
}
