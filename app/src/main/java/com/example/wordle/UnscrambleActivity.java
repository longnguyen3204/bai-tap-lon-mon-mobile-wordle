package com.example.wordle;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.wordle.data.StatsStore;
import com.example.wordle.game.UnscrambleGame;
import com.example.wordle.game.WordRepository;
import com.example.wordle.ui.LetterTilesView;
import com.example.wordle.ui.ResultDialog;
import com.example.wordle.ui.TimerView;

import java.util.Random;

public class UnscrambleActivity extends AppCompatActivity {

    private final Random random = new Random();
    private WordRepository repo;
    private StatsStore stats;
    private UnscrambleGame game;
    private LetterTilesView slots;
    private LetterTilesView bank;
    private TextView tvTries;
    private TimerView timer;
    private boolean timed;
    private boolean timeUp;
    private String modeKey;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_unscramble);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        repo = new WordRepository(this);
        timed = getIntent().getBooleanExtra(Constants.EXTRA_TIMED, false);
        modeKey = StatsStore.modeKey(Constants.MODE_UNSCRAMBLE, timed);
        stats = new StatsStore(this, modeKey);

        slots = findViewById(R.id.slots);
        bank = findViewById(R.id.bank);
        tvTries = findViewById(R.id.tvTries);
        timer = findViewById(R.id.timer);
        if (timed) {
            timer.setVisibility(View.VISIBLE);
        }

        bank.setListener(new LetterTilesView.Listener() {
            @Override
            public void onTileClick(int index) {
                UnscrambleActivity.this.onTileClick(index);
            }
        });
        findViewById(R.id.btnDelete).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onDelete();
            }
        });
        findViewById(R.id.btnShuffle).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onShuffle();
            }
        });
        findViewById(R.id.btnSubmit).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onSubmit();
            }
        });
        findViewById(R.id.btnExit).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmExit();
            }
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                confirmExit();
            }
        });

        startNewGame();
    }

    private void render() {
        char[] tiles = game.getTiles();
        bank.setLetters(tiles);
        for (int i = 0; i < tiles.length; i++) {
            boolean used = game.isTileUsed(i);
            bank.setTileEnabled(i, !used);
        }

        // Hàng trả lời: các ô đã chọn lấy chữ từ input, các ô còn lại để trống
        String input = game.getCurrentInput();
        char[] row = new char[tiles.length];
        for (int i = 0; i < row.length; i++) {
            if (i < input.length()) {
                row[i] = input.charAt(i);
            } else {
                row[i] = ' ';
            }
        }
        slots.setLetters(row);

        int triesLeft = Constants.UNSCRAMBLE_MAX_TRIES - game.getGuessCount();
        tvTries.setText(getString(R.string.tries_left, triesLeft));
    }

    private void startNewGame() {
        game = new UnscrambleGame(repo.randomUnscrambleAnswer(), random);
        timeUp = false;
        render();
        if (timed) {
            timer.start(Constants.UNSCRAMBLE_TIME_LIMIT, new TimerView.Listener() {
                @Override
                public void onTimeUp() {
                    UnscrambleActivity.this.onTimeUp();
                }
            });
        }
    }

    private boolean finished() {
        return game.isOver() || timeUp;
    }

    private void onTileClick(int index) {
        if (finished()) {
            return;
        }
        boolean placed = game.placeTile(index);
        if (placed) {
            render();
        }
    }

    private void onDelete() {
        if (finished()) {
            return;
        }
        int removed = game.removeLast();
        if (removed >= 0) {
            render();
        }
    }

    private void onShuffle() {
        if (finished()) {
            return;
        }
        game.shuffle();
        render();
    }

    private void onSubmit() {
        if (finished()) {
            return;
        }
        if (!game.isInputComplete()) {
            Toast.makeText(this, R.string.not_enough_letters, Toast.LENGTH_SHORT).show();
            return;
        }
        boolean correct = game.submit();
        render();
        if (game.isOver()) {
            endGame(game.isWon());
        } else if (!correct) {
            Toast.makeText(this, R.string.wrong_answer, Toast.LENGTH_SHORT).show();
        }
    }

    private void confirmExit() {
        if (finished()) {
            finish();
            return;
        }
        new AlertDialog.Builder(this)
                .setTitle(R.string.exit_title)
                .setMessage(R.string.exit_message)
                .setPositiveButton(R.string.exit, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                })
                .setNegativeButton(R.string.exit_stay, null)
                .show();
    }

    private void onTimeUp() {
        if (game.isOver()) {
            return;
        }
        timeUp = true;
        endGame(false);
    }

    private void endGame(boolean won) {
        timer.stop();
        if (won) {
            stats.recordWin();
        } else {
            stats.recordLoss();
        }
        ResultDialog.show(this, modeKey, won, timeUp, game.getAnswer(), new Runnable() {
            @Override
            public void run() {
                startNewGame();
            }
        });
    }

    @Override
    protected void onDestroy() {
        timer.stop();
        super.onDestroy();
    }
}
