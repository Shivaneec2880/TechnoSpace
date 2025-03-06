package com.example.technospacce;
import com.example.technospacce.Request;


import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.RequestViewHolder> {

    private List<Request> requests;

    public RequestAdapter(List<Request> requests) {
        this.requests = requests;
    }

    @NonNull
    @Override
    public RequestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the layout for each request item
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_requests_item, parent, false);
        return new RequestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RequestViewHolder holder, int position) {
        Request request = requests.get(position);
        // Set the values for the views based on the request data
        holder.tvMentorName.setText("Mentor: " + request.getSenderName());
        holder.tvMenteeName.setText("Mentee: " + request.getReceiverName());
        holder.tvEndDate.setText("End date: " + request.getEndDate());
        holder.tvNotes.setText("Notes: " + request.getNotes());
        holder.tvCreationDate.setText(""); // Optional: Add a creation date if needed
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), RequestActionActivity.class);
            intent.putExtra(RequestActionActivity.EXTRA_USERNAME, request.getSenderUsername()); // or receiverUsername based on your logic
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return requests.size();
    }

    public void updateRequests(List<Request> newRequests) {
        this.requests = newRequests;
        notifyDataSetChanged();
    }

    public static class RequestViewHolder extends RecyclerView.ViewHolder {
        TextView tvMentorName, tvCreationDate, tvMenteeName, tvEndDate, tvNotes;
        ImageView ivActionUserIndicator;

        public RequestViewHolder(View itemView) {
            super(itemView);
            tvMentorName = itemView.findViewById(R.id.tvMentorName);
            tvCreationDate = itemView.findViewById(R.id.tvCreationDate);
            tvMenteeName = itemView.findViewById(R.id.tvMenteeName);
            tvEndDate = itemView.findViewById(R.id.tvEndDate);
            tvNotes = itemView.findViewById(R.id.tvNotes);
            ivActionUserIndicator = itemView.findViewById(R.id.ivActionUserIndicator);
        }
    }
}