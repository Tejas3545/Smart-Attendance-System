package com.example.smartattendanesystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

/**
 * Author: Tejas Solanki
 */
public class MainActivity extends AppCompatActivity {

    private EditText phoneEditText;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Check if user is already signed in
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if(currentUser != null){
            goToHome();
            return;
        }

        setContentView(R.layout.activity_main);

        phoneEditText = findViewById(R.id.phone_number);
        Button continueButton = findViewById(R.id.btn_continue);
        MaterialButton googleButton = findViewById(R.id.btn_google);
        MaterialButton instituteButton = findViewById(R.id.btn_institute);

        continueButton.setOnClickListener(v -> {
            String phone = phoneEditText.getText().toString().trim();
            if (!phone.isEmpty()) {
                // Navigate to OTP screen for phone verification
                Intent intent = new Intent(MainActivity.this, OTPActivity.class);
                intent.putExtra("phone", phone);
                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this, "Please enter phone number", Toast.LENGTH_SHORT).show();
            }
        });

        googleButton.setOnClickListener(v -> {
            // TODO: Implement Google Sign-In Logic
            Toast.makeText(MainActivity.this, "Connecting to Google...", Toast.LENGTH_SHORT).show();
        });

        instituteButton.setOnClickListener(v -> {
            // TODO: Implement Institute Email Sign-in
            Toast.makeText(MainActivity.this, "Connecting to Atmiya Portal...", Toast.LENGTH_SHORT).show();
        });
    }

    private void goToHome() {
        Intent intent = new Intent(MainActivity.this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
