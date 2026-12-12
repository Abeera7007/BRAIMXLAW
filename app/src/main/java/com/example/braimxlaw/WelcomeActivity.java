
package com.example.braimxlaw;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class WelcomeActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_welcome);

        Button english = findViewById(R.id.btnEnglish);
        Button urdu = findViewById(R.id.btnUrdu);
        Button guest = findViewById(R.id.btnGuest);
        Button login = findViewById(R.id.btnLogin);

        english.setOnClickListener(v ->
                Toast.makeText(this, "English selected",
                        Toast.LENGTH_SHORT).show());

        urdu.setOnClickListener(v ->
                Toast.makeText(this, "Urdu support coming soon",
                        Toast.LENGTH_SHORT).show());

        guest.setOnClickListener(v -> {
            Intent intent = new Intent(
                    WelcomeActivity.this,
                    DashboardActivity.class
            );
            startActivity(intent);
        });

        login.setOnClickListener(v ->
                Toast.makeText(this, "Account registration coming soon",
                        Toast.LENGTH_SHORT).show());
    }
}
