package com.example.wordle.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.example.wordle.R;
import com.example.wordle.data.Stats;
import com.example.wordle.data.StatsStore;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.Locale;

/** Dialog thắng/thua (Người 4). */
public final class ResultDialog {

    private static final int COLOR_WIN = Color.parseColor("#538D4E");
    private static final int COLOR_LOSS = Color.parseColor("#787C7E");

    private ResultDialog() {}

    /**
     * Hiện kết quả; khi thua phải hiện answer. Bấm Chơi lại thì gọi onPlayAgain.
     * modeKey: khoá thống kê của chế độ vừa chơi (StatsStore.modeKey). timeUp: thua vì hết giờ.
     */
    public static void show(Context context, String modeKey, boolean won, boolean timeUp,
                            String answer, Runnable onPlayAgain) {
        if (context == null) return;
        if (context instanceof Activity && ((Activity) context).isFinishing()) return;

        View view = LayoutInflater.from(context).inflate(R.layout.dialog_result, null);

        TextView tvTitle = view.findViewById(R.id.tvResultTitle);
        TextView tvSubtitle = view.findViewById(R.id.tvResultSubtitle);
        LinearLayout cardAnswer = view.findViewById(R.id.cardAnswer);
        TextView tvAnswer = view.findViewById(R.id.tvAnswer);

        TextView tvPlayed = view.findViewById(R.id.tvDialogPlayed);
        TextView tvWinRate = view.findViewById(R.id.tvDialogWinRate);
        TextView tvStreak = view.findViewById(R.id.tvDialogStreak);
        TextView tvMaxStreak = view.findViewById(R.id.tvDialogMaxStreak);

        Button btnClose = view.findViewById(R.id.btnClose);
        Button btnPlayAgain = view.findViewById(R.id.btnPlayAgain);

        if (won) {
            tvTitle.setText("Chiến thắng!");
            tvSubtitle.setText("Tuyệt vời, bạn đã đoán đúng từ.");
            cardAnswer.setBackgroundTintList(ColorStateList.valueOf(COLOR_WIN));
        } else {
            tvTitle.setText(timeUp ? "Hết giờ!" : "Hết lượt!");
            tvSubtitle.setText("Rất tiếc, hãy thử lại ở ván mới nhé.");
            cardAnswer.setBackgroundTintList(ColorStateList.valueOf(COLOR_LOSS));
        }

        String displayAnswer = answer == null ? "" : answer.toUpperCase(Locale.ROOT);
        tvAnswer.setText(displayAnswer);
        tvAnswer.setTextColor(Color.WHITE);

        Stats stats = new StatsStore(context, modeKey).load();
        tvPlayed.setText(String.valueOf(stats.played));
        tvWinRate.setText(stats.winRate() + "%");
        tvStreak.setText(String.valueOf(stats.currentStreak));
        tvMaxStreak.setText(String.valueOf(stats.maxStreak));

        AlertDialog dialog = new MaterialAlertDialogBuilder(context)
                .setView(view)
                .setCancelable(false)
                .create();

        btnClose.setOnClickListener(v -> {
            dialog.dismiss();
            // Ván đã kết thúc, ở lại màn game thì kẹt: đóng luôn để về Main Menu
            if (context instanceof Activity) ((Activity) context).finish();
        });
        btnPlayAgain.setOnClickListener(v -> {
            dialog.dismiss();
            if (onPlayAgain != null) {
                onPlayAgain.run();
            }
        });

        dialog.show();
    }
}
