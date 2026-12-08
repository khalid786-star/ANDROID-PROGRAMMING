package com.example.androidpracticals;

import android.app.*;
import android.os.*;
import android.media.*;
import android.net.*;
import android.widget.*;

public class MainActivity extends Activity {

    MediaPlayer player;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        Button play = findViewById(R.id.button1);
        Button stop = findViewById(R.id.button2);

        play.setText("Start Music");
        stop.setText("Stop Music");

        play.setOnClickListener(v -> {
            if (player == null) {
                Uri uri = RingtoneManager.getDefaultUri(
                    RingtoneManager.TYPE_RINGTONE);
                player = MediaPlayer.create(this, uri);
            }

            if (player != null && !player.isPlaying()) {
                player.setLooping(true);
                player.start();
            }
        });

        stop.setOnClickListener(v -> {
            if (player != null) {
                player.release();
                player = null;
            }
        });
    }

    protected void onDestroy() {
        if (player != null) {
            player.release();
            player = null;
        }
        super.onDestroy();
    }
}
