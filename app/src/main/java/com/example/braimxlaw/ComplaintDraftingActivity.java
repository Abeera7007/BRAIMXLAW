
package com.example.braimxlaw;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Map;

public class ComplaintDraftingActivity extends AppCompatActivity {

    private EditText title, date, location, description;
    private Spinner category;

    private SharedPreferences preferences;
    private String currentDraft = "";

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
        Button savedDrafts = findViewById(R.id.btnViewSavedDrafts);

        preferences = getSharedPreferences(
                "BRAIMXLAW_DRAFTS",
                MODE_PRIVATE
        );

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
        savedDrafts.setOnClickListener(v -> showSavedDrafts());
        back.setOnClickListener(v -> finish());
    }

    private void generateComplaint() {

        String complaintTitle = title.getText().toString().trim();
        String incidentDate = date.getText().toString().trim();
        String incidentLocation = location.getText().toString().trim();
        String complaintDescription =
                description.getText().toString().trim();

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

        String complaintCategory = category.getSelectedItem().toString();

        currentDraft =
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

        showDraft(currentDraft);
    }

    private void showDraft(String draft) {

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Your Complaint Draft")
                .setMessage(draft)
                .setPositiveButton("Copy Draft", null)
                .setNeutralButton("Share Draft", null)
                .setNegativeButton("Save Draft", null)
                .create();

        dialog.setOnShowListener(d -> {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setOnClickListener(v -> copyDraft(draft));

            dialog.getButton(AlertDialog.BUTTON_NEUTRAL)
                    .setOnClickListener(v -> shareDraft(draft));

            dialog.getButton(AlertDialog.BUTTON_NEGATIVE)
                    .setOnClickListener(v -> saveDraft(draft));
        });

        dialog.show();
    }

    private void copyDraft(String draft) {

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
    }

    private void shareDraft(String draft) {

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Complaint Draft");
        shareIntent.putExtra(Intent.EXTRA_TEXT, draft);

        startActivity(Intent.createChooser(
                shareIntent,
                "Share Complaint Draft"
        ));
    }

    private void saveDraft(String draft) {

        String id = "draft_" + System.currentTimeMillis();

        preferences.edit()
                .putString(id, draft)
                .apply();

        Toast.makeText(this,
                "Complaint draft saved successfully",
                Toast.LENGTH_SHORT).show();
    }

    private void showSavedDrafts() {

        Map<String, ?> allDrafts = preferences.getAll();

        if (allDrafts.isEmpty()) {
            new AlertDialog.Builder(this)
                    .setTitle("Saved Drafts")
                    .setMessage("You haven't saved any complaint drafts yet.")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        ArrayList<String> ids = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();

        for (Map.Entry<String, ?> entry : allDrafts.entrySet()) {
            ids.add(entry.getKey());

            String draft = String.valueOf(entry.getValue());
            String label = draft.replace("FORMAL COMPLAINT\n\n", "");

            if (label.length() > 55) {
                label = label.substring(0, 55) + "...";
            }

            labels.add(label);
        }

        new AlertDialog.Builder(this)
                .setTitle("Your Saved Drafts")
                .setItems(labels.toArray(new String[0]),
                        (dialog, which) -> {
                            String id = ids.get(which);
                            String draft = preferences.getString(id, "");

                            showSavedDraftOptions(id, draft);
                        })
                .setNegativeButton("Close", null)
                .show();
    }

    private void showSavedDraftOptions(String id, String draft) {

        String[] options = {
                "Open Draft",
                "Copy Draft",
                "Share Draft",
                "Delete Draft"
        };

        new AlertDialog.Builder(this)
                .setTitle("Draft Options")
                .setItems(options, (dialog, which) -> {

                    switch (which) {

                        case 0:
                            new AlertDialog.Builder(this)
                                    .setTitle("Saved Complaint")
                                    .setMessage(draft)
                                    .setPositiveButton("Close", null)
                                    .show();
                            break;

                        case 1:
                            copyDraft(draft);
                            break;

                        case 2:
                            shareDraft(draft);
                            break;

                        case 3:
                            new AlertDialog.Builder(this)
                                    .setTitle("Delete Draft?")
                                    .setMessage("This saved draft will be permanently deleted.")
                                    .setPositiveButton("Delete",
                                            (d, w) -> {
                                                preferences.edit()
                                                        .remove(id)
                                                        .apply();

                                                Toast.makeText(this,
                                                        "Draft deleted",
                                                        Toast.LENGTH_SHORT).show();
                                            })
                                    .setNegativeButton("Cancel", null)
                                    .show();
                            break;
                    }
                })
                .show();
    }
}
