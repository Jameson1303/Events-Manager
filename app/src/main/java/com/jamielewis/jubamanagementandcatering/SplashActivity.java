package com.jamielewis.jubamanagementandcatering;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.widget.ImageView;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_activity);

        ImageView logo = findViewById(R.id.imgLogo);
        logo.setBackgroundResource(R.drawable.logo_animation);
        AnimationDrawable animation = (AnimationDrawable) logo.getBackground();
        animation.start();

        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, MainActivity.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.fade_out);
            finish();
        }, 2500);
    }
}
