package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second); // links to activity_second.xml

        // === Find buttons from XML ===
        Button loginButton = findViewById(R.id.loginButton);
        Button signUpButton = findViewById(R.id.signUpButton);

        // === Log In button → go back to MainActivity ===
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SecondActivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // optional: closes SecondActivity
            }
        });

        // === Sign Up button → show Toast + go to LandingActivity ===
        signUpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Show message
                Toast.makeText(
                        SecondActivity.this,
                        "You are officially an Avenger",
                        Toast.LENGTH_SHORT
                ).show();

                // Go to LandingActivity
                Intent intent = new Intent(SecondActivity.this, LandingActivity.class);
                startActivity(intent);
                finish(); // optional
            }
        });
    }
}
