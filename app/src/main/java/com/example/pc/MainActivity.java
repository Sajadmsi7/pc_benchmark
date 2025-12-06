package com.example.pc;

import android.animation.ObjectAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // UI Components
    private AutoCompleteTextView autoCompleteCpu, autoCompleteGpu, spinnerStorage;
    private TextInputEditText etRam;
    private Button btnAnalyze, btnSaveReport, btnGoToCompare, btnViewAllGames, btnFindPerfectPc;
    private LinearLayout layoutResults;
    private ProgressBar progressDesktop, progressEditing;
    private TextView tvDesktopScore, tvEditingScore, tvUpgradeSuggestion;
    private TextView tvFpsCyberpunk, tvFpsCod, tvFpsGta;

    // Calculated Scores
    private double desktopScore = 0;
    private double gamingScore = 0;
    private double editingScore = 0;
    private String lastReport = "";
    
    // Effects
    private ToneGenerator toneGenerator;
    private Vibrator vibrator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Initialize Audio & Haptics
        toneGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 100);
        vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);

        initializeViews();
        setupDropdowns();
        setupListeners();
    }

    private void initializeViews() {
        autoCompleteCpu = findViewById(R.id.autoCompleteCpu);
        autoCompleteGpu = findViewById(R.id.autoCompleteGpu);
        spinnerStorage = findViewById(R.id.spinnerStorage);
        etRam = findViewById(R.id.etRam);
        btnAnalyze = findViewById(R.id.btnAnalyze);
        btnSaveReport = findViewById(R.id.btnSaveReport);
        btnGoToCompare = findViewById(R.id.btnGoToCompare);
        btnViewAllGames = findViewById(R.id.btnViewAllGames);
        btnFindPerfectPc = findViewById(R.id.btnFindPerfectPc); // New Button
        layoutResults = findViewById(R.id.layoutResults);
        progressDesktop = findViewById(R.id.progressDesktop);
        progressEditing = findViewById(R.id.progressEditing);
        tvDesktopScore = findViewById(R.id.tvDesktopScore);
        tvEditingScore = findViewById(R.id.tvEditingScore);
        tvUpgradeSuggestion = findViewById(R.id.tvUpgradeSuggestion);
        tvFpsCyberpunk = findViewById(R.id.tvFpsCyberpunk);
        tvFpsCod = findViewById(R.id.tvFpsCod);
        tvFpsGta = findViewById(R.id.tvFpsGta);
    }

    private void setupDropdowns() {
        // CPU Adapter from HardwareManager
        List<String> cpuList = new ArrayList<>(HardwareManager.cpuDatabase.keySet());
        Collections.sort(cpuList);
        ArrayAdapter<String> cpuAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, cpuList);
        autoCompleteCpu.setAdapter(cpuAdapter);

        // GPU Adapter from HardwareManager
        List<String> gpuList = new ArrayList<>(HardwareManager.gpuDatabase.keySet());
        Collections.sort(gpuList);
        ArrayAdapter<String> gpuAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, gpuList);
        autoCompleteGpu.setAdapter(gpuAdapter);

        // Storage Adapter
        String[] storageTypes = {"HDD 5400/7200RPM", "SATA SSD", "NVMe SSD"};
        ArrayAdapter<String> storageAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, storageTypes);
        spinnerStorage.setAdapter(storageAdapter);
        spinnerStorage.setText(storageTypes[2], false); // Default to NVMe
    }

    private void setupListeners() {
        btnAnalyze.setOnClickListener(v -> startAnalysisSequence());
        btnSaveReport.setOnClickListener(v -> saveReportToFile());
        btnGoToCompare.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CompareActivity.class);
            startActivity(intent);
        });
        btnViewAllGames.setOnClickListener(v -> showGameBenchmarks());
        btnFindPerfectPc.setOnClickListener(v -> showIdentitySelector());
    }

    private void showIdentitySelector() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View view = LayoutInflater.from(this).inflate(R.layout.bottom_sheet_identity, null);
        bottomSheetDialog.setContentView(view);

        AutoCompleteTextView spinnerRole = view.findViewById(R.id.spinnerRole);
        MaterialCardView cardRecommendation = view.findViewById(R.id.cardRecommendation);
        TextView tvRoleTagline = view.findViewById(R.id.tvRoleTagline);
        TextView tvRecCpu = view.findViewById(R.id.tvRecCpu);
        TextView tvRecGpu = view.findViewById(R.id.tvRecGpu);
        TextView tvRecRam = view.findViewById(R.id.tvRecRam);
        TextView tvRecDisk = view.findViewById(R.id.tvRecDisk);
        TextView tvRecModels = view.findViewById(R.id.tvRecModels); // New Text View

        // Populate Roles
        List<String> roles = new ArrayList<>(HardwareManager.profileDatabase.keySet());
        Collections.sort(roles);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, roles);
        spinnerRole.setAdapter(adapter);

        spinnerRole.setOnItemClickListener((parent, v, position, id) -> {
            String selectedRole = (String) parent.getItemAtPosition(position);
            HardwareManager.Profile profile = HardwareManager.profileDatabase.get(selectedRole);

            if (profile != null) {
                cardRecommendation.setVisibility(View.VISIBLE);
                tvRoleTagline.setText(profile.tagline);
                tvRecCpu.setText(profile.recommendedCpu);
                tvRecGpu.setText(profile.recommendedGpu);
                tvRecRam.setText(profile.recommendedRam);
                tvRecDisk.setText(profile.recommendedDisk);
                
                // Show recommended models
                if (profile.recommendedModels != null && !profile.recommendedModels.isEmpty()) {
                    tvRecModels.setText(profile.recommendedModels);
                } else {
                    tvRecModels.setText("No specific models suggested.");
                }
            }
        });

        bottomSheetDialog.show();
    }

    private void showGameBenchmarks() {
        if (gamingScore == 0) {
            Toast.makeText(this, "Please analyze a system first.", Toast.LENGTH_SHORT).show();
            return;
        }

        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View view = LayoutInflater.from(this).inflate(R.layout.bottom_sheet_games, null);
        bottomSheetDialog.setContentView(view);

        LinearLayout containerGames = view.findViewById(R.id.containerGames);
        List<HardwareManager.GameData> games = HardwareManager.getDetailedGameBenchmarks(gamingScore);

        for (HardwareManager.GameData game : games) {
            View itemView = LayoutInflater.from(this).inflate(R.layout.item_game_fps, containerGames, false);
            
            TextView tvName = itemView.findViewById(R.id.tvGameName);
            TextView tvFps = itemView.findViewById(R.id.tvFpsValue);
            TextView tvCategory = itemView.findViewById(R.id.tvCategory);
            ProgressBar progFps = itemView.findViewById(R.id.progFps);

            tvName.setText(game.name);
            tvFps.setText(game.fps + " FPS");
            tvCategory.setText(game.category);
            
            // Set progress max based on category to make bar meaningful
            if (game.category.equals("eSports")) progFps.setMax(400);
            else if (game.category.equals("Heavy AAA")) progFps.setMax(144);
            else progFps.setMax(240);
            
            progFps.setProgress(game.fps);

            containerGames.addView(itemView);
        }

        bottomSheetDialog.show();
    }

    private void startAnalysisSequence() {
        String ramStr = etRam.getText().toString().trim();
        if (ramStr.isEmpty()) {
            etRam.setError("Enter RAM amount");
            return;
        }

        // 1. Show Terminal Dialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_terminal, null);
        builder.setView(dialogView);
        builder.setCancelable(false);
        AlertDialog dialog = builder.create();
        
        // Transparent background for dialog to show rounded corners
        if (dialog.getWindow() != null) {
             dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }
        
        dialog.show();

        TextView tvConsoleLog = dialogView.findViewById(R.id.tvConsoleLog);
        ProgressBar progressBarTerminal = dialogView.findViewById(R.id.progressBarTerminal);

        // 2. Run "Fake" Diagnostics
        final String[] logs = {
            "Initializing hardware probe...",
            "Detected CPU architecture: x86_64",
            "Testing memory bandwidth...",
            "Benchmarking GPU CUDA cores...",
            "Analyzing storage IOPS...",
            "Compiling results...",
            "DONE."
        };

        final Handler handler = new Handler();
        new Thread(() -> {
            for (int i = 0; i < logs.length; i++) {
                final String log = logs[i];
                final int progress = (i + 1) * (100 / logs.length);
                
                // Play Beep Sound
                toneGenerator.startTone(ToneGenerator.TONE_PROP_BEEP, 50);
                
                try {
                    Thread.sleep(600); // Delay for effect
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                runOnUiThread(() -> {
                    String currentText = tvConsoleLog.getText().toString();
                    tvConsoleLog.setText(currentText + "\n> " + log);
                    progressBarTerminal.setProgress(progress);
                });
            }
            
            // 3. Close Dialog and Show Results
            runOnUiThread(() -> {
                dialog.dismiss();
                
                // Haptic Feedback (Vibration)
                if (vibrator != null && vibrator.hasVibrator()) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        vibrator.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE));
                    } else {
                        vibrator.vibrate(500);
                    }
                }
                
                analyzeSystem(); // Actual calculation
            });
        }).start();
    }

    private void analyzeSystem() {
        // Get Inputs
        String cpuModel = autoCompleteCpu.getText().toString().trim();
        String gpuModel = autoCompleteGpu.getText().toString().trim();
        String ramStr = etRam.getText().toString().trim();
        String storageType = spinnerStorage.getText().toString();

        // Use HardwareManager to get scores
        int cpuScore = HardwareManager.getCpuScore(cpuModel);
        int gpuScore = HardwareManager.getGpuScore(gpuModel);
        int ramScore = HardwareManager.getRamScore(Integer.parseInt(ramStr));
        int diskScore = HardwareManager.getDiskScore(storageType);

        // Calculate Weighted Scores
        HardwareManager.Scores scores = HardwareManager.calculateScores(cpuScore, gpuScore, ramScore, diskScore);
        
        desktopScore = scores.desktop;
        gamingScore = scores.gaming;
        editingScore = scores.editing;

        // Update UI
        layoutResults.setVisibility(View.VISIBLE);
        
        animateProgress(progressDesktop, (int) desktopScore);
        animateProgress(progressEditing, (int) editingScore);

        tvDesktopScore.setText(String.format("Score: %.0f%%", desktopScore));
        
        // Calculate FPS
        HardwareManager.GameFps fps = HardwareManager.estimateGameFps(gamingScore);
        tvFpsCyberpunk.setText(fps.cyberpunk + " FPS");
        tvFpsCod.setText(fps.cod + " FPS");
        tvFpsGta.setText(fps.gta + " FPS");

        // Interpret Editing Score
        String editingText;
        if (editingScore >= 85) editingText = "Workstation (8K / 3D Render)";
        else if (editingScore >= 70) editingText = "Pro (4K Video / Heavy Multi-task)";
        else if (editingScore >= 50) editingText = "Standard (1080p / Photo Edit)";
        else editingText = "Basic (Office / Light Edit)";
        tvEditingScore.setText(editingText);

        // Determine Bottleneck / Suggestion
        String suggestion = getSuggestion(cpuScore, gpuScore, ramScore, diskScore);
        tvUpgradeSuggestion.setText(suggestion);
        
        // Prepare report string
        lastReport = String.format(
            "CYBER BENCH LOG v2.4\n\n" +
            "TARGET:\nCPU: %s\nGPU: %s\nRAM: %sGB\nStorage: %s\n\n" +
            "PERFORMANCE DATA:\nProductivity: %.1f%%\nGaming Index: %.1f%%\n   > Cyberpunk 2077: %d FPS\n   > COD Warzone: %d FPS\n   > GTA V: %d FPS\nContent Creation: %.1f%%\n\n" +
            "ADVISORY:\n%s",
            cpuModel, gpuModel, ramStr, storageType,
            desktopScore, gamingScore, fps.cyberpunk, fps.cod, fps.gta, editingScore, suggestion
        );
    }
    
    private String getSuggestion(int cpu, int gpu, int ram, int disk) {
        int min = Math.min(Math.min(cpu, gpu), Math.min(ram, disk));
        
        if (min == disk && disk < 100) return "CRITICAL: HDD detected. Install NVMe SSD immediately for system responsiveness.";
        if (min == ram && ram < 75) return "ADVISORY: Low Memory. Upgrade to 16GB/32GB RAM.";
        if (min == gpu) return "BOTTLENECK: GPU. Upgrade graphics card for better frame rates.";
        if (min == cpu) return "BOTTLENECK: CPU. Processor is limiting system potential.";
        return "SYSTEM OPTIMAL: No critical upgrades required.";
    }

    private void animateProgress(ProgressBar progressBar, int toProgress) {
        ObjectAnimator animation = ObjectAnimator.ofInt(progressBar, "progress", 0, toProgress);
        animation.setDuration(1000); 
        animation.setInterpolator(new DecelerateInterpolator());
        animation.start();
    }

    private void saveReportToFile() {
        if (lastReport.isEmpty()) {
            Toast.makeText(this, "Run diagnostics first.", Toast.LENGTH_SHORT).show();
            return;
        }

        File file = new File(getExternalFilesDir(null), "CyberBench_Log.txt");
        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(lastReport.getBytes());
            Toast.makeText(this, "Log exported to: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error export log", Toast.LENGTH_SHORT).show();
        }
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (toneGenerator != null) {
            toneGenerator.release();
        }
    }
}