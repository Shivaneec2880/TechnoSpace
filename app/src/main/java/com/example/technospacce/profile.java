package com.example.technospacce;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

public class profile extends Fragment {

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private String userId;

    private Switch switchAvailableToMentor, switchNeedMentorship;
    private TextInputEditText etUserName, etEmail, etBio, etSlackUsername, etLocation, etOrganization, etOccupation, etSkills, etInterests;
    private TextInputLayout tiUserName, tiEmail, tiBio, tiSlackUsername, tiLocation, tiOrganization, tiOccupation, tiSkills, tiInterests;

    public profile() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Get the current user ID
        if (mAuth.getCurrentUser() != null) {
            userId = mAuth.getCurrentUser().getUid();
        } else {
            Toast.makeText(getContext(), "User not logged in", Toast.LENGTH_SHORT).show();
            return view;
        }

        // Bind UI components properly
        tiUserName = view.findViewById(R.id.tiUserName);
        tiEmail = view.findViewById(R.id.tiEmail);
        tiBio = view.findViewById(R.id.tiBio);
        tiSlackUsername = view.findViewById(R.id.tiSlackUsername);
        tiLocation = view.findViewById(R.id.tiLocation);
        tiOrganization = view.findViewById(R.id.tiOrganization);
        tiOccupation = view.findViewById(R.id.tiOccupation);
        tiSkills = view.findViewById(R.id.tiSkills);
        tiInterests = view.findViewById(R.id.tiInterests);

        // Initialize TextInputEditText views
        etUserName = view.findViewById(R.id.etUserName);
        etEmail = view.findViewById(R.id.etEmail);
        etBio = view.findViewById(R.id.etBio);
        etSlackUsername = view.findViewById(R.id.etSlackUsername);
        etLocation = view.findViewById(R.id.etLocation);
        etOrganization = view.findViewById(R.id.etOrganization);
        etOccupation = view.findViewById(R.id.etOccupation);
        etSkills = view.findViewById(R.id.etSkills);
        etInterests = view.findViewById(R.id.etInterests);

        // Debugging logs
        if (etSlackUsername == null) {
            Log.e("ProfileFragment", "etSlackUsername is NULL");
        }

        // Load user profile data
        loadUserProfile();

        return view;
    }

    private void loadUserProfile() {
        if (userId == null) {
            Log.e("ProfileFragment", "userId is NULL, cannot fetch profile");
            return;
        }

        DocumentReference userRef = db.collection("users").document(userId);

        userRef.get().addOnSuccessListener(documentSnapshot -> {
            if (documentSnapshot.exists()) {
                Log.d("ProfileFragment", "Document found, updating UI");

                // Debug log to check if views are null
                Log.d("ProfileFragment", "etUserName: " + (etUserName != null));
                Log.d("ProfileFragment", "etSlackUsername: " + (etSlackUsername != null));

                // Populate UI fields safely
                if (etUserName != null && documentSnapshot.contains("name")) {
                    etUserName.setText(documentSnapshot.getString("name"));
                }
                if (etEmail != null && documentSnapshot.contains("email")) {
                    etEmail.setText(documentSnapshot.getString("email"));
                }
                if (etBio != null && documentSnapshot.contains("bio")) {
                    etBio.setText(documentSnapshot.getString("bio"));
                }
                if (etSlackUsername != null && documentSnapshot.contains("slack")) {
                    etSlackUsername.setText(documentSnapshot.getString("slack"));
                } else {
                    Log.e("ProfileFragment", "etSlackUsername is NULL or field missing in Firestore");
                }
                if (etLocation != null && documentSnapshot.contains("location")) {
                    etLocation.setText(documentSnapshot.getString("location"));
                }
                if (etOccupation != null && documentSnapshot.contains("occupation")) {
                    etOccupation.setText(documentSnapshot.getString("occupation"));
                }
                if (etOrganization != null && documentSnapshot.contains("organization")) {
                    etOrganization.setText(documentSnapshot.getString("organization"));
                }
                if (etSkills != null && documentSnapshot.contains("skills")) {
                    etSkills.setText(documentSnapshot.getString("skills"));
                }
                if (etInterests != null && documentSnapshot.contains("interests")) {
                    etInterests.setText(documentSnapshot.getString("interests"));
                }

                if (switchAvailableToMentor != null && documentSnapshot.contains("mentorship")) {
                    switchAvailableToMentor.setChecked(documentSnapshot.getBoolean("availableToMentor"));
                }
                if (switchNeedMentorship != null && documentSnapshot.contains("mentee")) {
                    switchNeedMentorship.setChecked(documentSnapshot.getBoolean("needMentorship"));
                }
            } else {
                Toast.makeText(getContext(), "Profile not found", Toast.LENGTH_SHORT).show();
                Log.e("ProfileFragment", "Profile not found in Firestore");
            }
        }).addOnFailureListener(e -> {
            Toast.makeText(getContext(), "Error loading profile: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            Log.e("ProfileFragment", "Error loading profile: " + e.getMessage());
        });
    }
}