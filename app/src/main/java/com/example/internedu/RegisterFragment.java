package com.example.internedu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class RegisterFragment extends Fragment {

    private EditText etFullName, etMobile;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etFullName = view.findViewById(R.id.etFullName);
        etMobile = view.findViewById(R.id.etMobile);
        Button btnSave = view.findViewById(R.id.btnSave);
        ProgressBar progressBar = view.findViewById(R.id.progressBar);

        btnSave.setOnClickListener(v -> {
            String fullName = etFullName.getText().toString().trim();
            String mobile = etMobile.getText().toString().trim();

            if (!Validators.isValidName(fullName)) {
                etFullName.setError("Enter your full name");
                return;
            }
            if (!Validators.isValidMobile(mobile)) {
                etMobile.setError("Enter a valid 10-digit mobile number");
                return;
            }

            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
            if (currentUser == null) {
                Toast.makeText(getContext(), "Session expired, please sign up again", Toast.LENGTH_LONG).show();
                return;
            }

            progressBar.setVisibility(View.VISIBLE);
            btnSave.setEnabled(false);

            Map<String, Object> profile = new HashMap<>();
            profile.put("fullName", fullName);
            profile.put("mobile", mobile);
            profile.put("email", currentUser.getEmail());

//            FirebaseFirestore.getInstance()
//                    .collection("users")
//                    .document(currentUser.getUid())
//                    .set(profile)
//                    .addOnCompleteListener(task -> {
//                        progressBar.setVisibility(View.GONE);
//                        btnSave.setEnabled(true);
//
//                        if (task.isSuccessful()) {
//                            Toast.makeText(getContext(), "Registration complete! Please log in.", Toast.LENGTH_LONG).show();
//                            // Sign out here so they log in fresh (proves credentials work)
//                            FirebaseAuth.getInstance().signOut();
//                            Navigation.findNavController(view)
//                                    .navigate(R.id.action_registerFragment_to_loginFragment);
//                        } else {
//                            Toast.makeText(getContext(),
//                                    "Failed to save profile: " + task.getException().getMessage(),
//                                    Toast.LENGTH_LONG).show();
//                        }
//                    });
            FirebaseFirestore.getInstance()
                    .collection("users")
                    .document(currentUser.getUid())
                    .set(profile)
                    .addOnCompleteListener(task -> {
                        progressBar.setVisibility(View.GONE);
                        btnSave.setEnabled(true);

                        if (task.isSuccessful()) {
                            Toast.makeText(getContext(), "Registration complete!", Toast.LENGTH_SHORT).show();
                            Navigation.findNavController(view)
                                    .navigate(R.id.action_registerFragment_to_dashboardFragment);
                        } else {
                            Toast.makeText(getContext(),
                                    "Failed to save profile: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
        });
    }
}