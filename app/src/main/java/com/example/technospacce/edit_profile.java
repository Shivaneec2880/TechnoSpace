package com.example.technospacce;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.HashMap;
import java.util.Map;

public class edit_profile extends Fragment {

    private TextInputEditText etName, etBio, etSlack, etLocation, etOccupation, etOrganization, etSkills, etInterests;
    private Button btnSave;
    private FirebaseFirestore db;
    private FirebaseAuth auth;
    private ListenerRegistration userListener;
    private String userId;

    public edit_profile() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_edit_profile, container, false);

        // Initialize Firebase
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();

        if (user != null) {
            userId = user.getUid();  // Get the authenticated user's UID
        } else {
            Toast.makeText(getContext(), "User not logged in!", Toast.LENGTH_SHORT).show();
            return view;
        }

        // Get UI elements
        etName = view.findViewById(R.id.etName);
        etBio = view.findViewById(R.id.etBio);
        etSlack = view.findViewById(R.id.etSlack);
        etLocation = view.findViewById(R.id.etLocation);
        etOccupation = view.findViewById(R.id.etOccupation);
        etOrganization = view.findViewById(R.id.etOrganization);
        etSkills = view.findViewById(R.id.etSkills);
        etInterests = view.findViewById(R.id.etInterests);
        btnSave = view.findViewById(R.id.btnSave);

        // Load user data from Firestore
        loadUserData();

        // Save button listener
        btnSave.setOnClickListener(v -> saveProfileData());

        return view;
    }

    private void loadUserData() {
        if (userId == null) return;  // Ensure user is authenticated

        DocumentReference userRef = db.collection("users").document(userId);
        userListener = userRef.addSnapshotListener((documentSnapshot, e) -> {
            if (e != null) {
                Toast.makeText(getContext(), "Error loading profile", Toast.LENGTH_SHORT).show();
                return;
            }

            if (documentSnapshot != null && documentSnapshot.exists()) {
                etName.setText(documentSnapshot.getString("name"));
                etBio.setText(documentSnapshot.getString("bio"));
                etSlack.setText(documentSnapshot.getString("slack"));
                etLocation.setText(documentSnapshot.getString("location"));
                etOccupation.setText(documentSnapshot.getString("occupation"));
                etOrganization.setText(documentSnapshot.getString("organization"));
                etSkills.setText(documentSnapshot.getString("skills"));
                etInterests.setText(documentSnapshot.getString("interests"));
            }
        });
    }

    private void saveProfileData() {
        if (userId == null) return;  // Ensure user is authenticated

        Map<String, Object> userProfile = new HashMap<>();
        userProfile.put("name", etName.getText().toString().trim());
        userProfile.put("bio", etBio.getText().toString().trim());
        userProfile.put("slack", etSlack.getText().toString().trim());
        userProfile.put("location", etLocation.getText().toString().trim());
        userProfile.put("occupation", etOccupation.getText().toString().trim());
        userProfile.put("organization", etOrganization.getText().toString().trim());
        userProfile.put("skills", etSkills.getText().toString().trim());
        userProfile.put("interests", etInterests.getText().toString().trim());

        db.collection("users").document(userId)
                .update(userProfile)
                .addOnSuccessListener(aVoid -> Toast.makeText(getContext(), "Profile Updated", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(getContext(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (userListener != null) {
            userListener.remove();
        }
    }
}