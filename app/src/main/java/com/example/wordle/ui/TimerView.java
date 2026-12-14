package com.example.wordle.ui;

import android.content.Context;
import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatTextView;

/** Đồng hồ đếm ngược dạng mm:ss, dùng chung cho cả hai chế độ có giới hạn thời gian (Người 3). */
public class TimerView extends AppCompatTextView {

    public interface Listener {
        void onTimeUp();
    }

    public TimerView(Context context) {
        super(context);
    }

    public TimerView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /** Bắt đầu (hoặc bắt đầu lại) đếm ngược từ seconds giây; hết giờ thì gọi listener đúng một lần. */
    public void start(int seconds, Listener listener) {
        // TODO Người 3: dùng android.os.CountDownTimer, cập nhật chữ mỗi giây
    }

    /** Dừng đếm, không gọi listener. Gọi khi ván kết thúc hoặc Activity bị huỷ. */
    public void stop() {
        // TODO Người 3
    }
}
