package com.example.androidpracticals;

import android.app.*;
import android.os.*;
import android.telephony.*;
import android.widget.*;

public class MainActivity extends Activity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        Button button = findViewById(R.id.button1);
        TextView result = findViewById(R.id.result);

        button.setText("Divide Message");

        button.setOnClickListener(v -> {
            SmsManager sms = SmsManager.getDefault();

            String message = "Hello! This is an Android SMS practical.";

            java.util.ArrayList<String> parts =
                sms.divideMessage(message);

            result.setText("Number of SMS Parts: " + parts.size());
        });
    }
}
