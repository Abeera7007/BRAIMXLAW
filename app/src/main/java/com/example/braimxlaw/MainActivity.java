
package com.example.braimxlaw;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // Load saved language before creating the screen
        SharedPreferences preferences = getSharedPreferences(
                "BRAIMXLAW_SETTINGS", MODE_PRIVATE);

        String selectedLanguage = preferences.getString(
                "language", "English");

        String languageCode = selectedLanguage.equals("Urdu")
                ? "ur" : "en";

        LocaleListCompat currentLocales =
                AppCompatDelegate.getApplicationLocales();

        if (!currentLocales.toLanguageTags().equals(languageCode)) {
            AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags(languageCode));
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(
                    MainActivity.this, WelcomeActivity.class);

            startActivity(intent);
            finish();

        }, 2500);
    }
}
