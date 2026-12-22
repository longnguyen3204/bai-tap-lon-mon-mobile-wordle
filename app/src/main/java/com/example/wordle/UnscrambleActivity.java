package com.example.wordle;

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

import java.util.Arrays;
import java.util.Random;

/**
 * Màn hình Unscramble — nối LetterTilesView (khay + hàng trả lời) với UnscrambleGame (Người 1).
 * Luồng: chạm ô khay -> placeTile; Xoá -> removeLast; Xáo trộn -> shuffle; Kiểm tra -> submit.
 * Thắng/thua/hết giờ -> StatsStore + ResultDialog, giống GameActivity.
 */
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
        if (timed) timer.setVisibility(View.VISIBLE);

        bank.setListener(this::onTileClick);
        findViewById(R.id.btnDelete).setOnClickListener(v -> onDelete());
        findViewById(R.id.btnShuffle).setOnClickListener(v -> onShuffle());
        findViewById(R.id.btnSubmit).setOnClickListener(v -> onSubmit());
        findViewById(R.id.btnExit).setOnClickListener(v -> confirmExit());
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                confirmExit();
            }
        });

        startNewGame();
    }

    private void startNewGame() {
        game = new UnscrambleGame(repo.randomUnscrambleAnswer(), random);
        timeUp = false;
        render();
        if (timed) timer.start(Constants.UNSCRAMBLE_TIME_LIMIT, this::onTimeUp);
    }

    /** Vẽ lại khay, hàng trả lời và số lượt còn lại từ trạng thái của game. */
    private void render() {
        char[] tiles = game.getTiles();
        bank.setLetters(tiles);
        for (int i = 0; i < tiles.length; i++) {
            bank.setTileEnabled(i, !game.isTileUsed(i));
        }

        char[] row = new char[tiles.length];
        Arrays.fill(row, ' ');
        String input = game.getCurrentInput();
        input.getChars(0, input.length(), row, 0);
        slots.setLetters(row);

        tvTries.setText(getString(R.string.tries_left, Constants.UNSCRAMBLE_MAX_TRIES - game.getGuessCount()));
    }

    /** Ván đã xong (thắng, hết lượt hoặc hết giờ) thì bỏ qua mọi thao tác. */
    private boolean finished() {
        return game.isOver() || timeUp;
    }

    private void onTileClick(int index) {
        if (!finished() && game.placeTile(index)) render();
    }

    private void onDelete() {
        if (!finished() && game.removeLast() >= 0) render();
    }

    private void onShuffle() {
        if (finished()) return;
        game.shuffle();
        render();
    }

    private void onSubmit() {
        if (finished()) return;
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

    /** Đang chơi dở thì hỏi lại trước khi thoát; ván bỏ dở không tính vào thống kê. */
    private void confirmExit() {
        if (finished()) {
            finish();
            return;
        }
        new AlertDialog.Builder(this)
                .setTitle(R.string.exit_title)
                .setMessage(R.string.exit_message)
                .setPositiveButton(R.string.exit, (d, w) -> finish())
                .setNegativeButton(R.string.exit_stay, null)
                .show();
    }

    private void onTimeUp() {
        if (game.isOver()) return;
        timeUp = true;
        endGame(false);
    }

    private void endGame(boolean won) {
        timer.stop();
        if (won) stats.recordWin(); else stats.recordLoss();
        ResultDialog.show(this, modeKey, won, timeUp, game.getAnswer(), this::startNewGame);
    }

    @Override
    protected void onDestroy() {
        timer.stop();
        super.onDestroy();
    }
}
