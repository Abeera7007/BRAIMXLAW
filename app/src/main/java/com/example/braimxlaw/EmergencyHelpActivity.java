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
                        .setTitle(R.string.cybercrime_reporting_title)
                        .setMessage(R.string.cybercrime_reporting_info)
                        .setPositiveButton(R.string.call_1799,
                                (dialog, which) -> dialNumber("1799"))
                        .setNeutralButton(R.string.open_complaint_portal,
                                (dialog, which) -> openWebsite(
                                        "https://complaint.nccia.gov.pk/"
                                ))
                        .setNegativeButton(R.string.close, null)
                        .show()
        );

        safety.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle(R.string.immediate_safety_title)
                        .setMessage(R.string.immediate_safety_info)
                        .setPositiveButton(R.string.got_it, null)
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
        Intent intent = new Intent(
                Intent.ACTION_VIEW,
                Uri.parse(url)
        );
        startActivity(intent);
    }
}
