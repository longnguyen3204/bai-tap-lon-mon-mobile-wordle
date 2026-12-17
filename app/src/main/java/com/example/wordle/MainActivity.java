package com.example.wordle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        View main = findViewById(R.id.main);
        int padding = main.getPaddingLeft();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left + padding, systemBars.top + padding, systemBars.right + padding, systemBars.bottom + padding);
            return insets;
        });

        //Khai báo ánh xạ các nút
        Button btnUnscramble = findViewById(R.id.btnUnscramble);
        Button btnNewGame = findViewById(R.id.btnNewGame);
        Button btnGuide = findViewById(R.id.btnGuide);
        Button btnStatistics = findViewById(R.id.btnStatistics);
        SwitchCompat switchTimed = findViewById(R.id.switchTimed);

        btnNewGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, GameActivity.class);
                intent.putExtra(Constants.EXTRA_TIMED, switchTimed.isChecked());

                startActivity(intent);
            }
        });

        btnUnscramble.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(
                        MainActivity.this, UnscrambleActivity.class
                );
                intent.putExtra(Constants.EXTRA_TIMED, switchTimed.isChecked());

                startActivity(intent);
            }
        });
        btnGuide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder dialog =  new AlertDialog.Builder(MainActivity.this);

                dialog.setTitle(R.string.guide_title);
                dialog.setMessage(R.string.guide_message);
                dialog.setPositiveButton(R.string.close, null);

                dialog.show();
            }
        });

        btnStatistics.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, StatsActivity.class);
                startActivity(intent);
            }
        });
    }
}