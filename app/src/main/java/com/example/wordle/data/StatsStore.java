package com.example.wordle.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.wordle.Constants;

/** Đọc/ghi thống kê bằng SharedPreferences (Người 4). Dùng các key trong Constants. */
public class StatsStore {

    private final SharedPreferences prefs;

    public StatsStore(Context context) {
        Context appContext = context.getApplicationContext() != null
                ? context.getApplicationContext()
                : context;
        this.prefs = appContext.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
    }

    public Stats load() {
        int played = prefs.getInt(Constants.KEY_PLAYED, 0);
        int wins = prefs.getInt(Constants.KEY_WINS, 0);
        int currentStreak = prefs.getInt(Constants.KEY_CURRENT_STREAK, 0);
        int maxStreak = prefs.getInt(Constants.KEY_MAX_STREAK, 0);
        return new Stats(played, wins, currentStreak, maxStreak);
    }

    public void recordWin() {
        Stats current = load();
        int newPlayed = current.played + 1;
        int newWins = current.wins + 1;
        int newStreak = current.currentStreak + 1;
        int newMaxStreak = Math.max(current.maxStreak, newStreak);

        prefs.edit()
                .putInt(Constants.KEY_PLAYED, newPlayed)
                .putInt(Constants.KEY_WINS, newWins)
                .putInt(Constants.KEY_CURRENT_STREAK, newStreak)
                .putInt(Constants.KEY_MAX_STREAK, newMaxStreak)
                .apply();
    }

    public void recordLoss() {
        Stats current = load();
        int newPlayed = current.played + 1;

        prefs.edit()
                .putInt(Constants.KEY_PLAYED, newPlayed)
                .putInt(Constants.KEY_CURRENT_STREAK, 0)
                .apply();
    }
}
