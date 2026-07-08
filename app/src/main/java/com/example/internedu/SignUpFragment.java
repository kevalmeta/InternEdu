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

public class SignUpFragment extends Fragment {

    private EditText etEmail, etPassword, etConfirmPassword;
    private FirebaseAuth mAuth;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_sign_up, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mAuth = FirebaseAuth.getInstance();

        etEmail = view.findViewById(R.id.etEmail);
        etPassword = view.findViewById(R.id.etPassword);
        etConfirmPassword = view.findViewById(R.id.etConfirmPassword);
        Button btnSignUp = view.findViewById(R.id.btnSignUp);
        ProgressBar progressBar = view.findViewById(R.id.progressBar);

        btnSignUp.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            if (!Validators.isValidEmail(email)) {
                etEmail.setError("Enter a valid email");
                return;
            }
            if (!Validators.isValidPassword(password)) {
                etPassword.setError("Password must be at least 6 characters");
                return;
            }
            if (!Validators.doPasswordsMatch(password, confirmPassword)) {
                etConfirmPassword.setError("Passwords do not match");
                return;
            }

            progressBar.setVisibility(View.VISIBLE);
            btnSignUp.setEnabled(false);

            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        progressBar.setVisibility(View.GONE);
                        btnSignUp.setEnabled(true);

                        if (task.isSuccessful()) {
                            Navigation.findNavController(view)
                                    .navigate(R.id.action_signUpFragment_to_registerFragment);
                        } else {
                            Toast.makeText(getContext(),
                                    "Sign up failed: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
        });
    }
}