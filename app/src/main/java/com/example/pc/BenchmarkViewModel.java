package com.example.pc;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import java.util.List;

public class BenchmarkViewModel extends AndroidViewModel {

    private final BenchmarkDao dao;
    private final BenchmarkEngine engine;
    
    private final MutableLiveData<Integer> cpuProgress = new MutableLiveData<>();
    private final MutableLiveData<Integer> ramProgress = new MutableLiveData<>();
    private final MutableLiveData<Integer> storageProgress = new MutableLiveData<>();
    
    private final MutableLiveData<BenchmarkResult> finalResult = new MutableLiveData<>();

    public BenchmarkViewModel(Application application) {
        super(application);
        AppDatabase db = AppDatabase.getDatabase(application);
        dao = db.benchmarkDao();
        engine = new BenchmarkEngine();
    }

    public LiveData<Integer> getCpuProgress() { return cpuProgress; }
    public LiveData<Integer> getRamProgress() { return ramProgress; }
    public LiveData<Integer> getStorageProgress() { return storageProgress; }
    public LiveData<BenchmarkResult> getFinalResult() { return finalResult; }

    public void startFullBenchmark() {
        // اجرا به صورت متوالی (Sequential) برای جلوگیری از هنگ کردن
        // 1. CPU
        engine.runCpuBenchmark(new BenchmarkEngine.BenchmarkCallback() {
            @Override
            public void onProgress(int progress) {
                cpuProgress.postValue(progress);
            }

            @Override
            public void onFinished(int cpuScore) {
                // 2. RAM (پس از اتمام CPU)
                runRamTest(cpuScore);
            }
        });
    }

    private void runRamTest(int cpuScore) {
        engine.runRamBenchmark(new BenchmarkEngine.BenchmarkCallback() {
            @Override
            public void onProgress(int progress) {
                ramProgress.postValue(progress);
            }

            @Override
            public void onFinished(int ramScore) {
                // 3. Storage (پس از اتمام RAM)
                runStorageTest(cpuScore, ramScore);
            }
        });
    }

    private void runStorageTest(int cpuScore, int ramScore) {
        engine.runStorageBenchmark(getApplication(), new BenchmarkEngine.BenchmarkCallback() {
            @Override
            public void onProgress(int progress) {
                storageProgress.postValue(progress);
            }

            @Override
            public void onFinished(int storageScore) {
                // GPU Score (فعلا شبیه‌سازی شده چون نیاز به OpenGL دارد)
                int gpuScore = (int) (cpuScore * 0.8); 

                BenchmarkResult result = new BenchmarkResult(
                        System.currentTimeMillis(),
                        cpuScore, gpuScore, ramScore, storageScore
                );
                
                // ذخیره در دیتابیس در ترد جداگانه
                new Thread(() -> dao.insert(result)).start();
                
                finalResult.postValue(result);
            }
        });
    }
    
    public LiveData<List<BenchmarkResult>> getHistory() {
        return dao.getAllResults();
    }
}
