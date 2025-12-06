package com.example.pc;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CompareActivity extends AppCompatActivity {

    // UI Components
    private AutoCompleteTextView acCpuA, acGpuA, acCpuB, acGpuB;
    private EditText etRamA, etRamB;
    private Spinner spDiskA, spDiskB;
    private Button btnCompare;
    private LinearLayout layoutResults;
    private ProgressBar progGamingA, progGamingB, progEditingA, progEditingB;
    private TextView tvWinner, tvDiff;
    private MaterialCardView cardWinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_compare);

        initializeViews();
        setupDropdowns();
        
        btnCompare.setOnClickListener(v -> compareSystems());
    }

    private void initializeViews() {
        acCpuA = findViewById(R.id.acCpuA);
        acGpuA = findViewById(R.id.acGpuA);
        acCpuB = findViewById(R.id.acCpuB);
        acGpuB = findViewById(R.id.acGpuB);
        etRamA = findViewById(R.id.etRamA);
        etRamB = findViewById(R.id.etRamB);
        spDiskA = findViewById(R.id.spDiskA);
        spDiskB = findViewById(R.id.spDiskB);
        btnCompare = findViewById(R.id.btnCompare);
        layoutResults = findViewById(R.id.layoutResults);
        progGamingA = findViewById(R.id.progGamingA);
        progGamingB = findViewById(R.id.progGamingB);
        progEditingA = findViewById(R.id.progEditingA);
        progEditingB = findViewById(R.id.progEditingB);
        tvWinner = findViewById(R.id.tvWinner);
        tvDiff = findViewById(R.id.tvDiff);
        cardWinner = findViewById(R.id.cardWinner);
    }

    private void setupDropdowns() {
        List<String> cpuList = new ArrayList<>(HardwareManager.cpuDatabase.keySet());
        List<String> gpuList = new ArrayList<>(HardwareManager.gpuDatabase.keySet());
        Collections.sort(cpuList);
        Collections.sort(gpuList);

        ArrayAdapter<String> cpuAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, cpuList);
        ArrayAdapter<String> gpuAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, gpuList);

        acCpuA.setAdapter(cpuAdapter);
        acCpuB.setAdapter(cpuAdapter);
        acGpuA.setAdapter(gpuAdapter);
        acGpuB.setAdapter(gpuAdapter);

        String[] storageTypes = {"HDD", "SATA SSD", "NVMe SSD"};
        ArrayAdapter<String> diskAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, storageTypes);
        spDiskA.setAdapter(diskAdapter);
        spDiskB.setAdapter(diskAdapter);
        spDiskA.setSelection(2);
        spDiskB.setSelection(2);
    }

    private void compareSystems() {
        // Validate inputs
        if (etRamA.getText().toString().isEmpty() || etRamB.getText().toString().isEmpty()) {
            Toast.makeText(this, "Please enter RAM for both systems", Toast.LENGTH_SHORT).show();
            return;
        }

        // Calculate Scores for System A
        int cpuA = HardwareManager.getCpuScore(acCpuA.getText().toString());
        int gpuA = HardwareManager.getGpuScore(acGpuA.getText().toString());
        int ramA = HardwareManager.getRamScore(Integer.parseInt(etRamA.getText().toString()));
        int diskA = HardwareManager.getDiskScore(spDiskA.getSelectedItem().toString());
        HardwareManager.Scores scoresA = HardwareManager.calculateScores(cpuA, gpuA, ramA, diskA);

        // Calculate Scores for System B
        int cpuB = HardwareManager.getCpuScore(acCpuB.getText().toString());
        int gpuB = HardwareManager.getGpuScore(acGpuB.getText().toString());
        int ramB = HardwareManager.getRamScore(Integer.parseInt(etRamB.getText().toString()));
        int diskB = HardwareManager.getDiskScore(spDiskB.getSelectedItem().toString());
        HardwareManager.Scores scoresB = HardwareManager.calculateScores(cpuB, gpuB, ramB, diskB);

        // Display Results
        layoutResults.setVisibility(View.VISIBLE);

        animateProgress(progGamingA, (int) scoresA.gaming);
        animateProgress(progGamingB, (int) scoresB.gaming);
        animateProgress(progEditingA, (int) scoresA.editing);
        animateProgress(progEditingB, (int) scoresB.editing);

        // Determine Winner
        double totalA = scoresA.gaming + scoresA.editing;
        double totalB = scoresB.gaming + scoresB.editing;

        if (totalA > totalB) {
            tvWinner.setText("SYSTEM A");
            tvWinner.setTextColor(0xFF00E5FF); // Cyan
            cardWinner.setStrokeColor(0xFF00E5FF);
            
            double diff = ((totalA - totalB) / totalB) * 100;
            tvDiff.setText(String.format("+%.1f%% Faster", diff));
            tvDiff.setTextColor(0xFF00E5FF);
            
        } else if (totalB > totalA) {
            tvWinner.setText("SYSTEM B");
            tvWinner.setTextColor(0xFFFF4081); // Pink
            cardWinner.setStrokeColor(0xFFFF4081);

            double diff = ((totalB - totalA) / totalA) * 100;
            tvDiff.setText(String.format("+%.1f%% Faster", diff));
            tvDiff.setTextColor(0xFFFF4081);
            
        } else {
            tvWinner.setText("DRAW");
            tvWinner.setTextColor(0xFFFFFFFF);
            cardWinner.setStrokeColor(0xFFFFFFFF);
            tvDiff.setText("Both systems are equal");
            tvDiff.setTextColor(0xFFAAAAAA);
        }
    }

    private void animateProgress(ProgressBar progressBar, int toProgress) {
        ObjectAnimator animation = ObjectAnimator.ofInt(progressBar, "progress", 0, toProgress);
        animation.setDuration(1200);
        animation.setInterpolator(new DecelerateInterpolator());
        animation.start();
    }
}