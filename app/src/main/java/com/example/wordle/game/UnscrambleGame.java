package com.example.wordle.game;

/**
 * Trạng thái một ván Unscramble (Người 2). Không import android.* để test bằng JUnit thuần.
 *
 * Luật: đáp án 5 chữ bị xáo thành một khay 5 ô (thứ tự xáo không được trùng đáp án). Người chơi
 * chạm ô trong khay để đặt chữ vào chỗ trống kế tiếp, nộp khi đủ 5 chữ. Tối đa 6 lượt; nộp sai
 * thì mất 1 lượt và mọi ô trở về khay.
 */
public class UnscrambleGame {

    private final String answer;

    /** @param random truyền vào để test cố định được thứ tự xáo. */
    public UnscrambleGame(String answer, java.util.Random random) {
        this.answer = answer;
        // TODO Người 2: xáo chữ, bảo đảm thứ tự xáo khác đáp án
    }

    public String getAnswer() {
        return answer;
    }

    /** Các chữ trong khay theo thứ tự đang hiển thị (luôn đủ 5 ô, kể cả ô đã dùng). */
    public char[] getTiles() {
        return answer.toCharArray(); // TODO Người 2
    }

    /** Ô thứ index trong khay đã được đặt lên hàng trả lời chưa. */
    public boolean isTileUsed(int index) {
        return false; // TODO Người 2
    }

    /** Đặt ô index vào chỗ trống kế tiếp. Trả false nếu ô đã dùng, hàng đã đủ chữ hoặc ván đã xong. */
    public boolean placeTile(int index) {
        return false; // TODO Người 2
    }

    /** Trả ô đặt sau cùng về khay. Trả về index của ô đó trong khay, -1 nếu hàng đang trống. */
    public int removeLast() {
        return -1; // TODO Người 2
    }

    /** Xáo lại thứ tự các ô CHƯA dùng; ô đã đặt giữ nguyên chỗ. Không tính lượt. */
    public void shuffle() {
        // TODO Người 2
    }

    /** Chuỗi đang ghép trên hàng trả lời. */
    public String getCurrentInput() {
        return ""; // TODO Người 2
    }

    public boolean isInputComplete() {
        return false; // TODO Người 2
    }

    /** Nộp hàng trả lời; luôn tính 1 lượt. Sai thì mọi ô về khay. Trả true nếu đúng đáp án. */
    public boolean submit() {
        return false; // TODO Người 2
    }

    /** Số lượt đã nộp. */
    public int getGuessCount() {
        return 0; // TODO Người 2
    }

    public boolean isOver() {
        return false; // TODO Người 2
    }

    public boolean isWon() {
        return false; // TODO Người 2
    }
}
