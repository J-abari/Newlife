package com.example.newlife;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Name_input extends AppCompatActivity {

    private EditText etFullName;
    private Button btnProceed;
    private ProgressBar progressBar;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_name_input);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        etFullName = findViewById(R.id.etFullName);
        btnProceed = findViewById(R.id.btnProceed);
        progressBar = findViewById(R.id.progressBar);

        // Retrieve existing name from Firestore
        loadUserName();

        btnProceed.setOnClickListener(v -> {
            String fullName = etFullName.getText().toString().trim();
            if (TextUtils.isEmpty(fullName)) {
                etFullName.setError("Please enter your name");
                etFullName.requestFocus();
                return;
            }

            // Save/update the name in Firestore
            saveUserName(fullName);
        });
    }

    private void loadUserName() {
        if (mAuth.getCurrentUser() != null) {
            progressBar.setVisibility(View.VISIBLE);
            String userId = mAuth.getCurrentUser().getUid();

            db.collection("users").document(userId).get()
                    .addOnSuccessListener(documentSnapshot -> {
                        progressBar.setVisibility(View.GONE);
                        if (documentSnapshot.exists()) {
                            String fullName = documentSnapshot.getString("fullName");
                            if (fullName != null && !fullName.isEmpty()) {
                                etFullName.setText(fullName);
                            }
                        }
                    })
                    .addOnFailureListener(e -> {
                        progressBar.setVisibility(View.GONE);
                        Toast.makeText(Name_input.this, "Failed to load name: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        }
    }

    private void saveUserName(String fullName) {
        if (mAuth.getCurrentUser() != null) {
            progressBar.setVisibility(View.VISIBLE);
            String userId = mAuth.getCurrentUser().getUid();

            // Use set with merge option instead of update
            Map<String, Object> userData = new HashMap<>();
            userData.put("fullName", fullName);
            userData.put("email", mAuth.getCurrentUser().getEmail());
            userData.put("uid", userId);

            db.collection("users").document(userId)
                    .set(userData)  // Changed from update() to set()
                    .addOnSuccessListener(aVoid -> {
                        progressBar.setVisibility(View.GONE);
                        Toast.makeText(Name_input.this, "Name saved successfully!", Toast.LENGTH_SHORT).show();

                        // Go to Teacher_Profiles next
                        Intent intent = new Intent(Name_input.this, Teacher_profiles.class);
                        intent.putExtra("fullName", fullName);
                        startActivity(intent);
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        progressBar.setVisibility(View.GONE);
                        Toast.makeText(Name_input.this, "Failed to save name: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    });
        }
    }
}
