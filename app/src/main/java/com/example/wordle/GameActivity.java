package com.example.wordle;

import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.wordle.data.StatsStore;
import com.example.wordle.game.WordRepository;
import com.example.wordle.game.WordleGame;
import com.example.wordle.ui.BoardView;
import com.example.wordle.ui.KeyboardView;
import com.example.wordle.ui.ResultDialog;

/** Màn hình chơi — nối KeyboardView → WordleGame → BoardView (Người 1). */
public class GameActivity extends AppCompatActivity implements KeyboardView.Listener {

    private static final String TAG = "GameActivity";

    private WordRepository repo;
    private StatsStore stats;
    private WordleGame game;
    private BoardView board;
    private boolean timed;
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

        board = findViewById(R.id.board);
        KeyboardView keyboard = findViewById(R.id.keyboard);
        keyboard.setListener(this);
        repo = new WordRepository(this);
        timed = getIntent().getBooleanExtra(Constants.EXTRA_TIMED, false);
        modeKey = StatsStore.modeKey(Constants.MODE_WORDLE, timed);
        stats = new StatsStore(this, modeKey);
        // TODO Người 1: nếu timed thì hiện R.id.timer và start(WORDLE_TIME_LIMIT); hết giờ = thua

        startNewGame();
    }

    private void startNewGame() {
        game = new WordleGame(repo.randomAnswer());
        board.reset();
    }

    @Override
    public void onLetter(char letter) {
        int before = game.getCurrentInput().length();
        game.addLetter(letter);
        if (game.getCurrentInput().length() > before) {
            board.setLetter(game.getGuessCount(), before, letter);
            Log.d(TAG, "Nhập: " + game.getCurrentInput());
        }
    }

    @Override
    public void onDelete() {
        int before = game.getCurrentInput().length();
        game.deleteLetter();
        if (game.getCurrentInput().length() < before) {
            board.setLetter(game.getGuessCount(), before - 1, ' ');
            Log.d(TAG, "Xoá: " + game.getCurrentInput());
        }
    }

    @Override
    public void onEnter() {
        if (game.isOver()) return;
        if (!game.isInputComplete()) {
            Toast.makeText(this, R.string.not_enough_letters, Toast.LENGTH_SHORT).show();
            return;
        }

        int row = game.getGuessCount();
        String guess = game.getCurrentInput();
        board.showResult(row, game.submitGuess());
        Log.d(TAG, "Lượt " + (row + 1) + ": " + guess + (game.isWon() ? " — đúng" : " — sai"));

        if (game.isOver()) {
            boolean won = game.isWon();
            if (won) stats.recordWin(); else stats.recordLoss();
            Log.d(TAG, (won ? "Thắng" : "Thua") + ", đáp án: " + game.getAnswer());
            ResultDialog.show(this, modeKey, won, false, game.getAnswer(), this::startNewGame);
        }
    }

    /**
     * Bàn phím máy tính / bàn phím thật cũng gõ được. Bắt ở dispatchKeyEvent (trước khi tới view đang
     * focus) vì nếu không, phím Enter sẽ "bấm" nút bàn phím ảo đang focus thay vì nộp lượt.
     */
    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (event.getAction() == KeyEvent.ACTION_DOWN) {
            int keyCode = event.getKeyCode();
            if (keyCode >= KeyEvent.KEYCODE_A && keyCode <= KeyEvent.KEYCODE_Z) {
                onLetter((char) ('A' + keyCode - KeyEvent.KEYCODE_A));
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
