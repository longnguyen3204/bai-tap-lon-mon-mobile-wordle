package com.example.wordle.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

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
}
