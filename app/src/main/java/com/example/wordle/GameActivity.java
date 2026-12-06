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
import com.example.wordle.game.GuessResult;
import com.example.wordle.game.LetterState;
import com.example.wordle.game.WordRepository;
import com.example.wordle.game.WordleGame;
import com.example.wordle.ui.BoardView;
import com.example.wordle.ui.KeyboardView;
import com.example.wordle.ui.ResultDialog;

import java.util.ArrayList;
import java.util.List;

/** Màn hình chơi — nối KeyboardView → WordleGame → BoardView (Người 1). */
public class GameActivity extends AppCompatActivity implements KeyboardView.Listener {

    private static final String TAG = "GameActivity";

    private WordRepository repo;
    private StatsStore stats;
    private WordleGame game;
    private BoardView board;
    private KeyboardView keyboard;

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
        keyboard = findViewById(R.id.keyboard);
        keyboard.setListener(this);
        repo = new WordRepository(this);
        stats = new StatsStore(this);

        startNewGame();
    }

    private void startNewGame() {
        game = new FakeWordleGame(repo.randomAnswer()); // N4: đổi thành new WordleGame(...)
        board.reset();
        keyboard.reset();
        Log.d(TAG, "Ván mới, đáp án: " + game.getAnswer());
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
        GuessResult result = game.submitGuess();
        board.showResult(row, result);
        String guess = result.getGuess();
        LetterState[] states = result.getStates();
        for (int i = 0; i < guess.length(); i++) {
            keyboard.setKeyState(guess.charAt(i), states[i]); // KeyboardView tự giữ màu chỉ tốt lên
        }
        Log.d(TAG, "Lượt " + (row + 1) + ": " + guess + (result.isWin() ? " — đúng" : " — sai"));

        if (game.isOver()) {
            boolean won = game.isWon();
            if (won) stats.recordWin(); else stats.recordLoss();
            Log.d(TAG, (won ? "Thắng" : "Thua") + ", đáp án: " + game.getAnswer());
            ResultDialog.show(this, won, game.getAnswer(), this::startNewGame);
        }
    }

    /** Bàn phím máy tính / bàn phím thật cũng gõ được (dùng để thử trên emulator). */
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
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
        return super.onKeyDown(keyCode, event);
    }

    /**
     * shortcut: bộ não giả để chạy thử luồng khi WordleGame thật chưa có; chấm thô (trúng cả từ
     * hoặc cả hàng xám). Ngày 4 xoá class này, dùng WordleGame của Người 2.
     */
    private static class FakeWordleGame extends WordleGame {

        private final StringBuilder input = new StringBuilder();
        private final List<GuessResult> guesses = new ArrayList<>();

        FakeWordleGame(String answer) {
            super(answer);
        }

        @Override
        public void addLetter(char letter) {
            if (!isOver() && input.length() < Constants.WORD_LENGTH) input.append(letter);
        }

        @Override
        public void deleteLetter() {
            if (input.length() > 0) input.deleteCharAt(input.length() - 1);
        }

        @Override
        public String getCurrentInput() {
            return input.toString();
        }

        @Override
        public int getGuessCount() {
            return guesses.size();
        }

        @Override
        public boolean isInputComplete() {
            return input.length() == Constants.WORD_LENGTH;
        }

        @Override
        public GuessResult submitGuess() {
            String guess = input.toString();
            LetterState state = guess.equals(getAnswer()) ? LetterState.CORRECT : LetterState.ABSENT;
            LetterState[] states = new LetterState[guess.length()];
            java.util.Arrays.fill(states, state);
            GuessResult result = new GuessResult(guess, states);
            guesses.add(result);
            input.setLength(0);
            return result;
        }

        @Override
        public boolean isWon() {
            return !guesses.isEmpty() && guesses.get(guesses.size() - 1).isWin();
        }

        @Override
        public boolean isOver() {
            return isWon() || guesses.size() >= Constants.MAX_GUESSES;
        }
    }
}
