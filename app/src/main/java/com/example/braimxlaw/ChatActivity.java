
package com.example.braimxlaw;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.braimxlaw.BuildConfig;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ChatActivity extends AppCompatActivity {

    private EditText messageInput;
    private Button sendButton;
    private LinearLayout chatContainer;
    private ScrollView chatScroll;
    private Spinner modelSelector;

    private String selectedModel = "gemini";

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    private static final String API_URL =
            BuildConfig.API_BASE_URL + "/chat";

    private static final String PREFS_NAME =
            "BRAIMXLAW_SETTINGS";

    private static final String MODEL_KEY =
            "selected_ai_model";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        messageInput = findViewById(R.id.messageInput);
        sendButton = findViewById(R.id.sendButton);
        chatContainer = findViewById(R.id.chatContainer);
        chatScroll = findViewById(R.id.chatScroll);
        modelSelector = findViewById(R.id.modelSelector);

        setupModelSelector();

        sendButton.setOnClickListener(v -> sendMessage());
    }

    private void setupModelSelector() {

        String[] models = {
                "Gemini (Available)",
                "BRAIMXLAW AI (In development)"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                models
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        modelSelector.setAdapter(adapter);

        SharedPreferences preferences =
                getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        selectedModel = preferences.getString(
                MODEL_KEY,
                "gemini"
        );

        modelSelector.setSelection(
                selectedModel.equals("braimxlaw") ? 1 : 0
        );

        modelSelector.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            android.view.View view,
                            int position,
                            long id) {

                        selectedModel = position == 1
                                ? "braimxlaw"
                                : "gemini";

                        preferences.edit()
                                .putString(MODEL_KEY, selectedModel)
                                .apply();
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent) {
                    }
                }
        );
    }

    private String getModelDisplayName(String model) {
        return model.equals("gemini")
                ? "Gemini"
                : "BRAIMXLAW AI";
    }

    private void sendMessage() {

        String message = messageInput.getText().toString().trim();

        if (message.isEmpty()) {
            messageInput.setError("Please enter your concern");
            return;
        }

        // Capture the model selected for this request.
        String requestModel = selectedModel;
        String modelName = getModelDisplayName(requestModel);

        addMessage("You", message, true);

        messageInput.setText("");
        sendButton.setEnabled(false);
        sendButton.setText("SENDING...");

        addMessage(modelName, "Thinking...", false);

        executor.execute(() -> {

            String reply = getAiResponse(message, requestModel);

            mainHandler.post(() -> {

                int lastIndex = chatContainer.getChildCount() - 1;

                if (lastIndex >= 0) {
                    chatContainer.removeViewAt(lastIndex);
                }

                if (reply != null) {
                    addMessage(modelName, reply, false);
                } else {
                    addMessage(
                            modelName,
                            "Sorry, something went wrong. Please try again.",
                            false
                    );
                }

                sendButton.setEnabled(true);
                sendButton.setText("SEND");
            });
        });
    }

    private void addMessage(
            String sender,
            String message,
            boolean isUser) {

        TextView messageView = new TextView(this);

        messageView.setText(sender + "\n\n" + message);
        messageView.setTextColor(
                androidx.core.content.ContextCompat.getColor(
                        this,
                        R.color.primary_text
                )
        );
        messageView.setTextSize(15);
        messageView.setPadding(20, 14, 20, 14);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(8, 8, 8, 12);

        if (isUser) {
            params.gravity = Gravity.END;
            messageView.setBackgroundResource(
                    R.drawable.user_message_bg
            );
        } else {
            params.gravity = Gravity.START;
            messageView.setBackgroundResource(
                    R.drawable.ai_message_bg
            );
        }

        messageView.setLayoutParams(params);

        chatContainer.addView(messageView);

        chatScroll.post(() ->
                chatScroll.fullScroll(ScrollView.FOCUS_DOWN)
        );
    }

    private String getAiResponse(
            String message,
            String model) {

        HttpURLConnection connection = null;

        try {
            URL url = new URL(API_URL);
            connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("POST");
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(60000);
            connection.setDoOutput(true);

            connection.setRequestProperty(
                    "Content-Type",
                    "application/json; charset=UTF-8"
            );

            JSONObject requestBody = new JSONObject();
            requestBody.put("message", message);
            requestBody.put("model", model);

            byte[] data = requestBody.toString()
                    .getBytes(StandardCharsets.UTF_8);

            try (OutputStream output = connection.getOutputStream()) {
                output.write(data);
            }

            int statusCode = connection.getResponseCode();

            InputStream input =
                    (statusCode >= 200 && statusCode < 300)
                            ? connection.getInputStream()
                            : connection.getErrorStream();

            if (input == null) {
                return null;
            }

            StringBuilder response = new StringBuilder();

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            input,
                            StandardCharsets.UTF_8))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
            }

            android.util.Log.d(
                    "BRAIMXLAW_API",
                    "HTTP " + statusCode + ": " + response
            );

            JSONObject jsonResponse =
                    new JSONObject(response.toString());

            if (statusCode >= 200 && statusCode < 300) {
                return jsonResponse.optString("reply", null);
            }

            // Display the actual backend error.
            return jsonResponse.optString(
                    "detail",
                    "Unable to get an AI response. Please try again."
            );

        } catch (Exception e) {

            android.util.Log.e(
                    "BRAIMXLAW_API",
                    "API request failed: " + e.getMessage(),
                    e
            );

            return null;

        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
