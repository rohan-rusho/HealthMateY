package com.ultra6probro.healthmatey;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final String APP_NAME = "HealthMateY";
    private ImageView logoImageView;
    private TextView appNameText;
    private int textIndex = 0;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        logoImageView = findViewById(R.id.logoImageView);
        appNameText = findViewById(R.id.appNameText);

        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        logoImageView.startAnimation(fadeIn);

        handler.postDelayed(typingRunnable, 1500); // Start typing after fade-in

        handler.postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, MainActivity.class));
            finish();
        }, 1500 + APP_NAME.length() * 100 + 500);
    }

    private Runnable typingRunnable = new Runnable() {
        @Override
        public void run() {
            if (textIndex <= APP_NAME.length()) {
                appNameText.setText(APP_NAME.substring(0, textIndex));
                textIndex++;
                handler.postDelayed(this, 100); // Typing speed
            }
        }
    };
}
