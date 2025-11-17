package com.example.newlife;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class payment extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        TextView paymentText = findViewById(R.id.paymentText);
        String total = getIntent().getStringExtra("totalCost");
        paymentText.setText("Total to pay: " + (total != null ? total : "N/A"));

        EditText editTextPhone = findViewById(R.id.editTextPhone);
        Button btnPayNow = findViewById(R.id.btnPayNow);

        btnPayNow.setOnClickListener(v -> {
            String phone = editTextPhone.getText().toString().trim();

            // Validate input (at least phone required)
            if (TextUtils.isEmpty(phone)) {
                editTextPhone.setError("Please enter your phone number");
                editTextPhone.requestFocus();
                return;
            }
            // (Optional: Validate phone format and/or bank details here)

            // Proceed with payment process
            // (Replace this demo with real payment integration if needed)
            String confirmationMessage = "Phone: " + phone +
                    "\n" + paymentText.getText().toString() +
                    "\n(Payment demo: add integration here)";
            Toast.makeText(payment.this, confirmationMessage, Toast.LENGTH_LONG).show();

            // Optionally, navigate to a Thank You or Profile screen after payment:
            // startActivity(new Intent(PaymentActivity.this, Profile.class));
            // finish();
        });
    }
}


