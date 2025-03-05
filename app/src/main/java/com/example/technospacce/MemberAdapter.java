package com.example.technospacce;
import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MemberAdapter extends RecyclerView.Adapter<MemberAdapter.MemberViewHolder> {

    private final List<Member> members;

    public MemberAdapter(List<Member> members) {
        this.members = members;
    }

    @NonNull
    @Override
    public MemberViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_member_item, parent, false);
        return new MemberViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull MemberViewHolder holder, int position) {
        Member member = members.get(position);
        holder.tvMentorName.setText("Mentor: " + member.getMentorName());
        holder.tvMenteeName.setText("Mentee: " + member.getMenteeName());
        holder.tvCreationDate.setText(member.getCreationDate());
        holder.tvEndDate.setText("End Date: " + member.getEndDate());
        holder.tvNotes.setText("Notes: " + member.getNotes());
    }

    @Override
    public int getItemCount() {
        return members.size();
    }

    public static class MemberViewHolder extends RecyclerView.ViewHolder {
        TextView tvMentorName, tvMenteeName, tvCreationDate, tvEndDate, tvNotes;

        public MemberViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMentorName = itemView.findViewById(R.id.tvMentorName);
            tvMenteeName = itemView.findViewById(R.id.tvMenteeName);
            tvCreationDate = itemView.findViewById(R.id.tvCreationDate);
            tvEndDate = itemView.findViewById(R.id.tvEndDate);
            tvNotes = itemView.findViewById(R.id.tvNotes);
        }
    }
}