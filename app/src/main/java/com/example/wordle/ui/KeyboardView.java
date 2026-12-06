package com.example.wordle.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

import com.example.wordle.game.LetterState;

/** Bàn phím ảo QWERTY + ENTER + DEL (Người 3). */
public class KeyboardView extends LinearLayout {

    public interface Listener {
        void onLetter(char letter);

        void onEnter();

        void onDelete();
    }

    private Listener listener;

    public KeyboardView(Context context) {
        super(context);
    }

    public KeyboardView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    /** Tô màu một phím. Chỉ được đổi sang trạng thái tốt hơn trạng thái hiện tại. */
    public void setKeyState(char letter, LetterState state) {
        // TODO Người 3
    }

    /** Đưa mọi phím về màu mặc định cho ván mới. */
    public void reset() {
        // TODO Người 3
    }
}
