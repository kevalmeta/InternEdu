package com.example.internedu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class TrainingFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_training, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        view.findViewById(R.id.btnBack).setOnClickListener(v ->
                Navigation.findNavController(view).navigateUp());

        RecyclerView rv = view.findViewById(R.id.rvTraining);
        TextView tvEmptyState = view.findViewById(R.id.tvEmptyState);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) return;

        FirebaseFirestore.getInstance()
                .collection("users")
                .document(currentUser.getUid())
                .collection("enrollments")
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    List<TrainingAdapter.EnrolledItem> items = new ArrayList<>();
                    for (var doc : querySnapshot.getDocuments()) {
                        String title = doc.getString("title");
                        String category = doc.getString("category");
                        String duration = doc.getString("duration");
                        items.add(new TrainingAdapter.EnrolledItem(title, category,duration));
                    }

                    if (items.isEmpty()) {
                        tvEmptyState.setVisibility(View.VISIBLE);
                    } else {
                        rv.setAdapter(new TrainingAdapter(items));
                    }
                });
    }
}