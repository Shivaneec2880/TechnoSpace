package com.example.technospacce;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class SignUp extends AppCompatActivity {

    TextInputEditText etName, etUsername, etEmail, etPassword, etConfirmPassword;
    RadioGroup radioGroup;
    CheckBox cbTC;
    Button btnSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);

        TextInputLayout tilName = findViewById(R.id.tiName);
        etName = (TextInputEditText) tilName.getEditText();

        tilName = findViewById(R.id.tiUsername);
        etUsername = (TextInputEditText) tilName.getEditText();

        tilName = findViewById(R.id.tiEmail);
        etEmail = (TextInputEditText) tilName.getEditText();

        tilName = findViewById(R.id.tiPassword);
        etPassword = (TextInputEditText) tilName.getEditText();

        tilName = findViewById(R.id.tiConfirmPassword);
        etConfirmPassword = (TextInputEditText) tilName.getEditText();


        radioGroup = findViewById(R.id.radio_group);

        cbTC = findViewById(R.id.cbTC);
        Button buttonsignup = findViewById(R.id.btnSignUp);
        buttonsignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignUp.this, MainActivity.class);
                startActivity(intent);
                saveUserToFirestore();
            }
        });




        Button buttonlogin = findViewById(R.id.btnLogin);
        buttonlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignUp.this, login.class);
                startActivity(intent);
            }
        });
    }

    private void saveUserToFirestore() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        String name = Objects.requireNonNull(etName.getText()).toString().trim();
        String username = Objects.requireNonNull(etUsername.getText()).toString().trim();
        String email = Objects.requireNonNull(etEmail.getText()).toString().trim();
        String password = Objects.requireNonNull(etPassword.getText()).toString().trim(); // Avoid storing plain passwords
        String confirmPassword = Objects.requireNonNull(etConfirmPassword.getText()).toString().trim();

        // Validate inputs
        if (name.isEmpty() || username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get selected role
        int selectedId = radioGroup.getCheckedRadioButtonId();
        String role = "None";
        if (selectedId == R.id.cbMentor) {
            role = "Mentor";
        } else if (selectedId == R.id.cbMentee) {
            role = "Mentee";
        } else if (selectedId == R.id.cbBoth) {
            role = "Both";
        }

        boolean termsAccepted = cbTC.isChecked();
        if (!termsAccepted) {
            Toast.makeText(this, "You must accept the terms and conditions!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create a user object
        Map<String, Object> user = new HashMap<>();
        user.put("name", name);
        user.put("username", username);
        user.put("email", email);
        user.put("role", role);
        user.put("termsAccepted", termsAccepted);
        user.put("password",password);
        user.put("confirmpassword",confirmPassword);

        // Save user to Firestore (Avoid storing passwords directly)
        db.collection("users").document(username) // Using username as the document ID
                .set(user, SetOptions.merge())  // Merge to prevent overwriting all data
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void aVoid) {
                        Toast.makeText(SignUp.this, "Sign-up Successful!", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(SignUp.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}