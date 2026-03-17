package com.example.smartattendanesystem;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        CardView btnScanFace = view.findViewById(R.id.btn_scan_face);
        CardView btnBiometric = view.findViewById(R.id.btn_biometric);

        btnScanFace.setOnClickListener(v -> 
            Toast.makeText(getContext(), "Opening Face Scanner...", Toast.LENGTH_SHORT).show()
        );

        btnBiometric.setOnClickListener(v -> 
            Toast.makeText(getContext(), "Initializing Biometric Sensor...", Toast.LENGTH_SHORT).show()
        );

        return view;
    }
}
