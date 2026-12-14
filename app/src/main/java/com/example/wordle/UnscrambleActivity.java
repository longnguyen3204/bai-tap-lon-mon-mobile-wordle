package com.example.wordle;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.wordle.data.StatsStore;
import com.example.wordle.game.UnscrambleGame;
import com.example.wordle.game.WordRepository;

/**
 * Màn hình Unscramble — nối LetterTilesView (khay + hàng trả lời) với UnscrambleGame (Người 1).
 * Luồng: chạm ô khay -> placeTile; Xoá -> removeLast; Xáo trộn -> shuffle; Kiểm tra -> submit.
 * Thắng/thua/hết giờ -> StatsStore + ResultDialog, giống GameActivity.
 */
public class UnscrambleActivity extends AppCompatActivity {

    private WordRepository repo;
    private StatsStore stats;
    private UnscrambleGame game;
    private boolean timed;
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
        // TODO Người 1: gắn listener cho R.id.bank, R.id.btnDelete, R.id.btnShuffle, R.id.btnSubmit;
        //  nếu timed thì hiện R.id.timer và start(UNSCRAMBLE_TIME_LIMIT)
        startNewGame();
    }

    private void startNewGame() {
        game = new UnscrambleGame(repo.randomUnscrambleAnswer(), new java.util.Random());
        // TODO Người 1: vẽ lại khay, hàng trả lời, số lượt còn lại; khởi động lại đồng hồ nếu timed
    }
}
