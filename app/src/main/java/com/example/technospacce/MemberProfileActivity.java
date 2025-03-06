package com.example.technospacce;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.os.AsyncTask;

import java.io.InputStream;
import java.net.URL;

import de.hdodenhof.circleimageview.CircleImageView;

public class MemberProfileActivity extends AppCompatActivity {

    private TextView tvName, tvUsername, tvSlackUsername, tvAvailableToMentor,
            tvNeedMentoring, tvInterests, tvBio, tvLocation, tvOccupation,
            tvOrganization, tvSkills;
    private CircleImageView profileImageView;
    private Button btnSendRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_profile);

        // Initialize views
        profileImageView = findViewById(R.id.circleImageView);
        tvName = findViewById(R.id.tvName);
        tvUsername = findViewById(R.id.tvUsername);
        tvSlackUsername = findViewById(R.id.tvSlackUsername);
        tvAvailableToMentor = findViewById(R.id.tvAvailableToMentor);
        tvNeedMentoring = findViewById(R.id.tvNeedMentoring);
        tvInterests = findViewById(R.id.tvInterests);
        tvBio = findViewById(R.id.tvBio);
        tvLocation = findViewById(R.id.tvLocation);
        tvOccupation = findViewById(R.id.tvOccupation);
        tvOrganization = findViewById(R.id.tvOrganization);
        tvSkills = findViewById(R.id.tvSkills);
        btnSendRequest = findViewById(R.id.btnSendRequest); // Added button

        // Retrieve member data passed via the Intent
        String name = getIntent().getStringExtra("name");
        String username = getIntent().getStringExtra("username");
        String slackUsername = getIntent().getStringExtra("slackUsername");
        String availableToMentor = getIntent().getStringExtra("availableToMentor");
        String needMentoring = getIntent().getStringExtra("needMentoring");
        String interests = getIntent().getStringExtra("interests");
        String bio = getIntent().getStringExtra("bio");
        String location = getIntent().getStringExtra("location");
        String occupation = getIntent().getStringExtra("occupation");
        String organization = getIntent().getStringExtra("organization");
        String skills = getIntent().getStringExtra("skills");
        String profileImageUrl = getIntent().getStringExtra("profileImageUrl");

        // Set values to TextViews
        tvName.setText(name != null ? name : "No Name");
        tvUsername.setText(username != null ? "@" + username : "@unknown");
        tvSlackUsername.setText(slackUsername != null ? slackUsername : "No Slack Username");
        tvAvailableToMentor.setText(availableToMentor != null ? availableToMentor : "Not Available");
        tvNeedMentoring.setText(needMentoring != null ? needMentoring : "No");
        tvInterests.setText(interests != null ? interests : "No Interests");
        tvBio.setText(bio != null ? bio : "No Bio");
        tvLocation.setText(location != null ? location : "No Location");
        tvOccupation.setText(occupation != null ? occupation : "No Occupation");
        tvOrganization.setText(organization != null ? organization : "No Organization");
        tvSkills.setText(skills != null ? skills : "No Skills");

        // Load profile image from URL if available
        if (profileImageUrl != null && !profileImageUrl.isEmpty()) {
            new DownloadImageTask(profileImageView).execute(profileImageUrl);
        } else {
            profileImageView.setImageResource(R.drawable.ic_person_placeholder);
        }

        // Handle Send Request button click
        btnSendRequest.setOnClickListener(v -> {
            Intent intent = new Intent(MemberProfileActivity.this, SendRequestActivity.class);
            // Optionally pass data to SendRequestActivity
            intent.putExtra("username", username);
            intent.putExtra("name", name);
            startActivity(intent);
        });
    }

    // AsyncTask to download the image
    private static class DownloadImageTask extends AsyncTask<String, Void, Bitmap> {
        private CircleImageView imageView;

        public DownloadImageTask(CircleImageView imageView) {
            this.imageView = imageView;
        }

        @Override
        protected Bitmap doInBackground(String... urls) {
            String imageUrl = urls[0];
            Bitmap bitmap = null;
            try {
                InputStream inputStream = new URL(imageUrl).openStream();
                bitmap = BitmapFactory.decodeStream(inputStream);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return bitmap;
        }

        @Override
        protected void onPostExecute(Bitmap result) {
            if (result != null) {
                imageView.setImageBitmap(result);
            } else {
                imageView.setImageResource(R.drawable.ic_person_placeholder);
            }
        }
    }
}