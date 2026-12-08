package com.example.wordle.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import com.example.wordle.R;
/** Bàn phím ảo QWERTY + ENTER + DEL. */
public class KeyboardView extends LinearLayout {

    public interface Listener {
        void onLetter(char letter);

        void onEnter();

        void onDelete();
    }

    private Listener listener;
    private Button[] letterButtons = new Button[26];
    public KeyboardView(Context context) {

        super(context);
        init();
    }

    public KeyboardView(Context context, AttributeSet attrs) {

        super(context, attrs);
        init();
    }

    private void init(){
        setOrientation(LinearLayout.VERTICAL);

        //Nạp giao diện bàn phím
        LayoutInflater inflater = LayoutInflater.from(getContext());
        inflater.inflate(R.layout.view_keyboard, this, true);


        //Danh sách phím
        int[] ids ={
                R.id.btnA, R.id.btnB, R.id.btnC, R.id.btnD, R.id.btnE, R.id.btnF,
                R.id.btnG, R.id.btnH, R.id.btnI, R.id.btnJ, R.id.btnK, R.id.btnL,
                R.id.btnM, R.id.btnN, R.id.btnO, R.id.btnP, R.id.btnQ, R.id.btnR,
                R.id.btnS, R.id.btnT, R.id.btnU, R.id.btnV, R.id.btnW, R.id.btnX, R.id.btnY, R.id.btnZ
        };

        for(int i =0; i < 26; i++){
            letterButtons[i] = findViewById(ids[i]);
            final char letter = (char) ('A' +i);

            letterButtons[i].setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View view){
                    if (listener != null){
                        listener.onLetter(letter);
                    }
                }
            });
        }

        Button btnEnter = findViewById(R.id.btnEnter);
        Button btnDelete =findViewById(R.id.btnDelete);

        btnEnter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onEnter();
                }
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (listener != null) {
                    listener.onDelete();
                }
            }
        });
    }
    public void setListener(Listener listener) {
        this.listener = listener;
    }
}
