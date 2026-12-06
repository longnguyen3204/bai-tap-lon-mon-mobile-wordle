package com.example.wordle.data;

import android.content.Context;

/** Đọc/ghi thống kê bằng SharedPreferences (Người 4). Dùng các key trong Constants. */
public class StatsStore {

    public StatsStore(Context context) {
        // TODO Người 4
    }

    public Stats load() {
        return new Stats(0, 0, 0, 0); // TODO Người 4
    }

    public void recordWin() {
        // TODO Người 4
    }

    public void recordLoss() {
        // TODO Người 4
    }
}
