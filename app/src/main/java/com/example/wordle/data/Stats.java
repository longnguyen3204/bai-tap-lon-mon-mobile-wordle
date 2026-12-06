package com.example.wordle.data;

/** Số liệu thống kê (Người 4). */
public class Stats {

    public final int played;
    public final int wins;
    public final int currentStreak;
    public final int maxStreak;

    public Stats(int played, int wins, int currentStreak, int maxStreak) {
        this.played = played;
        this.wins = wins;
        this.currentStreak = currentStreak;
        this.maxStreak = maxStreak;
    }

    /** Tỷ lệ thắng 0–100. */
    public int winRate() {
        return played == 0 ? 0 : wins * 100 / played;
    }
}
