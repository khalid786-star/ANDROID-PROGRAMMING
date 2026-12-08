package com.example.androidpracticals;

import android.app.*;
import android.os.*;
import android.content.*;
import android.widget.*;

public class MainActivity extends Activity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        Button button = findViewById(R.id.button1);

        button.setText("Set Alarm");

        button.setOnClickListener(v -> {
            AlarmManager alarm = (AlarmManager)
                getSystemService(ALARM_SERVICE);

            Intent intent = new Intent(this, MyReceiver.class);

            PendingIntent pi = PendingIntent.getBroadcast(
                this, 0, intent,
                PendingIntent.FLAG_UPDATE_CURRENT |
                PendingIntent.FLAG_IMMUTABLE
            );

            alarm.set(
                AlarmManager.RTC_WAKEUP,
                System.currentTimeMillis() + 5000,
                pi
            );

            Toast.makeText(this, "Alarm Set", Toast.LENGTH_SHORT).show();
        });
    }
}
