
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

        // Legal Library button
        Button legalLibrary = findViewById(R.id.btnLegalLibrary);

        legalLibrary.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    LegalLibraryActivity.class
            );
            startActivity(intent);
        });

        // AI Assistant button
        Button aiAssistant = findViewById(R.id.btnAiAssistant);

        aiAssistant.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    ChatActivity.class
            );
            startActivity(intent);
        });
    }
}
