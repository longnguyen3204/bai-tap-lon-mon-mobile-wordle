package com.example.wordle.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/**
 * Một hàng ô chữ bấm được (Người 3). Màn Unscramble dùng hai hàng: hàng trả lời và khay chữ.
 */
public class LetterTilesView extends LinearLayout {

    public interface Listener {
        void onTileClick(int index);
    }

    public LetterTilesView(Context context) {
        super(context);
    }

    public LetterTilesView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setListener(Listener listener) {
        // TODO Người 3
    }

    /** Vẽ lại cả hàng: số ô = letters.length, ký tự ' ' là ô trống. */
    public void setLetters(char[] letters) {
        // TODO Người 3
    }

    /** Ô đã dùng thì làm mờ và không bấm được. */
    public void setTileEnabled(int index, boolean enabled) {
        // TODO Người 3
    }
}
