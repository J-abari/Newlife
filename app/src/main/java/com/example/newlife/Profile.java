package com.example.newlife;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Profile extends AppCompatActivity {

    private LinearLayout layoutSubjects;
    private TextView txtStudentName;

    private final int[] subjectColors = {
            0xFFFFC107, // Amber
            0xFF8BC34A, // Light Green
            0xFF03A9F4, // Light Blue
            0xFFFF5722, // Deep Orange
            0xFF9C27B0, // Purple
            0xFF4CAF50, // Green
            0xFF009688, // Teal
            0xFFFF9800  // Orange
    };

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        txtStudentName = findViewById(R.id.txtStudentName);
        layoutSubjects = findViewById(R.id.layoutSubjects);

        String fullName = getIntent().getStringExtra("studentFullName");
        if (fullName == null || fullName.trim().isEmpty()) {
            fullName = "Student";
        }

        // Make it final so it can be used in lambda expressions
        final String finalFullName = fullName;

        txtStudentName.setText(finalFullName);

        // Updated list with 8 subjects
        String[] subjects = {"Math", "Science", "Kiswahili", "Games",
                "Religious Education", "Agriculture",
                "Information Technology", "Creative Arts"};

        for (int i = 0; i < subjects.length; i++) {
            String subject = subjects[i];
            String teacher = getIntent().getStringExtra(subject);
            if (teacher == null) teacher = "Not selected";

            TextView subjectView = new TextView(this);
            subjectView.setText(subject + ": " + teacher);
            subjectView.setTextSize(18);
            subjectView.setTextColor(Color.WHITE);
            subjectView.setPadding(30, 30, 30, 30);
            subjectView.setBackgroundColor(subjectColors[i % subjectColors.length]);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 20);
            subjectView.setLayoutParams(params);

            layoutSubjects.addView(subjectView);
        }

        // Add Back Button
        Button btnBack = new Button(this);
        btnBack.setText("← Back to Subject Selection");
        btnBack.setBackgroundColor(0xFF00897B);
        btnBack.setTextColor(Color.WHITE);
        btnBack.setPadding(40, 30, 40, 30);

        LinearLayout.LayoutParams backParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        backParams.setMargins(0, 30, 0, 20);
        btnBack.setLayoutParams(backParams);

        btnBack.setOnClickListener(v -> {
            finish(); // Go back to MainActivity
        });

        layoutSubjects.addView(btnBack);
    }
}

