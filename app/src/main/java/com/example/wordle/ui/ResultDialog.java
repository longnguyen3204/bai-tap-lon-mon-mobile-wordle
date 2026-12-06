package com.example.wordle.ui;

import android.content.Context;

/** Dialog thắng/thua (Người 4). */
public final class ResultDialog {

    private ResultDialog() {}

    /** Hiện kết quả; khi thua phải hiện answer. Bấm Chơi lại thì gọi onPlayAgain. */
    public static void show(Context context, boolean won, String answer, Runnable onPlayAgain) {
        // TODO Người 4
    }
}
