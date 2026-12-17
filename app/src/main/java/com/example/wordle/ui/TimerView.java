package com.example.wordle.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.os.CountDownTimer;
import androidx.appcompat.widget.AppCompatTextView;

import java.util.Locale;
/** Đồng hồ đếm ngược dạng mm:ss, dùng chung cho cả hai chế độ có giới hạn thời gian (Người 3). */
public class TimerView extends AppCompatTextView {

    public interface Listener {
        void onTimeUp();
    }

    private CountDownTimer timer;

    public TimerView(Context context) {
        super(context);
    }

    public TimerView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /** Bắt đầu (hoặc bắt đầu lại) đếm ngược từ seconds giây; hết giờ thì gọi listener đúng một lần. */
    public void start(int seconds, Listener listener) {
        // dùng android.os.CountDownTimer, cập nhật chữ mỗi giây
        stop();
        showTime(seconds);

        timer = new CountDownTimer(seconds * 1000L, 1000) {

            @Override
            public void onFinish() {
                showTime(0);
                timer = null;

                if(listener != null){
                    listener.onTimeUp();
                }
            }

            @Override
            public void onTick(long millisUntilFinished) {
                int remaining = (int) ((millisUntilFinished +999) / 1000);
                showTime(remaining);
            }
        };
        timer.start();
    }
    // Hiển thị thời gian phút:giây
    private void showTime(int seconds){
        int minutes =  seconds / 60;
        int remaining = seconds % 60;

        String time = String.format(
                Locale.US, "%02d:%02d", minutes, remaining
        );
        setText(time);
    }

    /** Dừng đếm, không gọi listener. Gọi khi ván kết thúc hoặc Activity bị huỷ. */
    public void stop() {
        if (timer != null){
            timer.cancel();
            timer = null;
        }
    }
}
