package com.example.pc;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class BenchmarkEngine {

    public interface BenchmarkCallback {
        void onProgress(int progress);
        void onFinished(int score);
    }

    // ==========================================
    // CPU Benchmark (Single Core & Multi Core)
    // ==========================================
    public void runCpuBenchmark(BenchmarkCallback callback) {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();
            
            // تست اعداد اول (Prime Numbers) - فشار ریاضی سنگین
            int primeCount = 0;
            for (int i = 2; i < 150000; i++) {
                if (isPrime(i)) primeCount++;
                // آپدیت پروگرس بار (نمایشی)
                if (i % 1500 == 0) {
                    int progress = (int) ((i / 150000.0) * 100);
                    updateProgress(callback, progress);
                }
            }

            // تست اعشاری (Floating Point)
            double temp = 1.0;
            for (int i = 0; i < 1000000; i++) {
                temp = Math.sin(temp) + Math.cos(temp);
            }

            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            // فرمول امتیازدهی: هرچه زمان کمتر، امتیاز بیشتر
            // پایه 10000 تقسیم بر زمان
            int score = (int) (200000 / duration); 
            
            updateFinished(callback, Math.min(score, 10000)); // Max Cap
        }).start();
    }

    private boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // ==========================================
    // RAM Benchmark (Memory Copy Speed)
    // ==========================================
    public void runRamBenchmark(BenchmarkCallback callback) {
        new Thread(() -> {
            long startTime = System.currentTimeMillis();
            
            int arraySize = 1024 * 1024; // 1 MB block
            byte[] source = new byte[arraySize];
            byte[] dest = new byte[arraySize];
            new Random().nextBytes(source);

            // کپی کردن 500 مگابایت دیتا در حافظه
            int iterations = 500; 
            for (int i = 0; i < iterations; i++) {
                System.arraycopy(source, 0, dest, 0, arraySize);
                
                int progress = (int) ((i / (double)iterations) * 100);
                updateProgress(callback, progress);
            }

            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime; // ms

            // فرمول: MB/s = (iterations * 1MB) / (duration / 1000)
            double speedMBps = (iterations * 1000.0) / duration;
            int score = (int) (speedMBps / 10); // Scale down for score

            updateFinished(callback, score);
        }).start();
    }

    // ==========================================
    // Storage Benchmark (Read/Write Speed)
    // ==========================================
    public void runStorageBenchmark(Context context, BenchmarkCallback callback) {
        new Thread(() -> {
            File internalDir = context.getFilesDir();
            File testFile = new File(internalDir, "bench_test.tmp");
            byte[] data = new byte[1024 * 1024 * 5]; // 5 MB Chunk
            new Random().nextBytes(data);

            long startTime = System.currentTimeMillis();

            try {
                // Write Test (50 MB total)
                FileOutputStream fos = new FileOutputStream(testFile);
                for (int i = 0; i < 10; i++) {
                    fos.write(data);
                    updateProgress(callback, i * 5); // 0 to 50%
                }
                fos.close();

                // Read Test
                FileInputStream fis = new FileInputStream(testFile);
                byte[] buffer = new byte[1024 * 1024];
                int count = 0;
                while (fis.read(buffer) != -1) {
                    count++;
                    if (count % 5 == 0) {
                         // 50% to 100%
                        updateProgress(callback, 50 + (count * 2));
                    }
                }
                fis.close();
                testFile.delete();

                long endTime = System.currentTimeMillis();
                long duration = endTime - startTime;

                // فرمول امتیاز
                int score = (int) (50000 / duration);
                updateFinished(callback, score);

            } catch (Exception e) {
                e.printStackTrace();
                updateFinished(callback, 0);
            }
        }).start();
    }

    // Helper Helpers
    private void updateProgress(BenchmarkCallback callback, int progress) {
        new Handler(Looper.getMainLooper()).post(() -> callback.onProgress(progress));
    }

    private void updateFinished(BenchmarkCallback callback, int score) {
        new Handler(Looper.getMainLooper()).post(() -> callback.onFinished(score));
    }
}
