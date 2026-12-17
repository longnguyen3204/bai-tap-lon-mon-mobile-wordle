package com.example.wordle.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.example.wordle.R;

/**
 * Một hàng ô chữ bấm được (Người 3). Màn Unscramble dùng hai hàng: hàng trả lời và khay chữ.
 */
public class LetterTilesView extends LinearLayout {

    public interface Listener {
        void onTileClick(int index);
    }

    private Listener listener;
    private TextView[] tiles = new TextView[0];

    public LetterTilesView(Context context) {

        super(context);
        setOrientation(HORIZONTAL);
        setGravity(Gravity.CENTER);
    }

    public LetterTilesView(Context context, AttributeSet attrs) {

        super(context, attrs);
        setOrientation(HORIZONTAL);
        setGravity(Gravity.CENTER);
    }

    public void setListener(Listener listener) {
        //
        this.listener =listener;

        for(int i = 0; i< tiles.length; i++){
            tiles[i].setClickable(listener != null && tiles[i].isEnabled());
        }

    }

    /** Vẽ lại cả hàng: số ô = letters.length, ký tự ' ' là ô trống. */
    public void setLetters(char[] letters) {
        //
        removeAllViews();

        tiles = new TextView[letters.length];

        for(int i = 0; i < letters.length ; i++){
            final int index = i;

            TextView tile = new TextView(getContext());

            LayoutParams params  = new LayoutParams(0, dpToPx(52), 1);

            params.setMargins(
                    dpToPx(3),dpToPx(3),
                    dpToPx(3), dpToPx(3)
            );

            tile.setLayoutParams(params);
            tile.setGravity(Gravity.CENTER);
            tile.setTextSize(24);
            tile.setTypeface(null, Typeface.BOLD);

            tile.setTextColor(ContextCompat.getColor(getContext(), R.color.text_primary));

            //tạo nền  và đường viền
            GradientDrawable background = new GradientDrawable();

            background.setColor(ContextCompat.getColor(getContext(), R.color.white));
            background.setStroke(dpToPx(2), ContextCompat.getColor(getContext(), R.color.board_border));

            tile.setBackground(background);

            //Hiển thị chữ cái
            if (letters[i] ==' '){
                tile.setText("");
            }else{
                tile.setText(String.valueOf(letters[i]));

            }

            //Gửi chỉ số ô được nhấn về Activity
            tile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(listener != null){
                        listener.onTileClick(index);
                    }
                }
            });

            tile.setClickable(listener != null);
            tiles[i] = tile;
            addView(tile);


        }
    }

    /** Ô đã dùng thì làm mờ và không bấm được. */
    public void setTileEnabled(int index, boolean enabled) {
        //
        if (index < 0 || index >= tiles.length){
            return;

        }
        tiles[index].setEnabled(enabled);
        tiles[index].setClickable(enabled && listener != null);

        if(enabled){
            tiles[index].setAlpha(1.0f);
        }else {
            tiles[index].setAlpha(0.35f);
        }
    }

    //Chuyển dp sang pixel
    private int dpToPx(int dp){
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}
