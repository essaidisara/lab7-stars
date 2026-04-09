package com.example.lab7_stars.screens;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab7_stars.R;

public class WelcomeESSActivity extends AppCompatActivity {

    private ImageView essLogoView;
    private TextView essWelcomeText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome_ess);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        essLogoView = findViewById(R.id.essLogoView);
        essWelcomeText = findViewById(R.id.essWelcomeText);

        essLogoView.setScaleX(0.5f);
        essLogoView.setScaleY(0.5f);
        essLogoView.setAlpha(0f);

        essLogoView.animate()
                .alpha(1f)
                .rotation(360f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(2000)
                .start();

        essWelcomeText.setAlpha(0f);
        essWelcomeText.animate()
                .alpha(1f)
                .setDuration(1200)
                .setStartDelay(500)
                .start();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(WelcomeESSActivity.this, CelebritiesListESSActivity.class);
            startActivity(intent);
            finish();
        }, 3000);
    }
}