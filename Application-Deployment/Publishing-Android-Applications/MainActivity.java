package com.example.androidpracticals;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 24, 24, 24);

        TextView title = new TextView(this);
        title.setText("Publishing Android Applications");
        title.setTextSize(24);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("Android applications can be published through the Google Play Console.");
        info.setTextSize(18);
        layout.addView(info);

        Button button = new Button(this);
        button.setText("Show Steps");
        button.setOnClickListener(v ->
            Toast.makeText(this, "Refer to the README file for steps.", Toast.LENGTH_LONG).show()
        );
        layout.addView(button);

        setContentView(layout);
    }
}
