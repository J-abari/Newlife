package com.example.newlife;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class teacher_detail extends AppCompatActivity {

    private TextView tvTeacherName, tvTeacherGender;
    private LinearLayout layoutSubjects;
    private Button btnNext, btnBack;

    private String teacherName, teacherGender, fullName;
    private String[] subjects;
    private int[] rates;

    private Map<String, SubjectSelection> selectedSubjects = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_detail);

        tvTeacherName = findViewById(R.id.tvTeacherName);
        tvTeacherGender = findViewById(R.id.tvTeacherGender);
        layoutSubjects = findViewById(R.id.layoutSubjects);
        btnNext = findViewById(R.id.btnNext);
        btnBack = findViewById(R.id.btnBack);

        // Get data from intent
        teacherName = getIntent().getStringExtra("teacherName");
        teacherGender = getIntent().getStringExtra("teacherGender");
        subjects = getIntent().getStringArrayExtra("subjects");
        rates = getIntent().getIntArrayExtra("rates");
        fullName = getIntent().getStringExtra("fullName");

        tvTeacherName.setText(teacherName);
        tvTeacherGender.setText("Gender: " + teacherGender);

        // Create subject selection cards
        createSubjectCards();

        btnNext.setOnClickListener(v -> {
            if (selectedSubjects.isEmpty()) {
                Toast.makeText(this, "Please select at least one subject", Toast.LENGTH_SHORT).show();
            } else {
                goToSummary();
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void createSubjectCards() {
        for (int i = 0; i < subjects.length; i++) {
            final String subject = subjects[i];
            final int rate = rates[i];

            // Create card for each subject
            LinearLayout subjectCard = new LinearLayout(this);
            subjectCard.setOrientation(LinearLayout.VERTICAL);
            subjectCard.setPadding(20, 20, 20, 20);
            subjectCard.setBackgroundColor(0xFFFFFFF0);

            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            cardParams.setMargins(0, 0, 0, 16);
            subjectCard.setLayoutParams(cardParams);

            // Subject checkbox
            CheckBox checkBox = new CheckBox(this);
            checkBox.setText(subject + " - KSh " + rate + "/hour");
            checkBox.setTextSize(18);
            checkBox.setTextColor(Color.parseColor("#FF6F00"));

            // Time slots section (initially hidden)
            LinearLayout timeSection = new LinearLayout(this);
            timeSection.setOrientation(LinearLayout.VERTICAL);
            timeSection.setPadding(30, 10, 0, 0);
            timeSection.setVisibility(View.GONE);

            TextView timeLabelcheck;checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    timeSection.setVisibility(View.VISIBLE);
                    btnNext.setEnabled(true);
                } else {
                    timeSection.setVisibility(View.GONE);
                    selectedSubjects.remove(subject);
                    if (selectedSubjects.isEmpty()) {
                        btnNext.setEnabled(false);
                    }
                }
            });

            TextView timeLabel = new TextView(this);
            timeLabel.setText("Select time slot:");
            timeLabel.setTextSize(14);
            timeLabel.setTextColor(Color.parseColor("#664422"));
            timeLabel.setPadding(0, 10, 0, 5);

            RadioGroup timeGroup = new RadioGroup(this);

            String[] timeSlots = {"Monday 2-3pm", "Tuesday 2-3pm", "Wednesday 2-3pm",
                    "Thursday 2-3pm", "Friday 2-3pm"};

            for (String slot : timeSlots) {
                RadioButton radioButton = new RadioButton(this);
                radioButton.setText(slot);
                radioButton.setTextSize(14);
                timeGroup.addView(radioButton);
            }

            timeGroup.setOnCheckedChangeListener((group, checkedId) -> {
                RadioButton selected = findViewById(checkedId);
                if (selected != null) {
                    SubjectSelection selection = new SubjectSelection();
                    selection.subject = subject;
                    selection.rate = rate;
                    selection.timeSlot = selected.getText().toString();
                    selectedSubjects.put(subject, selection);
                }
            });

            timeSection.addView(timeLabel);
            timeSection.addView(timeGroup);

            subjectCard.addView(checkBox);
            subjectCard.addView(timeSection);

            layoutSubjects.addView(subjectCard);
        }
    }

    private void goToSummary() {
        Intent intent = new Intent(teacher_detail.this, selection_summary.class);
        intent.putExtra("teacherName", teacherName);
        intent.putExtra("fullName", fullName);

        // Convert selections to arrays
        ArrayList<String> subjectList = new ArrayList<>();
        ArrayList<String> timeList = new ArrayList<>();
        ArrayList<Integer> rateList = new ArrayList<>();

        for (SubjectSelection selection : selectedSubjects.values()) {
            subjectList.add(selection.subject);
            timeList.add(selection.timeSlot);
            rateList.add(selection.rate);
        }

        intent.putStringArrayListExtra("selectedSubjects", subjectList);
        intent.putStringArrayListExtra("selectedTimes", timeList);
        intent.putIntegerArrayListExtra("selectedRates", rateList);

        startActivity(intent);
    }

    // Helper class to store selection data
    private static class SubjectSelection {
        String subject;
        String timeSlot;
        int rate;
    }
}
