package com.example.technospacce;


import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class splash_screen extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        // Delay for 2 seconds before switching activities
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(splash_screen.this, login.class);
            startActivity(intent);
            finish(); // Close SplashActivity so the user cannot return to it
        }, 2000);
    }
}

