package com.example.loginapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class EventRelativeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_relative);

        EditText emailInput = findViewById(R.id.emailInput);
        Button registerButton = findViewById(R.id.register_Button);
        TextView statusText = findViewById(R.id.statusText);

        registerButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            if (email.isEmpty()) {
                statusText.setText("Enter your student email first.");
            } else {
                statusText.setText("Registered: " + email);
            }
        });
    }
}
