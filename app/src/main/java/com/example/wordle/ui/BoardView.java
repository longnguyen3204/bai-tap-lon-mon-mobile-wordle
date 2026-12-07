package com.example.wordle.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

import com.example.wordle.game.LetterState;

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

    /** Tô màu cả hàng: states[i] là màu của ô cột i. */
    public void showResult(int row, LetterState[] states) {
        // TODO Người 3
    }

    /** Xoá trắng lưới cho ván mới. */
    public void reset() {
        // TODO Người 3
    }
}
