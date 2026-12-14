package com.example.wordle;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toolbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.wordle.data.Stats;
import com.example.wordle.data.StatsStore;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.progressindicator.LinearProgressIndicator;

/** Màn hình thống kê (Người 4). */
public class StatsActivity extends AppCompatActivity {

    private StatsStore statsStore;
    private TextView tvPlayed;
    private TextView tvWinRate;
    private TextView tvCurrentStreak;
    private TextView tvMaxStreak;
    private TextView tvWinCount;
    private TextView tvLossCount;
    private ProgressBar progressWinRate;
    private TextView tvEmptyHint;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_stats);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        // TODO Người 4: cho chọn 1 trong 4 chế độ rồi tạo lại statsStore và renderStats()
        statsStore = new StatsStore(this, StatsStore.modeKey(Constants.MODE_WORDLE, false));
        tvPlayed = findViewById(R.id.tvStatPlayed);
        tvWinRate = findViewById(R.id.tvStatWinRate);
        tvCurrentStreak = findViewById(R.id.tvStatCurrentStreak);
        tvMaxStreak = findViewById(R.id.tvStatMaxStreak);
        tvWinCount = findViewById(R.id.tvWinCount);
        tvLossCount = findViewById(R.id.tvLossCount);
        progressWinRate = findViewById(R.id.progressWinRate);
        tvEmptyHint = findViewById(R.id.tvEmptyHint);

        renderStats();
    }

    @Override
    protected void onResume() {
        super.onResume();
        renderStats();
    }

    private void renderStats() {
        Stats stats = statsStore.load();
        int winRate = stats.winRate();
        int losses = Math.max(0, stats.played - stats.wins);

        tvPlayed.setText(String.valueOf(stats.played));
        tvWinRate.setText(winRate + "%");
        tvCurrentStreak.setText(String.valueOf(stats.currentStreak));
        tvMaxStreak.setText(String.valueOf(stats.maxStreak));
        tvWinCount.setText("Thắng: " + stats.wins);
        tvLossCount.setText("Thua: " + losses);
        progressWinRate.setProgress(winRate);
        tvEmptyHint.setVisibility(stats.played == 0 ? View.VISIBLE : View.GONE);
    }
}
