
package com.example.braimxlaw;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;
import java.util.ArrayList;
import java.util.Map;

public class MySpaceActivity extends AppCompatActivity {

    private TextView tvProfileEmail;
    private FirebaseAuth firebaseAuth;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_space);

        firebaseAuth = FirebaseAuth.getInstance();
        preferences = getSharedPreferences(
                "BRAIMXLAW_DRAFTS", MODE_PRIVATE);

        tvProfileEmail = findViewById(R.id.tvProfileEmail);

        Button btnDrafts = findViewById(R.id.btnMySavedDrafts);
        Button btnLanguage = findViewById(R.id.btnLanguageSettings);
        Button btnPrivacy = findViewById(R.id.btnPrivacySettings);
        Button btnLogout = findViewById(R.id.btnLogout);
        Button btnBack = findViewById(R.id.btnMySpaceBack);

        loadProfile();

        btnDrafts.setOnClickListener(v -> showSavedDrafts());
        btnLanguage.setOnClickListener(v -> showLanguageSettings());
        btnPrivacy.setOnClickListener(v -> showPrivacyInfo());
        btnLogout.setOnClickListener(v -> confirmLogout());
        btnBack.setOnClickListener(v -> finish());
    }

    private void loadProfile() {
        FirebaseUser user = firebaseAuth.getCurrentUser();

        if (user != null) {
            String email = user.getEmail();

            tvProfileEmail.setText(
                    "SIGNED-IN ACCOUNT\n\n" +
                            (email != null ? email : "Email unavailable")
            );
        } else {
            tvProfileEmail.setText("GUEST ACCOUNT\n\nYou are using BRAIMXLAW as a guest.");
        }
    }

    private void showSavedDrafts() {

        Map<String, ?> allDrafts = preferences.getAll();
        ArrayList<String> keys = new ArrayList<>();
        ArrayList<String> titles = new ArrayList<>();

        for (Map.Entry<String, ?> entry : allDrafts.entrySet()) {

            if (entry.getKey().startsWith("draft_")) {

                String draft = String.valueOf(entry.getValue());

                keys.add(entry.getKey());

                String title = draft.replace("\n", " ").trim();

                if (title.length() > 55) {
                    title = title.substring(0, 55) + "...";
                }

                titles.add(title);
            }
        }

        if (keys.isEmpty()) {
            new AlertDialog.Builder(this)
                    .setTitle("My Saved Drafts")
                    .setMessage("You haven't saved any complaint drafts yet.")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("My Saved Drafts")
                .setItems(titles.toArray(new String[0]),
                        (dialog, which) -> {
                            String key = keys.get(which);
                            String draft = preferences.getString(key, "");

                            showDraftOptions(key, draft);
                        })
                .setNegativeButton("Close", null)
                .show();
    }

    private void showDraftOptions(String key, String draft) {

        String[] options = {
                "View Draft",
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
                            ClipboardManager clipboard =
                                    (ClipboardManager) getSystemService(
                                            Context.CLIPBOARD_SERVICE);

                            clipboard.setPrimaryClip(
                                    ClipData.newPlainText("Complaint Draft", draft));

                            Toast.makeText(this, "Draft copied!",
                                    Toast.LENGTH_SHORT).show();
                            break;

                        case 2:
                            Intent shareIntent = new Intent(Intent.ACTION_SEND);
                            shareIntent.setType("text/plain");
                            shareIntent.putExtra(Intent.EXTRA_TEXT, draft);

                            startActivity(Intent.createChooser(
                                    shareIntent, "Share Complaint Draft"));
                            break;

                        case 3:
                            new AlertDialog.Builder(this)
                                    .setTitle("Delete Draft")
                                    .setMessage("Are you sure you want to delete this draft?")
                                    .setPositiveButton("Delete", (d, w) -> {
                                        preferences.edit().remove(key).apply();
                                        Toast.makeText(this, "Draft deleted",
                                                Toast.LENGTH_SHORT).show();
                                    })
                                    .setNegativeButton("Cancel", null)
                                    .show();
                            break;
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }


    private void showLanguageSettings() {

        String[] languages = {"English", "Urdu"};

        SharedPreferences settings = getSharedPreferences(
                "BRAIMXLAW_SETTINGS", MODE_PRIVATE);

        String currentLanguage = settings.getString("language", "English");

        int selectedIndex = currentLanguage.equals("Urdu") ? 1 : 0;

        new AlertDialog.Builder(this)
                .setTitle("Choose Language")
                .setSingleChoiceItems(languages, selectedIndex, (dialog, which) -> {

                    String selected = languages[which];

                    String languageCode = selected.equals("Urdu") ? "ur" : "en";

                    settings.edit()
                            .putString("language", selected)
                            .apply();

                    AppCompatDelegate.setApplicationLocales(
                            LocaleListCompat.forLanguageTags(languageCode));

                    dialog.dismiss();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }


    private void showPrivacyInfo() {

        new AlertDialog.Builder(this)
                .setTitle("Privacy & Safety")
                .setMessage(
                        "• Your saved complaint drafts are stored locally on this device.\n\n" +
                                "• Avoid entering unnecessary sensitive personal information.\n\n" +
                                "• BRAIMXLAW provides legal awareness and guidance, not guaranteed legal outcomes.\n\n" +
                                "• For urgent danger, use the Emergency Help section."
                )
                .setPositiveButton("Got it", null)
                .show();
    }

    private void confirmLogout() {

        new AlertDialog.Builder(this)
                .setTitle("Log Out")
                .setMessage("Are you sure you want to log out?")
                .setPositiveButton("Log Out", (dialog, which) -> {

                    firebaseAuth.signOut();

                    Intent intent = new Intent(
                            MySpaceActivity.this, WelcomeActivity.class);

                    intent.setFlags(
                            Intent.FLAG_ACTIVITY_NEW_TASK |
                                    Intent.FLAG_ACTIVITY_CLEAR_TASK);

                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
