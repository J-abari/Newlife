package com.example.newlife;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class admin extends AppCompatActivity {
    private LinearLayout layoutUserList;
    private Button btnReload;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        layoutUserList = findViewById(R.id.layoutUserList);
        btnReload = findViewById(R.id.btnReload);
        btnLogout = findViewById(R.id.btnLogout);

        btnReload.setOnClickListener(v -> loadUserList());
        btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            finish();
        });

        loadUserList();
    }

    private void loadUserList() {
        layoutUserList.removeAllViews();
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("users").get()
                .addOnSuccessListener(snapshot -> {
                    for (DocumentSnapshot doc : snapshot.getDocuments()) {
                        String name = doc.getString("fullName");
                        String email = doc.getString("email");
                        String role = doc.getString("role");
                        if (name == null) name = "[Name missing]";
                        if (email == null) email = "[Email missing]";
                        if (role == null) role = "[Role missing]";
                        StringBuilder display = new StringBuilder();
                        display.append("Name: ").append(name).append("\n")
                                .append("Email: ").append(email).append("\n")
                                .append("Role: ").append(role);

                        java.util.List<String> selectedSubjects = (java.util.List<String>) doc.get("selectedSubjects");
                        java.util.List<String> selectedTimes = (java.util.List<String>) doc.get("selectedTimes");
                        java.util.List<Long> selectedRates = (java.util.List<Long>) doc.get("selectedRates");
                        String selectedTeacher = doc.getString("selectedTeacher");

                        if (selectedSubjects != null && selectedTeacher != null) {
                            display.append("\nSelected Teacher: ").append(selectedTeacher);
                            for (int i = 0; i < selectedSubjects.size(); i++) {
                                display.append("\n- ").append(selectedSubjects.get(i));
                                if (selectedTimes != null && i < selectedTimes.size()) display.append(" (").append(selectedTimes.get(i)).append(")");
                                if (selectedRates != null && i < selectedRates.size()) display.append(" [Rate: ").append(selectedRates.get(i)).append("]");
                            }
                        }

                        TextView user = new TextView(this);
                        user.setText(display.toString());
                        user.setTextSize(17f);
                        user.setPadding(24, 24, 24, 24);
                        if ("admin".equals(role)) {
                            user.setBackgroundColor(0xFFDFE6FF);
                        } else {
                            user.setBackgroundColor(0xFFFFF9C4);
                        }

                        layoutUserList.addView(user);
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to load user list: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }
}
