package com.example.technospacce;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class edit_profile extends Fragment {

    private EditText etName, etBio, etSlack, etLocation, etOccupation, etOrganization, etSkills, etInterests;
    private RadioGroup rgMentorship;
    private RadioButton rbMentor, rbMentee;
    private Button btnSave;
    private TextView tvUsername, tvEmail;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private String userId;

    public edit_profile() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_edit_profile, container, false);

        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        if (mAuth.getCurrentUser() != null) {
            userId = mAuth.getCurrentUser().getUid();
        } else {
            Toast.makeText(getContext(), "User not logged in", Toast.LENGTH_SHORT).show();
            return view;
        }

        // Initialize UI components
        tvUsername = view.findViewById(R.id.tvUsername);
        tvEmail = view.findViewById(R.id.tvEmail);
        etName = view.findViewById(R.id.etName);
        etBio = view.findViewById(R.id.etBio);
        etSlack = view.findViewById(R.id.etSlack);
        etLocation = view.findViewById(R.id.etLocation);
        etOccupation = view.findViewById(R.id.etOccupation);
        etOrganization = view.findViewById(R.id.etOrganization);
        etSkills = view.findViewById(R.id.etSkills);
        etInterests = view.findViewById(R.id.etInterests);
        rgMentorship = view.findViewById(R.id.rgMentorship);
        rbMentor = view.findViewById(R.id.rbMentor);
        rbMentee = view.findViewById(R.id.rbMentee);
        btnSave = view.findViewById(R.id.btnSave);

        // Load user data
        loadUserProfile();

        // Save button click event
        btnSave.setOnClickListener(v -> saveUserProfile());

        return view;
    }

    private void loadUserProfile() {
        DocumentReference userRef = db.collection("users").document(userId);

        userRef.get().addOnSuccessListener(documentSnapshot -> {
            if (documentSnapshot.exists()) {
                tvUsername.setText(documentSnapshot.getString("username"));
                tvEmail.setText(documentSnapshot.getString("email"));
                etName.setText(documentSnapshot.getString("name"));
                etBio.setText(documentSnapshot.getString("bio"));
                etSlack.setText(documentSnapshot.getString("slack"));
                etLocation.setText(documentSnapshot.getString("location"));
                etOccupation.setText(documentSnapshot.getString("occupation"));
                etOrganization.setText(documentSnapshot.getString("organization"));
                etSkills.setText(documentSnapshot.getString("skills"));
                etInterests.setText(documentSnapshot.getString("interests"));

                String mentorship = documentSnapshot.getString("mentorship");
                if ("mentor".equals(mentorship)) {
                    rbMentor.setChecked(true);
                } else if ("mentee".equals(mentorship)) {
                    rbMentee.setChecked(true);
                }
            } else {
                Toast.makeText(getContext(), "Profile not found", Toast.LENGTH_SHORT).show();
            }
        }).addOnFailureListener(e ->
                Toast.makeText(getContext(), "Error loading profile: " + e.getMessage(), Toast.LENGTH_SHORT).show()
        );
    }

    private void saveUserProfile() {
        String name = etName.getText().toString().trim();
        String bio = etBio.getText().toString().trim();
        String slack = etSlack.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String occupation = etOccupation.getText().toString().trim();
        String organization = etOrganization.getText().toString().trim();
        String skills = etSkills.getText().toString().trim();
        String interests = etInterests.getText().toString().trim();
        String mentorship = rbMentor.isChecked() ? "mentor" : rbMentee.isChecked() ? "mentee" : "";

        Map<String, Object> userProfile = new HashMap<>();
        userProfile.put("name", name);
        userProfile.put("bio", bio);
        userProfile.put("slack", slack);
        userProfile.put("location", location);
        userProfile.put("occupation", occupation);
        userProfile.put("organization", organization);
        userProfile.put("skills", skills);
        userProfile.put("interests", interests);
        userProfile.put("mentorship", mentorship);

        db.collection("users").document(userId)
                .update(userProfile)
                .addOnSuccessListener(aVoid ->
                        Toast.makeText(getContext(), "Profile updated successfully", Toast.LENGTH_SHORT).show()
                )
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(), "Failed to update profile: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }
}