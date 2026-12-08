package com.example.androidpracticals;

import android.app.*;
import android.os.*;
import android.content.*;
import android.net.*;
import android.widget.*;

public class MainActivity extends Activity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        Button button = findViewById(R.id.button1);
        button.setText("Send Email");

        button.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:"));
            intent.putExtra(Intent.EXTRA_EMAIL,
                new String[]{"example@gmail.com"});
            intent.putExtra(Intent.EXTRA_SUBJECT, "Android Practical");
            intent.putExtra(Intent.EXTRA_TEXT, "Hello!");

            startActivity(Intent.createChooser(intent, "Send Email"));
        });
    }
}
