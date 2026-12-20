
package com.example.braimxlaw;

import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;
import androidx.credentials.Credential;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.CustomCredential;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.core.content.ContextCompat;

import com.google.android.libraries.identity.googleid.GetGoogleIdOption;
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.GoogleAuthProvider;

import java.util.concurrent.Executor;

public class WelcomeActivity extends AppCompatActivity {

    private CredentialManager credentialManager;
    private FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        credentialManager = CredentialManager.create(getBaseContext());
        firebaseAuth = FirebaseAuth.getInstance();

        Button english = findViewById(R.id.btnEnglish);
        Button urdu = findViewById(R.id.btnUrdu);
        Button guest = findViewById(R.id.btnGuest);
        Button login = findViewById(R.id.btnLogin);

        english.setOnClickListener(v -> changeLanguage("en"));

        urdu.setOnClickListener(v -> changeLanguage("ur"));

        guest.setOnClickListener(v -> openDashboard());

        login.setOnClickListener(v -> signInWithGoogle());
    }

    private void changeLanguage(String languageCode) {

        getSharedPreferences("BRAIMXLAW_SETTINGS", MODE_PRIVATE)
                .edit()
                .putString("language", languageCode.equals("ur") ? "Urdu" : "English")
                .apply();

        AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags(languageCode)
        );
    }

    private void signInWithGoogle() {

        GetGoogleIdOption googleIdOption =
                new GetGoogleIdOption.Builder()
                        .setFilterByAuthorizedAccounts(false)
                        .setServerClientId(
                                getString(R.string.default_web_client_id))
                        .build();

        GetCredentialRequest request =
                new GetCredentialRequest.Builder()
                        .addCredentialOption(googleIdOption)
                        .build();

        Executor executor = ContextCompat.getMainExecutor(this);

        credentialManager.getCredentialAsync(
                this,
                request,
                new CancellationSignal(),
                executor,
                new CredentialManagerCallback<GetCredentialResponse,
                        GetCredentialException>() {

                    @Override
                    public void onResult(GetCredentialResponse result) {
                        handleSignIn(result.getCredential());
                    }

                    @Override
                    public void onError(GetCredentialException e) {
                        Toast.makeText(
                                WelcomeActivity.this,
                                "Google sign-in failed: " +
                                        e.getLocalizedMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }

    private void handleSignIn(Credential credential) {

        if (credential instanceof CustomCredential &&
                credential.getType().equals(
                        GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL)) {

            try {
                GoogleIdTokenCredential googleCredential =
                        GoogleIdTokenCredential.createFrom(
                                ((CustomCredential) credential).getData());

                firebaseAuthWithGoogle(googleCredential.getIdToken());

            } catch (Exception e) {
                Toast.makeText(this,
                        "Unable to read Google account: " + e.getMessage(),
                        Toast.LENGTH_LONG).show();
            }

        } else {
            Toast.makeText(this,
                    "Unexpected sign-in credential.",
                    Toast.LENGTH_LONG).show();
        }
    }

    private void firebaseAuthWithGoogle(String idToken) {

        AuthCredential credential =
                GoogleAuthProvider.getCredential(idToken, null);

        firebaseAuth.signInWithCredential(credential)
                .addOnCompleteListener(this, task -> {

                    if (task.isSuccessful()) {

                        Toast.makeText(this,
                                "Google sign-in successful!",
                                Toast.LENGTH_SHORT).show();

                        openDashboard();

                    } else {
                        Toast.makeText(this,
                                "Firebase sign-in failed: " +
                                        (task.getException() != null
                                                ? task.getException().getMessage()
                                                : "Unknown error"),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void openDashboard() {
        Intent intent = new Intent(
                WelcomeActivity.this,
                DashboardActivity.class
        );
        startActivity(intent);
        finish();
    }
}
