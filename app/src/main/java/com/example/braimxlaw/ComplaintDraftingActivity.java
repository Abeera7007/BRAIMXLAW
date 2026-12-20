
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

        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(
                        this,
                        R.array.complaint_categories,
                        android.R.layout.simple_spinner_item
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
            title.setError(getString(R.string.validation_complaint_title));
            title.requestFocus();
            return;
        }

        if (category.getSelectedItemPosition() == 0) {
            Toast.makeText(
                    this,
                    R.string.validation_complaint_category,
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        if (complaintDescription.isEmpty()) {
            description.setError(
                    getString(R.string.validation_complaint_description)
            );
            description.requestFocus();
            return;
        }

        String complaintCategory =
                category.getSelectedItem().toString();

        String draft =
                getString(R.string.formal_complaint) + "\n\n" +

                        getString(R.string.subject_label) + " " +
                        complaintTitle + "\n\n" +

                        getString(R.string.category_label) + " " +
                        complaintCategory + "\n\n" +

                        getString(R.string.incident_date_label) + " " +
                        (incidentDate.isEmpty()
                                ? getString(R.string.not_provided)
                                : incidentDate) + "\n\n" +

                        getString(R.string.incident_location_label) + " " +
                        (incidentLocation.isEmpty()
                                ? getString(R.string.not_provided)
                                : incidentLocation) + "\n\n" +

                        getString(R.string.incident_description_label) + "\n" +
                        complaintDescription + "\n\n" +

                        getString(R.string.complaint_closing) + "\n\n" +

                        getString(R.string.complaint_disclaimer);

        showDraft(draft);
    }

    private void showDraft(String draft) {

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(R.string.your_complaint_draft)
                .setMessage(draft)
                .setPositiveButton(R.string.copy_draft, null)
                .setNeutralButton(R.string.share_draft, null)
                .setNegativeButton(R.string.save_draft, null)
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
                getString(R.string.complaint_clip_label),
                draft
        );

        clipboard.setPrimaryClip(clip);

        Toast.makeText(
                this,
                R.string.complaint_copied,
                Toast.LENGTH_SHORT
        ).show();
    }

    private void shareDraft(String draft) {

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");

        shareIntent.putExtra(
                Intent.EXTRA_SUBJECT,
                getString(R.string.share_complaint_title)
        );

        shareIntent.putExtra(Intent.EXTRA_TEXT, draft);

        startActivity(Intent.createChooser(
                shareIntent,
                getString(R.string.share_complaint_chooser)
        ));
    }

    private void saveDraft(String draft) {

        String id = "draft_" + System.currentTimeMillis();

        preferences.edit()
                .putString(id, draft)
                .apply();

        Toast.makeText(
                this,
                R.string.complaint_saved,
                Toast.LENGTH_SHORT
        ).show();
    }

    private void showSavedDrafts() {

        Map<String, ?> allDrafts = preferences.getAll();

        if (allDrafts.isEmpty()) {

            new AlertDialog.Builder(this)
                    .setTitle(R.string.saved_drafts_title)
                    .setMessage(R.string.saved_drafts_empty)
                    .setPositiveButton(R.string.close, null)
                    .show();

            return;
        }

        ArrayList<String> ids = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();

        for (Map.Entry<String, ?> entry : allDrafts.entrySet()) {

            ids.add(entry.getKey());

            String draft = String.valueOf(entry.getValue());

            String label = draft.replace(
                    getString(R.string.formal_complaint) + "\n\n",
                    ""
            );

            if (label.length() > 55) {
                label = label.substring(0, 55) + "...";
            }

            labels.add(label);
        }

        new AlertDialog.Builder(this)
                .setTitle(R.string.your_saved_drafts)
                .setItems(
                        labels.toArray(new String[0]),
                        (dialog, which) -> {

                            String id = ids.get(which);
                            String draft =
                                    preferences.getString(id, "");

                            showSavedDraftOptions(id, draft);
                        }
                )
                .setNegativeButton(R.string.close, null)
                .show();
    }

    private void showSavedDraftOptions(String id, String draft) {

        String[] options = {
                getString(R.string.open_draft),
                getString(R.string.copy_draft),
                getString(R.string.share_draft),
                getString(R.string.delete_draft)
        };

        new AlertDialog.Builder(this)
                .setTitle(R.string.draft_options)
                .setItems(options, (dialog, which) -> {

                    switch (which) {

                        case 0:

                            new AlertDialog.Builder(this)
                                    .setTitle(R.string.saved_complaint)
                                    .setMessage(draft)
                                    .setPositiveButton(
                                            R.string.close,
                                            null
                                    )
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
                                    .setTitle(R.string.delete_draft_title)
                                    .setMessage(R.string.delete_draft_message)
                                    .setPositiveButton(
                                            R.string.delete,
                                            (d, w) -> {

                                                preferences.edit()
                                                        .remove(id)
                                                        .apply();

                                                Toast.makeText(
                                                        this,
                                                        R.string.draft_deleted,
                                                        Toast.LENGTH_SHORT
                                                ).show();
                                            }
                                    )
                                    .setNegativeButton(
                                            R.string.cancel,
                                            null
                                    )
                                    .show();
                            break;
                    }
                })
                .show();
    }
}
