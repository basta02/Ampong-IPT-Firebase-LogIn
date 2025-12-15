package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class LandingActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    private TextView welcomeText;
    private Button logoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        // Initialize Firebase Auth & Firestore
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // === Find views ===
        welcomeText = findViewById(R.id.welcomeText); // Add this TextView in your XML
        logoutButton = findViewById(R.id.logoutButton); // Add this Button in your XML

        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            // Fetch username from Firestore
            db.collection("users").document(currentUser.getUid())
                    .get()
                    .addOnSuccessListener(documentSnapshot -> {
                        if (documentSnapshot.exists()) {
                            String username = documentSnapshot.getString("username");
                            welcomeText.setText("Welcome, " + username + "!");
                        } else {
                            welcomeText.setText("Welcome, Avenger!");
                        }
                    })
                    .addOnFailureListener(e -> {
                        welcomeText.setText("Welcome, Avenger!");
                        Toast.makeText(LandingActivity.this, "Failed to fetch user info: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        } else {
            // If user is null, redirect to MainActivity
            startActivity(new Intent(LandingActivity.this, MainActivity.class));
            finish();
        }

        // === Logout button ===
        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                mAuth.signOut();
                Toast.makeText(LandingActivity.this, "Logged out successfully", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(LandingActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
