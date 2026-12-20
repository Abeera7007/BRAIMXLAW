
package com.example.braimxlaw;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class LegalLibraryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_legal_library);

        setupTopic(
                R.id.btnDomesticViolence,
                R.string.topic_domestic,
                R.string.info_domestic
        );

        setupTopic(
                R.id.btnWomenRights,
                R.string.topic_women,
                R.string.info_women
        );

        setupTopic(
                R.id.btnCybercrime,
                R.string.topic_cybercrime,
                R.string.info_cybercrime
        );

        setupTopic(
                R.id.btnChildProtection,
                R.string.topic_child,
                R.string.info_child
        );

        setupTopic(
                R.id.btnFamilyRights,
                R.string.topic_family,
                R.string.info_family
        );

        setupTopic(
                R.id.btnWorkplaceRights,
                R.string.topic_workplace,
                R.string.info_workplace
        );

        setupTopic(
                R.id.btnTrafficking,
                R.string.topic_trafficking,
                R.string.info_trafficking
        );

        setupTopic(
                R.id.btnEducationRights,
                R.string.topic_education,
                R.string.info_education
        );
    }

    private void setupTopic(int buttonId, int titleId, int informationId) {

        Button button = findViewById(buttonId);

        if (button != null) {
            button.setOnClickListener(v -> {
                String title = getString(titleId);
                String information = getString(informationId);

                showTopic(title, information);
            });
        }
    }

    private void showTopic(String title, String information) {

        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(information)
                .setPositiveButton(R.string.got_it,
                        (dialog, which) -> dialog.dismiss())
                .show();
    }
}
