package com.example.wordle.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.wordle.Constants;

/**
 * Đọc/ghi thống kê bằng SharedPreferences (Người 4). Mỗi chế độ chơi có bộ số riêng:
 * khoá thật = modeKey + "_" + khoá trong Constants, ví dụ "unscramble_timed_played".
 */
public class StatsStore {

    private final SharedPreferences prefs;
    private final String prefix;

    /** Ghép tên chế độ (Constants.MODE_*) và có giới hạn thời gian hay không thành khoá thống kê. */
    public static String modeKey(String mode, boolean timed) {
        return timed ? mode + "_timed" : mode;
    }

    public StatsStore(Context context, String modeKey) {
        Context appContext = context.getApplicationContext() != null
                ? context.getApplicationContext()
                : context;
        this.prefs = appContext.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
        this.prefix = modeKey + "_";
    }

    public Stats load() {
        int played = prefs.getInt(prefix + Constants.KEY_PLAYED, 0);
        int wins = prefs.getInt(prefix + Constants.KEY_WINS, 0);
        int currentStreak = prefs.getInt(prefix + Constants.KEY_CURRENT_STREAK, 0);
        int maxStreak = prefs.getInt(prefix + Constants.KEY_MAX_STREAK, 0);
        return new Stats(played, wins, currentStreak, maxStreak);
    }

    public void recordWin() {
        Stats current = load();
        int newPlayed = current.played + 1;
        int newWins = current.wins + 1;
        int newStreak = current.currentStreak + 1;
        int newMaxStreak = Math.max(current.maxStreak, newStreak);

        prefs.edit()
                .putInt(prefix + Constants.KEY_PLAYED, newPlayed)
                .putInt(prefix + Constants.KEY_WINS, newWins)
                .putInt(prefix + Constants.KEY_CURRENT_STREAK, newStreak)
                .putInt(prefix + Constants.KEY_MAX_STREAK, newMaxStreak)
                .apply();
    }

    public void recordLoss() {
        Stats current = load();
        int newPlayed = current.played + 1;

        prefs.edit()
                .putInt(prefix + Constants.KEY_PLAYED, newPlayed)
                .putInt(prefix + Constants.KEY_CURRENT_STREAK, 0)
                .apply();
    }
}
