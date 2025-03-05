package com.example.technospacce;


import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

public class MembersFragment extends Fragment {

    private RecyclerView rvMembers;
    private MemberAdapter adapter;
    private List<Member> memberList;

    public MembersFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_members, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rvMembers = view.findViewById(R.id.rvMembers);
        rvMembers.setLayoutManager(new LinearLayoutManager(requireContext()));

        // Sample Data
        memberList = new ArrayList<>();
        memberList.add(new Member("Isabel Costa", "Lola Zink", "Yesterday", "10/09/2018", "Improve LinkedIn Profile"));
        memberList.add(new Member("John Doe", "Jane Smith", "Today", "12/12/2023", "Practice Java"));

        adapter = new MemberAdapter(memberList);
        rvMembers.setAdapter(adapter);
    }
}