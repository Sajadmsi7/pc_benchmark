package com.example.pc;

import android.graphics.Color;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import java.util.ArrayList;
import java.util.List;

public class ChartUtils {

    public static void setupBarChart(BarChart chart, int userScore, int avgScore, String userLabel, String avgLabel) {
        List<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0f, userScore));
        entries.add(new BarEntry(1f, avgScore));

        BarDataSet set = new BarDataSet(entries, "Benchmark Score");
        set.setColors(Color.rgb(0, 229, 255), Color.rgb(100, 100, 100)); // User vs Avg colors
        set.setValueTextColor(Color.WHITE);
        set.setValueTextSize(12f);

        BarData data = new BarData(set);
        data.setBarWidth(0.5f);

        chart.setData(data);
        chart.getDescription().setEnabled(false);
        chart.getLegend().setEnabled(false);
        
        // Style Axis
        chart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
        chart.getXAxis().setTextColor(Color.WHITE);
        chart.getXAxis().setDrawGridLines(false);
        
        chart.getAxisLeft().setTextColor(Color.WHITE);
        chart.getAxisRight().setEnabled(false);
        
        chart.animateY(1500);
        chart.invalidate();
    }
}
