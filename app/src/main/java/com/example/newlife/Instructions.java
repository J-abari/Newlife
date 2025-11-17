package com.example.newlife;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Instructions extends AppCompatActivity {

    private Button btnProceed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_instructions);

        btnProceed = findViewById(R.id.btnProceed);

        btnProceed.setOnClickListener(v -> {
            // Navigate to Name_input (to enter/confirm name)
            Intent intent = new Intent(Instructions.this, Name_input.class);
            startActivity(intent);
            finish();
        });
    }
}
