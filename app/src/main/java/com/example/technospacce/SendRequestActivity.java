package com.example.technospacce;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class SendRequestActivity extends AppCompatActivity {

    private TextView tvOtherUserName;
    private EditText tvRequestEndDate, etRequestNotes;
    private RadioGroup rgCurrentUserRole;
    private RadioButton btnMentorRadio, btnMenteeRadio;
    private Button btnSendRequest;

    private String receiverUsername;
    private String receiverName;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_send_request);

        // Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // UI references
        tvOtherUserName = findViewById(R.id.tvOtherUserName);
        tvRequestEndDate = findViewById(R.id.tvRequestEndDate);
        etRequestNotes = findViewById(R.id.etRequestNotes);
        rgCurrentUserRole = findViewById(R.id.rgCurrentUserRole);
        btnMentorRadio = findViewById(R.id.btnMentorRadio);
        btnMenteeRadio = findViewById(R.id.btnMenteeRadio);
        btnSendRequest = findViewById(R.id.btnSendRequest);

        // Get receiver info from intent
        receiverUsername = getIntent().getStringExtra("username");
        receiverName = getIntent().getStringExtra("name");
        if (receiverName != null) {
            tvOtherUserName.setText(receiverName);
        }

        btnSendRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String endDate = tvRequestEndDate.getText().toString().trim();
                String notes = etRequestNotes.getText().toString().trim();

                int selectedRoleId = rgCurrentUserRole.getCheckedRadioButtonId();
                String role = "";
                if (selectedRoleId == btnMentorRadio.getId()) {
                    role = "Mentor";
                } else if (selectedRoleId == btnMenteeRadio.getId()) {
                    role = "Mentee";
                }

                if (role.isEmpty() || endDate.isEmpty()) {
                    Toast.makeText(SendRequestActivity.this, "Please fill in all required fields.", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Get sender (current) user info from Firebase Auth
                if (mAuth.getCurrentUser() == null) {
                    Toast.makeText(SendRequestActivity.this, "User not logged in.", Toast.LENGTH_SHORT).show();
                    return;
                }

                String senderEmail = mAuth.getCurrentUser().getEmail();
                if (senderEmail == null || senderEmail.isEmpty()) {
                    senderEmail = mAuth.getCurrentUser().getUid(); // fallback to UID
                }

                String senderName = mAuth.getCurrentUser().getDisplayName();
                if (senderName == null || senderName.isEmpty()) {
                    senderName = "Unknown";
                }

                // Debug toast
                Toast.makeText(SendRequestActivity.this, "Sending as: " + senderEmail, Toast.LENGTH_SHORT).show();

                // Build request data
                Map<String, Object> request = new HashMap<>();
                request.put("senderUsername", senderEmail);
                request.put("senderName", senderName);
                request.put("receiverUsername", receiverUsername);
                request.put("receiverName", receiverName != null ? receiverName : "Unknown");
                request.put("endDate", endDate);
                request.put("notes", notes);
                request.put("role", role);
                request.put("status", "pending");

                // Save to Firestore
                db.collection("requests")
                        .add(request)
                        .addOnSuccessListener(documentReference -> {
                            Toast.makeText(SendRequestActivity.this, "Request sent!", Toast.LENGTH_SHORT).show();
                            finish(); // or go back to previous activity
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(SendRequestActivity.this, "Failed to send request: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        });
            }
        });
    }
}