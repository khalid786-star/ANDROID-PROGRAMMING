package com.khalid.database;

import android.os.Bundle;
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

        db.execSQL("CREATE TABLE IF NOT EXISTS Stu " +
                "(id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, age INTEGER)");

        // INSERT
        insbtn.setOnClickListener(v -> {
            String name = et2.getText().toString().trim();
            String age = et3.getText().toString().trim();

            if (name.isEmpty() || age.isEmpty()) {
                Toast.makeText(this, "Enter name and age",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int a = Integer.parseInt(age);

                db.execSQL("INSERT INTO Stu(name, age) VALUES(?, ?)",
                        new Object[]{name, a});

                Toast.makeText(this, "Record Inserted",
                        Toast.LENGTH_SHORT).show();

                et1.setText("");
                et2.setText("");
                et3.setText("");

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Enter valid age",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // DISPLAY
        disbtn.setOnClickListener(v -> {
            Cursor c = db.rawQuery("SELECT * FROM Stu", null);
            StringBuilder data = new StringBuilder();

            if (c.moveToFirst()) {
                do {
                    data.append("ID: ").append(c.getInt(0))
                        .append("\nName: ").append(c.getString(1))
                        .append("\nAge: ").append(c.getInt(2))
                        .append("\n\n");
                } while (c.moveToNext());
            } else {
                data.append("No Records Found");
            }

            c.close();
            tv.setText(data.toString());
        });

        // UPDATE
        upbtn.setOnClickListener(v -> {
            String id = et1.getText().toString().trim();
            String name = et2.getText().toString().trim();
            String age = et3.getText().toString().trim();

            if (id.isEmpty() || name.isEmpty() || age.isEmpty()) {
                Toast.makeText(this, "Enter ID, name and age",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int i = Integer.parseInt(id);
                int a = Integer.parseInt(age);

                db.execSQL("UPDATE Stu SET name=?, age=? WHERE id=?",
                        new Object[]{name, a, i});

                Toast.makeText(this, "Record Updated",
                        Toast.LENGTH_SHORT).show();

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Enter valid ID and age",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // DELETE
        delbtn.setOnClickListener(v -> {
            String id = et1.getText().toString().trim();

            if (id.isEmpty()) {
                Toast.makeText(this, "Enter student ID",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int i = Integer.parseInt(id);

                db.execSQL("DELETE FROM Stu WHERE id=?",
                        new Object[]{i});

                Toast.makeText(this, "Record Deleted",
                        Toast.LENGTH_SHORT).show();

                et1.setText("");

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Enter valid ID",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onDestroy() {
        if (db != null && db.isOpen()) {
            db.close();
        }
        super.onDestroy();
    }
}