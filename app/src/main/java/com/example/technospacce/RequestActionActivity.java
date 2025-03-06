package com.example.technospacce;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Transaction;
import com.google.firebase.firestore.QuerySnapshot;

public class RequestActionActivity extends AppCompatActivity {

    public static final String EXTRA_USERNAME = "username";
    private static final String TAG = "RequestActionActivity";
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_action);

        username = getIntent().getStringExtra(EXTRA_USERNAME);

        Button btnAccept = findViewById(R.id.btnAccept);
        Button btnDelete = findViewById(R.id.btnDelete);
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        btnAccept.setOnClickListener(v -> {
            db.collection("requests")
                    .whereEqualTo("senderUsername", username)  // or "receiverUsername"
                    .limit(1)
                    .get()
                    .addOnSuccessListener(querySnapshot -> {
                        if (!querySnapshot.isEmpty()) {
                            DocumentReference requestRef = querySnapshot.getDocuments().get(0).getReference();
                            String senderUsername = querySnapshot.getDocuments().get(0).getString("senderUsername");
                            String receiverUsername = querySnapshot.getDocuments().get(0).getString("receiverUsername");

                            if (senderUsername == null || receiverUsername == null) {
                                Toast.makeText(this, "Missing usernames", Toast.LENGTH_SHORT).show();
                                return;
                            }

                            CollectionReference usersRef = db.collection("users");

                            usersRef.whereEqualTo("username", senderUsername).limit(1).get()
                                    .addOnSuccessListener(senderQuery -> {
                                        if (!senderQuery.isEmpty()) {
                                            DocumentReference senderRef = senderQuery.getDocuments().get(0).getReference();

                                            usersRef.whereEqualTo("username", receiverUsername).limit(1).get()
                                                    .addOnSuccessListener(receiverQuery -> {
                                                        if (!receiverQuery.isEmpty()) {
                                                            DocumentReference receiverRef = receiverQuery.getDocuments().get(0).getReference();

                                                            db.runTransaction((Transaction.Function<Void>) transaction -> {
                                                                Log.d(TAG, "Updating status and relations");
                                                                transaction.update(requestRef, "status", "accepted");
                                                                transaction.update(senderRef, "relations",
                                                                        com.google.firebase.firestore.FieldValue.arrayUnion(receiverUsername));
                                                                transaction.update(receiverRef, "relations",
                                                                        com.google.firebase.firestore.FieldValue.arrayUnion(senderUsername));
                                                                return null;
                                                            }).addOnSuccessListener(aVoid ->
                                                                    Toast.makeText(this, "Request Accepted", Toast.LENGTH_SHORT).show()
                                                            ).addOnFailureListener(e -> {
                                                                Log.e(TAG, "Transaction failed", e);
                                                                Toast.makeText(this, "Accept failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                                                            });
                                                        } else {
                                                            Toast.makeText(this, "Receiver not found", Toast.LENGTH_SHORT).show();
                                                        }
                                                    });
                                        } else {
                                            Toast.makeText(this, "Sender not found", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                        } else {
                            Toast.makeText(this, "Request not found", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .addOnFailureListener(e -> {
                        Log.e(TAG, "Query failed", e);
                        Toast.makeText(this, "Query failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    });
        });

        btnDelete.setOnClickListener(v -> {
            db.collection("requests")
                    .whereEqualTo("senderUsername", username)
                    .limit(1)
                    .get()
                    .addOnSuccessListener(querySnapshot -> {
                        if (!querySnapshot.isEmpty()) {
                            querySnapshot.getDocuments().get(0).getReference().delete()
                                    .addOnSuccessListener(unused ->
                                            Toast.makeText(this, "Request Deleted", Toast.LENGTH_SHORT).show())
                                    .addOnFailureListener(e ->
                                            Toast.makeText(this, "Delete Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                        } else {
                            Toast.makeText(this, "No matching request to delete", Toast.LENGTH_SHORT).show();
                        }
                    });
        });
    }
}