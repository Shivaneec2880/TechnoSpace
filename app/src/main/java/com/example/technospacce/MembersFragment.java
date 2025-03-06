package com.example.technospacce;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class MembersFragment extends Fragment {

    private RecyclerView recyclerView;
    private MemberAdapter memberAdapter;
    private List<Member> memberList;

    public static MembersFragment createMembersFragment() {
        return new MembersFragment();
    }

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_members, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        memberList = new ArrayList<>();
        memberAdapter = new MemberAdapter(getContext(), memberList);
        recyclerView.setAdapter(memberAdapter);

        loadMembers();

        return view;
    }

    private void loadMembers() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        // Query to get members from Firestore
        db.collection("users")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    // Clear the existing member list before adding new data
                    memberList.clear();
                    if (queryDocumentSnapshots.isEmpty()) {
                        Log.d("Firestore", "No members found.");
                    } else {
                        Log.d("Firestore", "Members loaded successfully.");
                        // Loop through the documents and create member objects
                        for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                            String name = document.contains("name") ? document.getString("name") : "";
                            String username = document.contains("username") ? document.getString("username") : "";
                            String email = document.contains("email") ? document.getString("email") : "";
                            String role = document.contains("role") ? document.getString("role") : "";

                            Member member = new Member();
                            member.setName(name);
                            member.setUsername(username);
                            member.setEmail(email);
                            member.setRole(role);

                            memberList.add(member);
                        }
                        // Notify adapter that data has changed
                        memberAdapter.notifyDataSetChanged();
                    }
                })
                .addOnFailureListener(e -> {
                    // Log the error and show a toast message
                    Log.e("Firestore", "Failed to load members: " + e.getMessage());
                    Toast.makeText(getContext(), "Failed to load members: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}