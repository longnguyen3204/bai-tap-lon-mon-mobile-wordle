package com.example.wordle;

/** Hằng số dùng chung cho cả nhóm. Chỉ Người 1 sửa file này. */
public final class Constants {

    private Constants() {}

    // Từ điển đáp án trong assets/
    public static final String ANSWERS_FILE = "answers.txt";
    public static final String UNSCRAMBLE_ANSWERS_FILE = "UnscrambleAnswers.txt";

    // SharedPreferences (Người 4 dùng trong StatsStore)
    public static final String PREFS_NAME = "wordle_stats";
    public static final String KEY_PLAYED = "played";
    public static final String KEY_WINS = "wins";
    public static final String KEY_CURRENT_STREAK = "current_streak";
    public static final String KEY_MAX_STREAK = "max_streak";

    // Chế độ chơi: MainActivity gửi EXTRA_TIMED sang GameActivity / UnscrambleActivity
    public static final String EXTRA_TIMED = "extra_timed";
    public static final int WORDLE_TIME_LIMIT = 180;       // giây
    public static final int UNSCRAMBLE_TIME_LIMIT = 60;    // giây
    public static final int UNSCRAMBLE_MAX_TRIES = 6;

    // Tên chế độ, dùng ghép khoá thống kê qua StatsStore.modeKey()
    public static final String MODE_WORDLE = "wordle";
    public static final String MODE_UNSCRAMBLE = "unscramble";
}
