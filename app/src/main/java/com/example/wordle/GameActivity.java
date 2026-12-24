package com.example.wordle;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.wordle.data.StatsStore;
import com.example.wordle.game.LetterState;
import com.example.wordle.game.WordRepository;
import com.example.wordle.game.WordleGame;
import com.example.wordle.ui.BoardView;
import com.example.wordle.ui.KeyboardView;
import com.example.wordle.ui.ResultDialog;
import com.example.wordle.ui.TimerView;

public class GameActivity extends AppCompatActivity implements KeyboardView.Listener {

    private WordRepository repo;
    private StatsStore stats;
    private WordleGame game;
    private BoardView board;
    private TimerView timer;
    private boolean timed;
    private boolean timeUp;
    private String modeKey;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_game);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        repo = new WordRepository(this);
        timed = getIntent().getBooleanExtra(Constants.EXTRA_TIMED, false);
        modeKey = StatsStore.modeKey(Constants.MODE_WORDLE, timed);
        stats = new StatsStore(this, modeKey);

        board = findViewById(R.id.board);
        KeyboardView keyboard = findViewById(R.id.keyboard);
        timer = findViewById(R.id.timer);
        if (timed) {
            timer.setVisibility(View.VISIBLE);
        }

        keyboard.setListener(this);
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

    private void startNewGame() {
        game = new WordleGame(repo.randomAnswer());
        board.reset();
        timeUp = false;
        if (timed) {
            timer.start(Constants.WORDLE_TIME_LIMIT, new TimerView.Listener() {
                @Override
                public void onTimeUp() {
                    GameActivity.this.onTimeUp();
                }
            });
        }
    }

    private boolean finished() {
        return game.isOver() || timeUp;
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

    @Override
    public void onLetter(char letter) {
        if (finished()) {
            return;
        }
        int before = game.getCurrentInput().length();
        game.addLetter(letter);
        int after = game.getCurrentInput().length();
        if (after > before) {
            board.setLetter(game.getGuessCount(), before, letter);
        }
    }

    @Override
    public void onDelete() {
        if (finished()) {
            return;
        }
        int before = game.getCurrentInput().length();
        game.deleteLetter();
        int after = game.getCurrentInput().length();
        if (after < before) {
            board.setLetter(game.getGuessCount(), before - 1, ' ');
        }
    }

    @Override
    public void onEnter() {
        if (finished()) {
            return;
        }
        if (!game.isInputComplete()) {
            Toast.makeText(this, R.string.not_enough_letters, Toast.LENGTH_SHORT).show();
            return;
        }

        int row = game.getGuessCount();
        LetterState[] result = game.submitGuess();
        board.showResult(row, result);

        if (game.isOver()) {
            endGame(game.isWon());
        }
    }

    /**
     * Bàn phím máy tính / bàn phím thật cũng gõ được. Bắt ở dispatchKeyEvent vì nếu không, phím Enter sẽ "bấm" nút bàn phím ảo đang focus thay vì nộp lượt.
     */
    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (event.getAction() == KeyEvent.ACTION_DOWN) {
            int keyCode = event.getKeyCode();
            if (keyCode >= KeyEvent.KEYCODE_A && keyCode <= KeyEvent.KEYCODE_Z) {
                char letter = (char) ('A' + (keyCode - KeyEvent.KEYCODE_A));
                onLetter(letter);
                return true;
            }
            if (keyCode == KeyEvent.KEYCODE_ENTER) {
                onEnter();
                return true;
            }
            if (keyCode == KeyEvent.KEYCODE_DEL) {
                onDelete();
                return true;
            }
        }
        return super.dispatchKeyEvent(event);
    }
}
