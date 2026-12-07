package com.example.wordle;

/** Hằng số dùng chung cho cả nhóm. Chỉ Người 1 sửa file này. */
public final class Constants {

    private Constants() {}

    // Từ điển đáp án trong assets/
    public static final String ANSWERS_FILE = "answers.txt";

    // SharedPreferences (Người 4 dùng trong StatsStore)
    public static final String PREFS_NAME = "wordle_stats";
    public static final String KEY_PLAYED = "played";
    public static final String KEY_WINS = "wins";
    public static final String KEY_CURRENT_STREAK = "current_streak";
    public static final String KEY_MAX_STREAK = "max_streak";
}
