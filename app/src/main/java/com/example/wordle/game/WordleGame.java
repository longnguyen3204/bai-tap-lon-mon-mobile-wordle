package com.example.wordle.game;

/** Trạng thái một ván chơi (Người 2). Không import android.* để test bằng JUnit thuần. */
public class WordleGame {

    private final String answer;

    public WordleGame(String answer) {
        this.answer = answer;
    }

    public String getAnswer() {
        return answer;
    }

    /** Thêm một chữ vào lượt đang nhập. Bỏ qua nếu đã đủ chữ hoặc ván đã kết thúc. */
    public void addLetter(char letter) {
        // TODO Người 2
    }

    /** Xoá chữ cuối của lượt đang nhập. */
    public void deleteLetter() {
        // TODO Người 2
    }

    /** Chuỗi đang nhập của lượt hiện tại. */
    public String getCurrentInput() {
        return ""; // TODO Người 2
    }

    /** Số lượt đã nộp (cũng là chỉ số hàng đang nhập). */
    public int getGuessCount() {
        return 0; // TODO Người 2
    }

    public boolean isInputComplete() {
        return false; // TODO Người 2
    }

    /** Nộp lượt đang nhập. Chỉ gọi khi isInputComplete() và từ đã được kiểm tra hợp lệ. */
    public GuessResult submitGuess() {
        return null; // TODO Người 2
    }

    public boolean isOver() {
        return false; // TODO Người 2
    }

    public boolean isWon() {
        return false; // TODO Người 2
    }

    /** Trạng thái tốt nhất của một chữ qua các lượt đã đoán, dùng tô màu bàn phím. */
    public LetterState getKeyState(char letter) {
        return LetterState.EMPTY; // TODO Người 2
    }
}
