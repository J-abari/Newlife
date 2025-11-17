package com.example.newlife;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Available_Subjects extends AppCompatActivity {

    private Button btnNextToNameInput;
    private TextView textSubjectsDetail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_available_subjects);

        btnNextToNameInput = findViewById(R.id.btnNextToNameInput);
        textSubjectsDetail = findViewById(R.id.textSubjectsDetail);

        String subjectsDetails =
                "Kiswahili: Mr. Mwangi (Male), Ms. Amina (Female)\n\n" +
                        "Maths: Mr. John (Male), Ms. Mary (Female)\n\n" +
                        "English: Mr. Smith (Male), Ms. Jane (Female)\n\n" +
                        "Science: Mr. Otieno (Male), Ms. Sophia (Female)\n\n" +
                        "Social Studies: Mr. Kimani (Male), Ms. Wanja (Female)\n\n" +
                        "Games: Mr. Kamau (Male), Ms. Mercy (Female)\n\n" +
                        "Music: Mr. Peter (Male), Ms. Jane (Female)";

        textSubjectsDetail.setText(subjectsDetails);

        btnNextToNameInput.setOnClickListener(v -> {
            Intent intent = new Intent(Available_Subjects.this, Name_input.class);
            startActivity(intent);
            finish();
        });
    }
}
