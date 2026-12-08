package com.example.androidpracticals;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;

public class MainActivity extends Activity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        Log.d("Lifecycle", "onCreate");
    }

    protected void onStart() {
        super.onStart();
        Log.d("Lifecycle", "onStart");
    }

    protected void onResume() {
        super.onResume();
        Log.d("Lifecycle", "onResume");
    }

    protected void onPause() {
        super.onPause();
        Log.d("Lifecycle", "onPause");
    }

    protected void onStop() {
        super.onStop();
        Log.d("Lifecycle", "onStop");
    }

    protected void onRestart() {
        super.onRestart();
        Log.d("Lifecycle", "onRestart");
    }

    protected void onDestroy() {
        super.onDestroy();
        Log.d("Lifecycle", "onDestroy");
    }
}
