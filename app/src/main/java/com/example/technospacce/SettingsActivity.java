package com.example.technospacce;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_settings);

        // Find UI elements
        TextView tvFeedback = findViewById(R.id.tvFeedback);
        TextView tvAbout = findViewById(R.id.tvAbout);
        TextView tvLogout = findViewById(R.id.tvLogout);
        TextView tvResetPassword = findViewById(R.id.tvResetPassword);

        // Open FeedbackActivity
        tvFeedback.setOnClickListener(v -> startActivity(new Intent(SettingsActivity.this, FeedbackActivity.class)));

        // Open AboutActivity
        tvAbout.setOnClickListener(v -> startActivity(new Intent(SettingsActivity.this, about.class)));

        // Logout Functionality
        tvLogout.setOnClickListener(v -> logoutUser());

        // Open ChangePasswordFragment
        tvResetPassword.setOnClickListener(v -> openChangePasswordFragment());
    }

    private void logoutUser() {
        // Clear user session if necessary (e.g., SharedPreferences or FirebaseAuth.signOut())
        Intent intent = new Intent(SettingsActivity.this, login.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clear back stack
        startActivity(intent);
        finish(); // Close settings activity
    }

    private void openChangePasswordFragment() {
        // Create a FrameLayout dynamically to hold the fragment
        FrameLayout fragmentContainer = new FrameLayout(this);
        fragmentContainer.setId(View.generateViewId()); // Assign a unique ID to the container

        // Set layout parameters to wrap content and center it
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,   // Width fills the parent
                FrameLayout.LayoutParams.MATCH_PARENT    // Height fills the parent
        );
        params.gravity = Gravity.CENTER; // Center the fragment on the screen
        fragmentContainer.setLayoutParams(params);

        // Set the background color of the container to make it opaque
        fragmentContainer.setBackgroundColor(getResources().getColor(android.R.color.white)); // Set opaque white background

        // Add the container to the root layout (root layout should be a ViewGroup)
        ViewGroup rootLayout = findViewById(android.R.id.content);
        rootLayout.addView(fragmentContainer);

        // Start a fragment transaction to replace the container with the change_password fragment
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(fragmentContainer.getId(), new change_password()); // Replace with change_password fragment
        transaction.addToBackStack(null); // Allow back navigation
        transaction.commit(); // Commit the transaction
    }
}
