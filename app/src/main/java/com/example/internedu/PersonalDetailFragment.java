package com.example.internedu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.HashMap;
import java.util.Map;

public class PersonalDetailFragment extends Fragment {

    private EditText tvFirstName, tvLastName, tvMobile;
    private TextView tvFullName, tvEmail;
    private Button btnEditProfile;
    private boolean isEditing = false;
    private FirebaseUser currentUser;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_personal_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        view.findViewById(R.id.btnBack).setOnClickListener(v ->
                Navigation.findNavController(view).navigateUp());

        tvFullName = view.findViewById(R.id.tvFullName);
        tvEmail = view.findViewById(R.id.tvEmail);
        tvMobile = view.findViewById(R.id.tvMobile);
        tvFirstName = view.findViewById(R.id.tvFirstName);
        tvLastName = view.findViewById(R.id.tvLastName);
        btnEditProfile = view.findViewById(R.id.btnEditProfile);

        currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) return;

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        // Load personal details
        db.collection("users").document(currentUser.getUid())
                .get()
                .addOnSuccessListener((DocumentSnapshot doc) -> {
                    if (!doc.exists()) return;

                    String fullName = doc.getString("fullName");
                    String mobile = doc.getString("mobile");

                    tvFullName.setText(fullName != null ? fullName : "User");
                    tvEmail.setText(currentUser.getEmail());
                    tvMobile.setText(mobile != null ? mobile : "-");

                    if (fullName != null && fullName.trim().contains(" ")) {
                        String[] parts = fullName.trim().split(" ", 2);
                        tvFirstName.setText(parts[0]);
                        tvLastName.setText(parts[1]);
                    } else {
                        tvFirstName.setText(fullName != null ? fullName : "-");
                        tvLastName.setText("-");
                    }
                });

        // Edit / Save button click
        btnEditProfile.setOnClickListener(v -> {
            if (!isEditing) {
                tvFirstName.setEnabled(true);
                tvLastName.setEnabled(true);
                tvMobile.setEnabled(true);
                tvFirstName.requestFocus();
                btnEditProfile.setText("Save Changes");
                isEditing = true;
            } else {
                saveProfileChanges();
            }
        });
    }

    private void saveProfileChanges() {
        String firstName = tvFirstName.getText().toString().trim();
        String lastName = tvLastName.getText().toString().trim();
        String mobile = tvMobile.getText().toString().trim();

        if (!Validators.isValidName(firstName)) {
            tvFirstName.setError("Enter a valid first name");
            return;
        }
        if (!Validators.isValidMobile(mobile)) {
            tvMobile.setError("Enter a valid 10-digit mobile number");
            return;
        }

        String fullName = lastName.isEmpty() ? firstName : firstName + " " + lastName;
        Map<String, Object> updates = new HashMap<>();
        updates.put("fullName", fullName);
        updates.put("mobile", mobile);

        FirebaseFirestore.getInstance()
                .collection("users")
                .document(currentUser.getUid())
                .set(updates, SetOptions.merge())
                .addOnSuccessListener(unused -> {
                    Toast.makeText(getContext(), "Profile updated", Toast.LENGTH_SHORT).show();
                    tvFullName.setText(fullName);

                    tvFirstName.setEnabled(false);
                    tvLastName.setEnabled(false);
                    tvMobile.setEnabled(false);
                    btnEditProfile.setText("Edit Profile");
                    isEditing = false;
                })
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(), "Failed to update: " + e.getMessage(), Toast.LENGTH_LONG).show());
    }
}