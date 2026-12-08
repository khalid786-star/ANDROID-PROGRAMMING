package com.example.imagesanddialogs;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.ViewSwitcher;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageSwitcher imageSwitcher;
    int currentImage = 0;

    int[] images = {
            android.R.drawable.ic_menu_gallery,
            android.R.drawable.ic_menu_camera
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageSwitcher = findViewById(R.id.imageSwitcher);

        imageSwitcher.setFactory(() -> {
            ImageView imageView = new ImageView(MainActivity.this);
            imageView.setLayoutParams(new ImageSwitcher.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
            ));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            return imageView;
        });

        imageSwitcher.setImageResource(images[currentImage]);
    }

    public void fun(View view) {
        currentImage = (currentImage + 1) % images.length;
        imageSwitcher.setImageResource(images[currentImage]);
    }
}
