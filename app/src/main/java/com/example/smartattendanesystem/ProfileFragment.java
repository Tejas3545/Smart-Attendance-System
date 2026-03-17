package com.example.smartattendanesystem;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;

/**
 * Author: Tejas Solanki
 */
public class ProfileFragment extends Fragment {

    private TextInputEditText etName, etId, etEmail, etPhone;
    private Button btnSave;
    private SharedPreferences sharedPreferences;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        etName = view.findViewById(R.id.et_name);
        etId = view.findViewById(R.id.et_id);
        etEmail = view.findViewById(R.id.et_email);
        etPhone = view.findViewById(R.id.et_phone);
        btnSave = view.findViewById(R.id.btn_save_profile);

        sharedPreferences = getActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);

        // Load existing data
        loadProfileData();

        btnSave.setOnClickListener(v -> {
            saveProfileData();
        });

        return view;
    }

    private void loadProfileData() {
        etName.setText(sharedPreferences.getString("name", "Tejas Solanki"));
        etId.setText(sharedPreferences.getString("id", "21010101001"));
        etEmail.setText(sharedPreferences.getString("email", "tejas.solanki@atmiya.edu.in"));
        etPhone.setText(sharedPreferences.getString("phone", "+91 9876543210"));
    }

    private void saveProfileData() {
        String name = etName.getText().toString();
        String id = etId.getText().toString();
        String email = etEmail.getText().toString();
        String phone = etPhone.getText().toString();

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("name", name);
        editor.putString("id", id);
        editor.putString("email", email);
        editor.putString("phone", phone);
        editor.apply();

        Toast.makeText(getContext(), "Profile updated successfully!", Toast.LENGTH_SHORT).show();

        // Update the header in HomeActivity real-time
        if (getActivity() instanceof HomeActivity) {
            ((HomeActivity) getActivity()).updateUsername(name);
        }
    }
}
