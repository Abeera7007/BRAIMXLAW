
package com.example.braimxlaw;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class EmergencyHelpActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_help);

        Button police = findViewById(R.id.btnPolice);
        Button rescue = findViewById(R.id.btnRescue);
        Button cybercrime = findViewById(R.id.btnCybercrime);
        Button safety = findViewById(R.id.btnSafety);
        Button back = findViewById(R.id.btnEmergencyBack);

        police.setOnClickListener(v -> dialNumber("15"));

        rescue.setOnClickListener(v -> dialNumber("1122"));

        cybercrime.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Cybercrime Reporting")
                        .setMessage(
                                "NCCIA Helpline: 1799\n\n" +
                                        "You can report online harassment, " +
                                        "blackmail, hacking and other cybercrime.\n\n" +
                                        "Preserve screenshots, profile links, " +
                                        "usernames and transaction records."
                        )
                        .setPositiveButton("Call 1799",
                                (dialog, which) -> dialNumber("1799"))
                        .setNeutralButton("Open Complaint Portal",
                                (dialog, which) -> openWebsite(
                                        "https://complaint.nccia.gov.pk/"
                                ))
                        .setNegativeButton("Close", null)
                        .show()
        );

        safety.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Immediate Safety Tips")
                        .setMessage(
                                "• Move to a safer place if possible.\n\n" +
                                        "• Contact someone you trust.\n\n" +
                                        "• Avoid confronting a threatening person.\n\n" +
                                        "• Keep important evidence and documents safe.\n\n" +
                                        "• If you are in immediate physical danger, " +
                                        "contact Police 15."
                        )
                        .setPositiveButton("Got it", null)
                        .show()
        );

        back.setOnClickListener(v -> finish());
    }

    private void dialNumber(String number) {
        Intent intent = new Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:" + number)
        );
        startActivity(intent);
    }

    private void openWebsite(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
}
