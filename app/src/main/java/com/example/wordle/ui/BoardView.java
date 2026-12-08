package com.example.wordle.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;

import android.graphics.drawable.GradientDrawable;
import com.example.wordle.R;
import com.example.wordle.game.LetterState;

/** Lưới 6×5 (Người 3). */
public class BoardView extends LinearLayout {

    private TextView[][] cells = new TextView[6][5];

    public BoardView(Context context) {

        super(context);
        init();
    }

    public BoardView(Context context, AttributeSet attrs) {

        super(context, attrs);
        init();
    }
//    Tạo lưới 6 hàng và 5 cột
    private void init(){
        setOrientation(LinearLayout.VERTICAL);
        setGravity(Gravity.CENTER);

        int margin = Math.round(3 * getResources().getDisplayMetrics().density);

        for (int i = 0; i < 6; i++){
            LinearLayout row = new LinearLayout(getContext());
            row.setOrientation(LinearLayout.HORIZONTAL);

            LayoutParams rowParams = new LayoutParams(
                    LayoutParams.MATCH_PARENT, 0, 1
            );

            addView(row, rowParams);
            for (int j =0; j < 5; j++){
                TextView cell = new TextView(getContext());

                LayoutParams cellParams = new LayoutParams(0, LayoutParams.MATCH_PARENT, 1);

                cellParams.setMargins(margin,margin,margin,margin);

                cell.setGravity(Gravity.CENTER);
                cell.setTextSize(26);
                cell.setTypeface(null, Typeface.BOLD);

                cells[i][j] = cell ;
                row.addView(cell, cellParams);


            }
        }
        reset();
    }
    /** Hiện một chữ tại ô (row, col). letter = ' ' để xoá ô. */
    public void setLetter(int row, int col, char letter) {
        if (row < 0 || row >= 6 || col < 0 ||col >=5){
            return;
        }
        if(letter == ' '){
            cells[row][col].setText("");
        }else{
            cells[row][col].setText(String.valueOf(Character.toUpperCase(letter)));
        }
    }

//    Tô màu các ô theo kết quả
    public void showResult(int row, LetterState[] states) {
        if (row < 0 || row >= 6 || states == null || states.length != 5){
            return;
        }
        for(int i = 0; i < 5; i++){
            switch (states[i]){
                case CORRECT:
                    cells[row][i].setBackgroundColor(getContext().getColor(R.color.correct));
                    cells[row][i].setTextColor(getContext().getColor(R.color.white));
                    break;
                case PRESENT:
                    cells[row][i].setBackgroundColor(getContext().getColor(R.color.present));
                    cells[row][i].setTextColor(getContext().getColor(R.color.text_primary));
                    break;
                case ABSENT:
                    cells[row][i].setBackgroundColor(getContext().getColor(R.color.absent));
                    cells[row][i].setTextColor(getContext().getColor(R.color.white));
                    break;
            }
        }
    }

    /** Xoá trắng lưới cho ván mới. */
    public void reset() {

        int stroke = Math.round(2 * getResources().getDisplayMetrics().density);

        for (int i =0; i < 6; i++){
            for(int j =0; j < 5; j++){
                cells[i][j].setText("");
                cells[i][j].setTextColor(getContext().getColor(R.color.text_primary));

                GradientDrawable background =  new GradientDrawable();

                background.setColor(getContext().getColor(R.color.white));
                background.setStroke(stroke, getContext().getColor(R.color.board_border));

                cells[i][j].setBackground(background);

            }
        }
    }
}
