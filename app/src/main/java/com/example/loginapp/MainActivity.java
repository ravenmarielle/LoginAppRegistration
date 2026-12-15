package com.example.loginapp;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_NAME = "com.example.campusevents.EXTRA_NAME";
    public static final String EXTRA_EMAIL = "com.example.campusevents.EXTRA_EMAIL";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText nameInput = findViewById(R.id.nameInput);
        EditText emailInput = findViewById(R.id.emailInput);
        Button registerButton = findViewById(R.id.registerButton);
        TextView statusText = findViewById(R.id.statusText);
        registerButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            if (name.isEmpty()) {
                statusText.setText("Enter your full name first.");
                return;
            }
            if (email.isEmpty()) {
                statusText.setText("Enter your student email first.");
                return;
            }
            statusText.setText("");
            Intent intent = new Intent(MainActivity.this, RegistrationDetailsActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            intent.putExtra(EXTRA_EMAIL, email);
            startActivity(intent);
        });
    }

    @Override protected void onStart()   {
        super.onStart();   Log.d(TAG, "onStart"); }

    @Override protected void onResume()  {
        super.onResume();  Log.d(TAG, "onResume"); }

    @Override protected void onPause()   {
        super.onPause();   Log.d(TAG, "onPause"); }

    @Override protected void onStop()    {
        super.onStop();    Log.d(TAG, "onStop"); }
    @Override protected void onRestart() {
        super.onRestart(); Log.d(TAG, "onRestart"); }

    }