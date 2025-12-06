package com.example.pc;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface BenchmarkDao {
    @Insert
    void insert(BenchmarkResult result);

    @Query("SELECT * FROM benchmark_history ORDER BY timestamp DESC")
    LiveData<List<BenchmarkResult>> getAllResults();
}
