package com.example.smartattendanesystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Author: Tejas Solanki
 */
public class OTPActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);

        Button btnContinue = findViewById(R.id.btn_otp_continue);
        TextView tvResend = findViewById(R.id.tv_resend);

        btnContinue.setOnClickListener(v -> {
            // In a live app, you would verify the OTP via Firebase here
            Toast.makeText(OTPActivity.this, "OTP Verified", Toast.LENGTH_SHORT).show();
            
            // Navigate to Home Screen
            Intent intent = new Intent(OTPActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        tvResend.setOnClickListener(v -> Toast.makeText(OTPActivity.this, "OTP Resent", Toast.LENGTH_SHORT).show());
    }
}
