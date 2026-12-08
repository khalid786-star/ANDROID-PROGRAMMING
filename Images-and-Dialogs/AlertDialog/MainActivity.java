package com.example.imagesanddialogs;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void fun(View view) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("Confirmation");
        builder.setMessage("Do you want to continue?");

        builder.setPositiveButton("Yes", (dialog, which) ->
                dialog.dismiss());

        builder.setNegativeButton("No", (dialog, which) ->
                dialog.dismiss());

        builder.show();
    }
}
