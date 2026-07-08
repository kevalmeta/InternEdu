package com.example.internedu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

public class LandingFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_landing, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnLogin = view.findViewById(R.id.btnLogin);
        Button btnSignUp = view.findViewById(R.id.btnSignUp);

        btnLogin.setOnClickListener(v ->
                Navigation.findNavController(view).navigate(R.id.action_landingFragment_to_loginFragment));

        btnSignUp.setOnClickListener(v ->
                Navigation.findNavController(view).navigate(R.id.action_landingFragment_to_signUpFragment));
    }
}