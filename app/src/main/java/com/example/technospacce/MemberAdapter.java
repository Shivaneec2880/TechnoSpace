package com.example.technospacce;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class MemberAdapter extends RecyclerView.Adapter<MemberAdapter.MemberViewHolder> {

    private Context context;
    private List<Member> memberList = new ArrayList<>();

    public MemberAdapter(Context context, List<Member> memberList) {
        this.context = context;
        if (memberList != null) {
            this.memberList = memberList;
        }
    }

    public void setMembers(List<Member> members) {
        if (members != null) {
            this.memberList = members;
        } else {
            this.memberList = new ArrayList<>();
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MemberViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_member_item, parent, false);
        return new MemberViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MemberViewHolder holder, int position) {
        if (memberList != null && !memberList.isEmpty()) {
            Member member = memberList.get(position);
            holder.fullname.setText(member.getName() != null ? member.getName() : "Unnamed");
            holder.username.setText(member.getUsername() != null ? "@" + member.getUsername() : "@unknown");

            // Set a click listener to open member profile when clicked
            holder.itemView.setOnClickListener(v -> {
                // Open the MemberProfileActivity and pass member data
                Intent intent = new Intent(context, MemberProfileActivity.class);

                // Fetch full member details from Firestore using the member's username or unique identifier
                FirebaseFirestore db = FirebaseFirestore.getInstance();
                db.collection("users")
                        .whereEqualTo("username", member.getUsername())  // Or use another unique field
                        .get()
                        .addOnSuccessListener(queryDocumentSnapshots -> {
                            if (!queryDocumentSnapshots.isEmpty()) {
                                QueryDocumentSnapshot document = (QueryDocumentSnapshot) queryDocumentSnapshots.getDocuments().get(0);

                                // Retrieve and pass member data to the intent
                                intent.putExtra("name", document.getString("name"));
                                intent.putExtra("username", document.getString("username"));
                                intent.putExtra("email", document.getString("email"));
                                intent.putExtra("role", document.getString("role"));
                                intent.putExtra("slackUsername", document.getString("slackUsername"));
                                intent.putExtra("availableToMentor", document.getBoolean("availableToMentor"));
                                intent.putExtra("needMentoring", document.getBoolean("needMentoring"));
                                intent.putExtra("interests", document.getString("interests"));
                                intent.putExtra("bio", document.getString("bio"));
                                intent.putExtra("location", document.getString("location"));
                                intent.putExtra("occupation", document.getString("occupation"));
                                intent.putExtra("organization", document.getString("organization"));
                                intent.putExtra("skills", document.getString("skills"));
                                intent.putExtra("profileImageUrl", document.getString("profileImageUrl"));

                                // Start the activity
                                context.startActivity(intent);
                            }
                        })
                        .addOnFailureListener(e -> {
                            // Handle errors
                        });
            });
        }
    }

    @Override
    public int getItemCount() {
        return memberList != null ? memberList.size() : 0;
    }

    public static class MemberViewHolder extends RecyclerView.ViewHolder {
        TextView username, fullname;

        public MemberViewHolder(@NonNull View itemView) {
            super(itemView);
            username = itemView.findViewById(R.id.username);
            fullname = itemView.findViewById(R.id.fullname);
        }
    }
}