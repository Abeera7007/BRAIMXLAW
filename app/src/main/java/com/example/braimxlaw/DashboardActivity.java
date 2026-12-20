
package com.example.braimxlaw;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        Button complaint = findViewById(R.id.btnComplaint);
        Button legalLibrary = findViewById(R.id.btnLegalLibrary);
        Button aiAssistant = findViewById(R.id.btnAiAssistant);
        Button emergency = findViewById(R.id.btnEmergency);

        legalLibrary.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardActivity.this,
                    LegalLibraryActivity.class
            ));
        });

        aiAssistant.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardActivity.this,
                    ChatActivity.class
            ));
        });

        emergency.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardActivity.this,
                    EmergencyHelpActivity.class
            ));
        });
        complaint.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardActivity.this,
                    ComplaintDraftingActivity.class
            ));
        });
    }
}
