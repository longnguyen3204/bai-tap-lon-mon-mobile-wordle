package com.example.wordle.game;

/** Trạng thái một ván chơi (Người 2). Không import android.* để test bằng JUnit thuần. */
public class WordleGame {

    private final String answer;
    private final StringBuilder currentInput = new StringBuilder();
    private int guessCount = 0;
    private static final int MAX_GUESSES = 6;
    private boolean won = false;
    private boolean over = false;

    public WordleGame(String answer) {
        if (answer == null || !answer.matches("[A-Za-z]{5}")) {
            throw new IllegalArgumentException("Đáp án phải có 5 chữ cái!");
        }
        this.answer = answer.toUpperCase();
    }

    public String getAnswer() {
        return answer;
    }

    /** Thêm một chữ vào lượt đang nhập. Bỏ qua nếu đã đủ chữ hoặc ván đã kết thúc. */
    public void addLetter(char letter) {
        if (over)
            return;
        letter = Character.toUpperCase(letter);
        if (letter < 'A' || letter > 'Z') {
            return;
        }
        if (currentInput.length() < 5)
            currentInput.append(letter);
    }

    /** Xoá chữ cuối của lượt đang nhập. */
    public void deleteLetter() {
        if (currentInput.length() > 0)
            currentInput.deleteCharAt(currentInput.length() - 1);
    }

    /** Chuỗi đang nhập của lượt hiện tại. */
    public String getCurrentInput() {
        return currentInput.toString();
    }

    /** Số lượt đã nộp (cũng là chỉ số hàng đang nhập). */
    public int getGuessCount() {
        return guessCount;
    }

    public boolean isInputComplete() {
        return currentInput.length() == 5;
    }

    /** Nộp lượt đang nhập. Chỉ gọi khi isInputComplete() và từ đã được kiểm tra hợp lệ. */
    public GuessResult submitGuess() {
        if (over) {
            throw new IllegalStateException("Ván chơi đã kết thúc!");
        }

        if (!isInputComplete()) {
            throw new IllegalStateException("Bạn chưa nhập đủ 5 chữ!");
        }
        String guess = currentInput.toString();

        LetterState[] states = Scorer.score(guess, answer);

        GuessResult result = new GuessResult(guess, states);

        guessCount++;

        if (result.isWin()) {
            won = true;
            over = true;
        }

        else if (guessCount >= MAX_GUESSES) {
            over = true;
        }

        currentInput.setLength(0);

        return result;
    }


    public boolean isOver() {
        return over;
    }

    public boolean isWon() {
        return won;
    }
}
