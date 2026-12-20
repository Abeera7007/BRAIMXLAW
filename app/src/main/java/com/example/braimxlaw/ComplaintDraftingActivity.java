
        package com.example.braimxlaw;

import android.content.Intent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;

public class ComplaintDraftingActivity extends AppCompatActivity {

    private EditText title, date, location, description;
    private Spinner category;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complaint_drafting);

        title = findViewById(R.id.etComplaintTitle);
        date = findViewById(R.id.etIncidentDate);
        location = findViewById(R.id.etIncidentLocation);
        description = findViewById(R.id.etComplaintDescription);
        category = findViewById(R.id.spComplaintCategory);

        Button generate = findViewById(R.id.btnGenerateComplaint);
        Button back = findViewById(R.id.btnComplaintBack);

        String[] categories = {
                "Select Complaint Category",
                "Harassment & Abuse",
                "Domestic Violence",
                "Cybercrime",
                "Child Protection",
                "Workplace Harassment",
                "Property & Inheritance",
                "Education Rights",
                "Other"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        category.setAdapter(adapter);

        generate.setOnClickListener(v -> generateComplaint());
        back.setOnClickListener(v -> finish());
    }

    private void generateComplaint() {

        String complaintTitle = title.getText().toString().trim();
        String incidentDate = date.getText().toString().trim();
        String incidentLocation = location.getText().toString().trim();
        String complaintDescription =
                description.getText().toString().trim();

        String complaintCategory =
                category.getSelectedItem().toString();

        if (complaintTitle.isEmpty()) {
            title.setError("Please enter a complaint title");
            title.requestFocus();
            return;
        }

        if (category.getSelectedItemPosition() == 0) {
            Toast.makeText(this,
                    "Please select a complaint category",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (complaintDescription.isEmpty()) {
            description.setError("Please describe what happened");
            description.requestFocus();
            return;
        }

        String draft =
                "FORMAL COMPLAINT\n\n" +
                        "Subject: " + complaintTitle + "\n\n" +
                        "Category: " + complaintCategory + "\n\n" +
                        "Date of Incident: " +
                        (incidentDate.isEmpty() ? "Not provided" : incidentDate) +
                        "\n\n" +
                        "Location: " +
                        (incidentLocation.isEmpty() ? "Not provided" : incidentLocation) +
                        "\n\n" +
                        "Description of Incident:\n" +
                        complaintDescription +
                        "\n\n" +
                        "I respectfully request that this matter be reviewed " +
                        "and appropriate action be taken according to applicable law." +
                        "\n\n" +
                        "Note: This is a draft for review. Please verify all details " +
                        "before submitting it to an authority.";

        showDraft(draft);
    }

    private void showDraft(String draft) {

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Your Complaint Draft")
                .setMessage(draft)
                .setPositiveButton("Copy Draft", null)
                .setNeutralButton("Share Draft", null)
                .setNegativeButton("Close", null)
                .create();

        dialog.setOnShowListener(d -> {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setOnClickListener(v -> {

                        ClipboardManager clipboard =
                                (ClipboardManager) getSystemService(
                                        Context.CLIPBOARD_SERVICE
                                );

                        ClipData clip = ClipData.newPlainText(
                                "Complaint Draft",
                                draft
                        );

                        clipboard.setPrimaryClip(clip);

                        Toast.makeText(this,
                                "Complaint copied successfully",
                                Toast.LENGTH_SHORT).show();
                    });

            dialog.getButton(AlertDialog.BUTTON_NEUTRAL)
                    .setOnClickListener(v -> {

                        Intent shareIntent = new Intent(Intent.ACTION_SEND);
                        shareIntent.setType("text/plain");
                        shareIntent.putExtra(Intent.EXTRA_SUBJECT,
                                "Complaint Draft");
                        shareIntent.putExtra(Intent.EXTRA_TEXT, draft);

                        startActivity(Intent.createChooser(
                                shareIntent,
                                "Share Complaint Draft"
                        ));
                    });
        });

        dialog.show();
    }
}
