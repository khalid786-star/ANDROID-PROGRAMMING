package com.example.androidpracticals;

import android.app.Activity;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView result = findViewById(R.id.result);
        Uri uri = Uri.parse(
            "content://com.example.androidpracticals.provider/items"
        );

        try (Cursor cursor = getContentResolver().query(
                uri, null, null, null, null)) {

            StringBuilder output = new StringBuilder();

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
                    String name = cursor.getString(
                        cursor.getColumnIndexOrThrow("name")
                    );
                    output.append(id).append(" - ").append(name).append("\n");
                } while (cursor.moveToNext());
            }

            result.setText(output.length() == 0 ? "No records found" : output);
        } catch (Exception e) {
            result.setText("Error: " + e.getMessage());
        }
    }
}
