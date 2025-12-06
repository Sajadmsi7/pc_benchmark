package com.example.pc;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "benchmark_history")
public class BenchmarkResult {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public long timestamp;
    public int cpuScore;
    public int gpuScore;
    public int ramScore;
    public int storageScore;
    public int totalScore;
    
    public BenchmarkResult(long timestamp, int cpuScore, int gpuScore, int ramScore, int storageScore) {
        this.timestamp = timestamp;
        this.cpuScore = cpuScore;
        this.gpuScore = gpuScore;
        this.ramScore = ramScore;
        this.storageScore = storageScore;
        this.totalScore = cpuScore + gpuScore + ramScore + storageScore;
    }
}
