package com.example.internedu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.Navigation;

import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class DashboardFragment extends Fragment {

    private DrawerLayout drawerLayout;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        drawerLayout = view.findViewById(R.id.drawerLayout);
        ImageButton btnMenu = view.findViewById(R.id.btnMenu);
        TextView tvUserName = view.findViewById(R.id.tvUserName);
        NavigationView navigationView = view.findViewById(R.id.navigationView);

        btnMenu.setOnClickListener(v -> drawerLayout.openDrawer(navigationView));

        setupStatCard(view, R.id.cardActiveCourses, "ACTIVE COURSES", "0");
        setupStatCard(view, R.id.cardInternships, "INTERNSHIPS", "0"); // placeholder until Firestore responds
        loadInternshipCount(view);
        setupStatCard(view, R.id.cardLiveTraining, "LIVE TRAINING", "0");

        loadUserName(tvUserName);

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_dashboard) {
                drawerLayout.closeDrawers();
                return true;
            } else if (id == R.id.nav_logout) {
                FirebaseAuth.getInstance().signOut();
                Navigation.findNavController(view)
                        .navigate(R.id.action_dashboardFragment_to_landingFragment);
                return true;
            } else if (id == R.id.nav_internship) {
                drawerLayout.closeDrawers();
                Navigation.findNavController(view)
                        .navigate(R.id.action_dashboardFragment_to_internshipFragment);
                return true;
            } else if (id == R.id.nav_training) {
                drawerLayout.closeDrawers();
                Navigation.findNavController(view)
                        .navigate(R.id.action_dashboardFragment_to_trainingFragment);
                return true;
            } else if (id == R.id.nav_personal_detail) {
                drawerLayout.closeDrawers();
                Navigation.findNavController(view)
                        .navigate(R.id.action_dashboardFragment_to_personalDetailFragment);
                return true;
            } else {
                Toast.makeText(getContext(), item.getTitle() + " - coming soon", Toast.LENGTH_SHORT).show();
                drawerLayout.closeDrawers();
                return true;
            }
        });
    }

    private void setupStatCard(View parent, int cardId, String label, String value) {
        CardView card = parent.findViewById(cardId);
        TextView tvLabel = card.findViewById(R.id.tvCardLabel);
        TextView tvValue = card.findViewById(R.id.tvCardValue);
        tvLabel.setText(label);
        tvValue.setText(value);
    }

    private void loadUserName(TextView tvUserName) {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) return;

        FirebaseFirestore.getInstance()
                .collection("users")
                .document(currentUser.getUid())
                .get()
                .addOnSuccessListener((DocumentSnapshot doc) -> {
                    if (doc.exists()) {
                        String fullName = doc.getString("fullName");
                        tvUserName.setText(fullName != null ? fullName : "User");
                    }
                });
    }

    private void loadInternshipCount(View view) {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) return;

        FirebaseFirestore.getInstance()
                .collection("users")
                .document(currentUser.getUid())
                .collection("enrollments")
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    int count = querySnapshot.size();
                    CardView card = view.findViewById(R.id.cardInternships);
                    TextView tvValue = card.findViewById(R.id.tvCardValue);
                    tvValue.setText(String.valueOf(count));
                });
    }
}