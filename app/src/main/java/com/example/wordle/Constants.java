package com.example.wordle;

/** Hằng số dùng chung cho cả nhóm. Chỉ Người 1 sửa file này. */
public final class Constants {

    private Constants() {}

    // Luật chơi
    public static final int WORD_LENGTH = 5;
    public static final int MAX_GUESSES = 6;

    // Từ điển trong assets/
    public static final String ANSWERS_FILE = "answers.txt";
    public static final String ALLOWED_FILE = "allowed.txt";

    // SharedPreferences (Người 4 dùng trong StatsStore)
    public static final String PREFS_NAME = "wordle_stats";
    public static final String KEY_PLAYED = "played";
    public static final String KEY_WINS = "wins";
    public static final String KEY_CURRENT_STREAK = "current_streak";
    public static final String KEY_MAX_STREAK = "max_streak";

    // Bundle khi xoay màn hình (GameActivity.onSaveInstanceState)
    public static final String STATE_ANSWER = "state_answer";
    public static final String STATE_GUESSES = "state_guesses";
}
