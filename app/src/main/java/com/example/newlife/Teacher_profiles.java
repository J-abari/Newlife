package com.example.newlife;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class Teacher_profiles extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_profiles);

        String fullName = getIntent().getStringExtra("fullName");
        CardView cardTeacher1 = findViewById(R.id.cardTeacher1);
        CardView cardTeacher2 = findViewById(R.id.cardTeacher2);
        CardView cardTeacher3 = findViewById(R.id.cardTeacher3);
        CardView cardTeacher4 = findViewById(R.id.cardTeacher4);

        cardTeacher1.setOnClickListener(v -> openDetail("Mr. John Kamau", "Male",
                new String[]{"Math", "Science", "Information Technology"},
                new int[]{1500, 1500, 2000}, fullName));
        cardTeacher2.setOnClickListener(v -> openDetail("Ms. Mary Wanjiku", "Female",
                new String[]{"Kiswahili", "Religious Education", "Creative Arts"},
                new int[]{1200, 1000, 1300}, fullName));
        cardTeacher3.setOnClickListener(v -> openDetail("Mr. Peter Otieno", "Male",
                new String[]{"Games", "Agriculture"},
                new int[]{1000, 1100}, fullName));
        cardTeacher4.setOnClickListener(v -> openDetail("Ms. Grace Akinyi", "Female",
                new String[]{"Math", "Science", "Kiswahili"},
                new int[]{1400, 1400, 1200}, fullName));
    }

    private void openDetail(String name, String gender, String[] subjects, int[] rates, String fullName) {
        Intent intent = new Intent(this, teacher_detail.class);
        intent.putExtra("teacherName", name);
        intent.putExtra("teacherGender", gender);
        intent.putExtra("subjects", subjects);
        intent.putExtra("rates", rates);
        intent.putExtra("fullName", fullName);
        startActivity(intent);
    }
}
