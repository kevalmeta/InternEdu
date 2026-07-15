package com.example.internedu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class InternshipDetailFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_internship_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        int id = getArguments() != null ? getArguments().getInt("internshipId", 0) : 0;
        Internship item = InternshipRepository.getById(id);
        if (item == null) return;

        view.findViewById(R.id.btnBack).setOnClickListener(v ->
                Navigation.findNavController(view).navigateUp());

        ((TextView) view.findViewById(R.id.tvTitle)).setText(item.title);
        ((TextView) view.findViewById(R.id.tvCategory)).setText(item.category);
        ((TextView) view.findViewById(R.id.tvStartDate)).setText(item.startDate);
        ((TextView) view.findViewById(R.id.tvDuration)).setText(item.duration);
        ((TextView) view.findViewById(R.id.tvPrice)).setText(item.price);
        ((TextView) view.findViewById(R.id.tvDescription)).setText(item.description);

        fillChips(view.findViewById(R.id.chipGroupSkills), item.skills);
        fillChips(view.findViewById(R.id.chipGroupTools), item.tools);
        fillChips(view.findViewById(R.id.chipGroupPerks), item.perks);

        fillBulletList(view.findViewById(R.id.containerBenefits), item.benefits);
        fillBulletList(view.findViewById(R.id.containerLearningOutcomes), item.learningOutcomes);
        fillBulletList(view.findViewById(R.id.containerWhoCanApply), item.whoCanApply);


        Button btnApplyNow = view.findViewById(R.id.btnApplyNow);

        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        String internshipDocId = String.valueOf(item.id);

        if (currentUser != null) {
            FirebaseFirestore.getInstance()
                    .collection("users")
                    .document(currentUser.getUid())
                    .collection("enrollments")
                    .document(internshipDocId)
                    .get()
                    .addOnSuccessListener(doc -> {
                        if (doc.exists()) {
                            btnApplyNow.setText("Applied");
                            btnApplyNow.setEnabled(false);
                        }
                    });
        }

        btnApplyNow.setOnClickListener(v -> {
            if (currentUser == null) return;

            Map<String, Object> enrollment = new HashMap<>();
            enrollment.put("internshipId", item.id);
            enrollment.put("title", item.title);
            enrollment.put("category", item.category);
            enrollment.put("price", item.price);
            enrollment.put("duration",item.duration);
            enrollment.put("enrolledAt", System.currentTimeMillis());

            FirebaseFirestore.getInstance()
                    .collection("users")
                    .document(currentUser.getUid())
                    .collection("enrollments")
                    .document(internshipDocId)
                    .set(enrollment)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(getContext(), "Applied successfully!", Toast.LENGTH_SHORT).show();
                        btnApplyNow.setText("Applied");
                        btnApplyNow.setEnabled(false);
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(getContext(), "Failed to apply: " + e.getMessage(), Toast.LENGTH_LONG).show());
        });
    }
    private void fillChips(ChipGroup group, String[] values) {
        group.removeAllViews();
        for (String value : values) {
            Chip chip = new Chip(getContext());
            chip.setText(value);
            chip.setClickable(false);
            chip.setCheckable(false);
            group.addView(chip);
        }
    }

    private void fillBulletList(LinearLayout container, String[] values) {
        container.removeAllViews();
        for (String value : values) {
            TextView tv = new TextView(getContext());
            tv.setText("✔  " + value);
            tv.setTextSize(13);
            tv.setTextColor(0xFF2B2320);
            tv.setPadding(0, 4, 0, 4);
            container.addView(tv);
        }
    }
}