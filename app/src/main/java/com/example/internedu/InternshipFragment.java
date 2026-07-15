package com.example.internedu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class InternshipFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_internship, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageButton btnBack = view.findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> Navigation.findNavController(view).navigateUp());

        RecyclerView rv = view.findViewById(R.id.rvInternships);
        rv.setLayoutManager(new GridLayoutManager(getContext(), 2));

        InternshipAdapter adapter = new InternshipAdapter(
                InternshipRepository.getAll(),
                internship -> {
                    Bundle args = new Bundle();
                    args.putInt("internshipId", internship.id);
                    Navigation.findNavController(view)
                            .navigate(R.id.action_internshipFragment_to_internshipDetailFragment, args);
                }
        );
        rv.setAdapter(adapter);
    }
}