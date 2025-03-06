package com.example.technospacce;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class login extends AppCompatActivity {

    private EditText etEmailOrUsername, etPassword;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initialize Firebase Auth & Firestore
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Initialize UI elements
        etEmailOrUsername = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        Button buttonLogin = findViewById(R.id.btnLogin);
        Button buttonSignUp = findViewById(R.id.btnSignUp);
        TextView tvForgotPassword = findViewById(R.id.tvForgotPassword); // Forgot Password TextView

        // Handle login button click
        buttonLogin.setOnClickListener(v -> {
            String emailOrUsername = etEmailOrUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (emailOrUsername.isEmpty() || password.isEmpty()) {
                Toast.makeText(login.this, "Please enter email/username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // First, try signing in using email
            if (emailOrUsername.contains("@")) {
                signInWithEmail(emailOrUsername, password);
            } else {
                signInWithUsername(emailOrUsername, password);
            }
        });

        // Navigate to SignUp activity
        buttonSignUp.setOnClickListener(v -> {
            Intent intent = new Intent(login.this, SignUp.class);
            startActivity(intent);
        });

        // Navigate to Forgot Password activity
        tvForgotPassword.setOnClickListener(v -> {
            Intent intent = new Intent(login.this, ForgotPasswordActivity.class);
            startActivity(intent);
        });
    }

    // Try signing in with email and password
    private void signInWithEmail(String email, String password) {
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        savePasswordToFirestore(email, password);  // Save password to Firestore
                    } else {
                        Toast.makeText(login.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // Try signing in with username and password
    private void signInWithUsername(String username, String password) {
        db.collection("users")
                .whereEqualTo("username", username.toLowerCase()) // Ensure lowercase comparison
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        for (DocumentSnapshot document : task.getResult()) {
                            String email = document.getString("email");
                            String storedPassword = document.getString("password");

                            if (storedPassword != null && storedPassword.equals(password)) {
                                savePasswordToFirestore(email, password);  // Save password to Firestore
                                return;
                            }
                        }
                        Toast.makeText(login.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(login.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(login.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    // Save password to Firestore
    private void savePasswordToFirestore(String email, String newPassword) {
        db.collection("users")
                .whereEqualTo("email", email)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    for (DocumentSnapshot document : queryDocumentSnapshots.getDocuments()) {
                        String userId = document.getId(); // Get Firestore document ID

                        Map<String, Object> updates = new HashMap<>();
                        updates.put("password", newPassword);

                        db.collection("users").document(userId)
                                .update(updates)
                                .addOnSuccessListener(aVoid -> {
                                    navigateToMain();
                                })
                                .addOnFailureListener(e -> Toast.makeText(login.this, "Failed to update password", Toast.LENGTH_SHORT).show());
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(login.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    // Navigate to MainActivity after successful login
    private void navigateToMain() {
        startActivity(new Intent(login.this, MainActivity.class));
        finish();
    }
}