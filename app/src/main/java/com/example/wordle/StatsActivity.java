package com.example.wordle;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toolbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.wordle.data.Stats;
import com.example.wordle.data.StatsStore;

/** Màn hình thống kê (Người 4). */
public class StatsActivity extends AppCompatActivity {

    private String selectedMode = Constants.MODE_WORDLE;
    private boolean selectedTimed = false;

    private Button btnModeWordle;
    private Button btnModeUnscramble;
    private Button btnUntimed;
    private Button btnTimed;
    private TextView tvSelectedModeLabel;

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

        btnModeWordle = findViewById(R.id.btnModeWordle);
        btnModeUnscramble = findViewById(R.id.btnModeUnscramble);
        btnUntimed = findViewById(R.id.btnUntimed);
        btnTimed = findViewById(R.id.btnTimed);
        tvSelectedModeLabel = findViewById(R.id.tvSelectedModeLabel);

        tvPlayed = findViewById(R.id.tvStatPlayed);
        tvWinRate = findViewById(R.id.tvStatWinRate);
        tvCurrentStreak = findViewById(R.id.tvStatCurrentStreak);
        tvMaxStreak = findViewById(R.id.tvStatMaxStreak);
        tvWinCount = findViewById(R.id.tvWinCount);
        tvLossCount = findViewById(R.id.tvLossCount);
        progressWinRate = findViewById(R.id.progressWinRate);
        tvEmptyHint = findViewById(R.id.tvEmptyHint);

        btnModeWordle.setOnClickListener(v -> selectMode(Constants.MODE_WORDLE, selectedTimed));
        btnModeUnscramble.setOnClickListener(v -> selectMode(Constants.MODE_UNSCRAMBLE, selectedTimed));
        btnUntimed.setOnClickListener(v -> selectMode(selectedMode, false));
        btnTimed.setOnClickListener(v -> selectMode(selectedMode, true));

        renderStats();
    }

    @Override
    protected void onResume() {
        super.onResume();
        renderStats();
    }

    private void selectMode(String mode, boolean timed) {
        selectedMode = mode;
        selectedTimed = timed;
        renderStats();
    }

    private void renderStats() {
        updateFilterButtons();

        String modeKey = StatsStore.modeKey(selectedMode, selectedTimed);
        Stats stats = new StatsStore(this, modeKey).load();
        int winRate = stats.winRate();
        int losses = Math.max(0, stats.played - stats.wins);

        tvSelectedModeLabel.setText(formatModeLabel(selectedMode, selectedTimed));
        tvPlayed.setText(String.valueOf(stats.played));
        tvWinRate.setText(winRate + "%");
        tvCurrentStreak.setText(String.valueOf(stats.currentStreak));
        tvMaxStreak.setText(String.valueOf(stats.maxStreak));
        tvWinCount.setText("Thắng: " + stats.wins);
        tvLossCount.setText("Thua: " + losses);
        progressWinRate.setProgress(winRate);
        tvEmptyHint.setVisibility(stats.played == 0 ? View.VISIBLE : View.GONE);
    }

    private void updateFilterButtons() {
        boolean isWordle = Constants.MODE_WORDLE.equals(selectedMode);
        styleToggleButton(btnModeWordle, isWordle, R.color.correct, R.color.white);
        styleToggleButton(btnModeUnscramble, !isWordle, R.color.present, R.color.text_primary);
        styleToggleButton(btnUntimed, !selectedTimed, R.color.absent, R.color.white);
        styleToggleButton(btnTimed, selectedTimed, R.color.absent, R.color.white);
    }

    private void styleToggleButton(Button button, boolean active, int activeBgRes, int activeTextRes) {
        int bgColor = ContextCompat.getColor(this, active ? activeBgRes : R.color.empty);
        int textColor = ContextCompat.getColor(this, active ? activeTextRes : R.color.text_primary);
        button.setBackgroundTintList(ColorStateList.valueOf(bgColor));
        button.setTextColor(textColor);
    }

    private String formatModeLabel(String mode, boolean timed) {
        String modeName = Constants.MODE_WORDLE.equals(mode)
                ? getString(R.string.mode_wordle)
                : getString(R.string.mode_unscramble);
        String timeName = timed ? getString(R.string.timed_mode) : "Không giới hạn";
        return modeName + " · " + timeName;
    }
}
