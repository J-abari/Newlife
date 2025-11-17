package com.example.newlife;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Settings extends AppCompatActivity {

    private TextView tvUserName, tvUserEmail;
    private Button btnEditProfile, btnResetSelections, btnLogout;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        tvUserName = findViewById(R.id.tvUserName);
        tvUserEmail = findViewById(R.id.tvUserEmail);
        btnEditProfile = findViewById(R.id.btnEditProfile);
        btnResetSelections = findViewById(R.id.btnResetSelections);
        btnLogout = findViewById(R.id.btnLogout);

        // Load user information
        loadUserInfo();

        btnEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.this, Name_input.class);
            startActivity(intent);
        });

        btnResetSelections.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Reset Selections")
                    .setMessage("Are you sure you want to reset all teacher selections?")
                    .setPositiveButton("Yes", (dialog, which) -> resetSelections())
                    .setNegativeButton("No", null)
                    .show();
        });

        btnLogout.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Logout")
                    .setMessage("Are you sure you want to logout?")
                    .setPositiveButton("Yes", (dialog, which) -> logout())
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    private void loadUserInfo() {
        if (mAuth.getCurrentUser() != null) {
            String userId = mAuth.getCurrentUser().getUid();
            String email = mAuth.getCurrentUser().getEmail();

            tvUserEmail.setText("Email: " + (email != null ? email : "N/A"));

            db.collection("users").document(userId).get()
                    .addOnSuccessListener(documentSnapshot -> {
                        if (documentSnapshot.exists()) {
                            String fullName = documentSnapshot.getString("fullName");
                            tvUserName.setText("Name: " + (fullName != null ? fullName : "N/A"));
                        }
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(Settings.this, "Failed to load user info", Toast.LENGTH_SHORT).show();
                    });
        }
    }

    private void resetSelections() {
        if (mAuth.getCurrentUser() != null) {
            String userId = mAuth.getCurrentUser().getUid();

            Map<String, Object> updates = new HashMap<>();
            updates.put("selections", new HashMap<String, String>());

            db.collection("users").document(userId)
                    .update(updates)
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(Settings.this, "Selections reset successfully!", Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(Settings.this, "Failed to reset selections", Toast.LENGTH_SHORT).show();
                    });
        }
    }

    private void logout() {
        mAuth.signOut();
        Intent intent = new Intent(Settings.this, Login.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
    }
}
