package com.example.loginapp;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;


public class RegistrationDetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_details);
        TextView detailsNameText = findViewById(R.id.detailsNameText);
        TextView detailsEmailText = findViewById(R.id.detailsEmailText);
        Button shareButton = findViewById(R.id.shareButton);
        String extraName = getIntent().getStringExtra(MainActivity.EXTRA_NAME);
        String extraEmail = getIntent().getStringExtra(MainActivity.EXTRA_EMAIL);
        String name = extraName != null ? extraName : "Name not provided";
        String email = extraEmail != null ? extraEmail : "Email not provided";
        detailsNameText.setText("Registered: " + name);
        detailsEmailText.setText(email);
        shareButton.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Registered: " + name);
            try {
                startActivity(Intent.createChooser(shareIntent, "Share registration"));
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No app available to share.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}