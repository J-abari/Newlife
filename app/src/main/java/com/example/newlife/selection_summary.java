package com.example.newlife;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class selection_summary extends AppCompatActivity {

    private TextView tvSummaryTeacher, tvTotalCost;
    private LinearLayout layoutSummarySubjects;
    private Button btnConfirm, btnBackToTeacher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selection_summary);

        tvSummaryTeacher = findViewById(R.id.tvSummaryTeacher);
        tvTotalCost = findViewById(R.id.tvTotalCost);
        layoutSummarySubjects = findViewById(R.id.layoutSummarySubjects);
        btnConfirm = findViewById(R.id.btnConfirm);
        btnBackToTeacher = findViewById(R.id.btnBackToTeacher);

        // Get data from intent
        String teacherName = getIntent().getStringExtra("teacherName");
        String fullName = getIntent().getStringExtra("fullName");
        ArrayList<String> subjects = getIntent().getStringArrayListExtra("selectedSubjects");
        ArrayList<String> times = getIntent().getStringArrayListExtra("selectedTimes");
        ArrayList<Integer> rates = getIntent().getIntegerArrayListExtra("selectedRates");

        tvSummaryTeacher.setText(teacherName);

        // Display selected subjects with times and rates
        int totalCost = 0;

        if (subjects != null && times != null && rates != null) {
            for (int i = 0; i < subjects.size(); i++) {
                String subject = subjects.get(i);
                String time = times.get(i);
                int rate = rates.get(i);

                // Calculate monthly cost (4 weeks)
                int monthlyCost = rate * 4;
                totalCost += monthlyCost;

                // Create subject card
                LinearLayout subjectCard = new LinearLayout(this);
                subjectCard.setOrientation(LinearLayout.VERTICAL);
                subjectCard.setPadding(20, 20, 20, 20);
                subjectCard.setBackgroundColor(0xFFE8F5E9);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(0, 0, 0, 16);
                subjectCard.setLayoutParams(params);

                TextView tvSubject = new TextView(this);
                tvSubject.setText(subject);
                tvSubject.setTextSize(18);
                tvSubject.setTextColor(Color.parseColor("#FF6F00"));
                tvSubject.setTypeface(null, Typeface.BOLD);

                TextView tvTime = new TextView(this);
                tvTime.setText("Time: " + time);
                tvTime.setTextSize(14);
                tvTime.setTextColor(Color.parseColor("#664422"));
                tvTime.setPadding(0, 4, 0, 4);

                TextView tvRate = new TextView(this);
                tvRate.setText("Rate: KSh " + rate + "/hour");
                tvRate.setTextSize(14);
                tvRate.setTextColor(Color.parseColor("#664422"));
                tvRate.setPadding(0, 4, 0, 4);

                TextView tvMonthly = new TextView(this);
                tvMonthly.setText("Monthly (4 sessions): KSh " + monthlyCost);
                tvMonthly.setTextSize(14);
                tvMonthly.setTextColor(Color.parseColor("#4CAF50"));
                tvMonthly.setTypeface(null, Typeface.BOLD);

                subjectCard.addView(tvSubject);
                subjectCard.addView(tvTime);
                subjectCard.addView(tvRate);
                subjectCard.addView(tvMonthly);

                layoutSummarySubjects.addView(subjectCard);
            }
        }

        tvTotalCost.setText("KSh " + totalCost + " per month");

        btnConfirm.setOnClickListener(v -> {
            // Go to PaymentActivity (not MainActivity)
            Intent intent = new Intent(selection_summary.this, payment.class);
            intent.putExtra("fullName", fullName);
            intent.putExtra("selectedTeacher", teacherName);
            intent.putStringArrayListExtra("selectedSubjects", subjects);
            intent.putStringArrayListExtra("selectedTimes", times);
            intent.putIntegerArrayListExtra("selectedRates", rates);
            intent.putExtra("totalCost", tvTotalCost.getText().toString());
            startActivity(intent);
            finish();
        });

        btnBackToTeacher.setOnClickListener(v -> finish());
    }
}
