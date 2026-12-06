package com.example.wordle.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

import com.example.wordle.game.GuessResult;

/** Lưới 6×5 (Người 3). */
public class BoardView extends LinearLayout {

    public BoardView(Context context) {
        super(context);
    }

    public BoardView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /** Hiện một chữ tại ô (row, col). letter = ' ' để xoá ô. */
    public void setLetter(int row, int col, char letter) {
        // TODO Người 3
    }

    /** Tô màu cả hàng theo kết quả chấm. */
    public void showResult(int row, GuessResult result) {
        // TODO Người 3
    }

    /** Xoá trắng lưới cho ván mới. */
    public void reset() {
        // TODO Người 3
    }
}
