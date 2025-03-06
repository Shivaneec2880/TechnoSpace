package com.example.technospacce;

import static android.content.ContentValues.TAG;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class RequestsFragment extends Fragment {

    private RecyclerView recyclerView;
    private RequestAdapter requestAdapter;
    private FirebaseFirestore db;
    private String currentUserUsername;

    public RequestsFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        db = FirebaseFirestore.getInstance();
        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            currentUserUsername = FirebaseAuth.getInstance().getCurrentUser().getEmail();
            FirebaseAuth mAuth = FirebaseAuth.getInstance();
            String email = mAuth.getCurrentUser().getEmail();

            FirebaseFirestore.getInstance()
                    .collection("users")
                    .whereEqualTo("email", email)
                    .get()
                    .addOnSuccessListener(queryDocumentSnapshots -> {
                        if (!queryDocumentSnapshots.isEmpty()) {
                            currentUserUsername = queryDocumentSnapshots.getDocuments()
                                    .get(0).getString("username");

                            Log.d(TAG, "Fetched current user's username: " + currentUserUsername);

                            fetchRequests(); // Only call fetchRequests after you have the correct username
                        } else {
                            Log.e(TAG, "No user found with email: " + email);
                        }
                    })
                    .addOnFailureListener(e -> Log.e(TAG, "Failed to fetch username", e));// use UID if more reliable
        } else {
            currentUserUsername = "unknown@example.com";
        }
        Log.d(TAG, "Current user: " + currentUserUsername);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_requests, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        requestAdapter = new RequestAdapter(new ArrayList<>());
        recyclerView.setAdapter(requestAdapter);

        fetchRequests();

        return view;
    }

    private void fetchRequests() {
        db.collection("requests")
                .whereEqualTo("receiverUsername", currentUserUsername)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        List<Request> requestList = new ArrayList<>();
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            Request request = document.toObject(Request.class);
                            requestList.add(request);
                        }
                        Log.d(TAG, "Fetched " + requestList.size() + " requests");
                        requestAdapter.updateRequests(requestList);
                    } else {
                        Log.w(TAG, "Error getting documents.", task.getException());
                    }
                });
    }
}