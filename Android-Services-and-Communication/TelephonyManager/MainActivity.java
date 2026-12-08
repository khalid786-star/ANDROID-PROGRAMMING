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

        button.setText("Get Phone Type");

        button.setOnClickListener(v -> {
            TelephonyManager tm = (TelephonyManager)
                getSystemService(TELEPHONY_SERVICE);

            int type = tm.getPhoneType();

            if (type == TelephonyManager.PHONE_TYPE_GSM) {
                result.setText("Phone Type: GSM");
            } else if (type == TelephonyManager.PHONE_TYPE_CDMA) {
                result.setText("Phone Type: CDMA");
            } else {
                result.setText("Phone Type: None or Unknown");
            }
        });
    }
}
