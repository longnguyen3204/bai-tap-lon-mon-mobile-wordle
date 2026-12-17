package com.example.wordle.game;

/**
 * Trạng thái một ván Unscramble (Người 2). Không import android.* để test bằng JUnit thuần.
 *
 * Luật: đáp án 5 chữ bị xáo thành một khay 5 ô (thứ tự xáo không được trùng đáp án). Người chơi
 * chạm ô trong khay để đặt chữ vào chỗ trống kế tiếp, nộp khi đủ 5 chữ. Tối đa 6 lượt; nộp sai
 * thì mất 1 lượt và mọi ô trở về khay.
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class UnscrambleGame {

    private final String answer;
    private final Random random;

    private char[] tiles;
    private boolean[] used;
    private final List<Integer> placedTiles = new ArrayList<>();

    private static final int WORD_LENGTH = 5;
    private static final int MAX_GUESSES = 6;

    private int guessCount = 0;
    private boolean won = false;
    private boolean over = false;

    /** @param random truyền vào để test cố định được thứ tự xáo. */
    public UnscrambleGame(String answer, java.util.Random random) {
        this.answer = answer;
        this.random = random;

        tiles = this.answer.toCharArray();
        used = new boolean[WORD_LENGTH];

        shuffle();
        // TODO Người 2: xáo chữ, bảo đảm thứ tự xáo khác đáp án
    }

    public String getAnswer() {
        return answer;
    }

    /** Các chữ trong khay theo thứ tự đang hiển thị (luôn đủ 5 ô, kể cả ô đã dùng). */
    public char[] getTiles() {
        return tiles.clone(); // TODO Người 2
    }

    /** Ô thứ index trong khay đã được đặt lên hàng trả lời chưa. */
    public boolean isTileUsed(int index) {
        return used[index]; // TODO Người 2
    }

    /** Đặt ô index vào chỗ trống kế tiếp. Trả false nếu ô đã dùng, hàng đã đủ chữ hoặc ván đã xong. */
    public boolean placeTile(int index) {
        if (over || index < 0 || index >= WORD_LENGTH) {
            return false;
        }

        if (used[index] || placedTiles.size() >= WORD_LENGTH) {
            return false;
        }

        used[index] = true;
        placedTiles.add(index);

        return true; // TODO Người 2
    }

    /** Trả ô đặt sau cùng về khay. Trả về index của ô đó trong khay, -1 nếu hàng đang trống. */
    public int removeLast() {
        if (placedTiles.isEmpty()) {
            return -1;
        }

        int index = placedTiles.remove(placedTiles.size() - 1);

        used[index] = false;

        return index; // TODO Người 2
    }

    /** Xáo lại thứ tự các ô CHƯA dùng; ô đã đặt giữ nguyên chỗ. Không tính lượt. */
    public void shuffle() {
        if (over)
            return;

        List<Integer> availableIndexes = new ArrayList<>();
        List<Character> availableLetters = new ArrayList<>();

        for (int i = 0; i < WORD_LENGTH; i++) {
            if (!used[i]) {
                availableIndexes.add(i);
                availableLetters.add(tiles[i]);
            }
        }

        Collections.shuffle(availableLetters, random);

        for (int i = 0; i < availableIndexes.size(); i++) {
            int index = availableIndexes.get(i);
            tiles[index] = availableLetters.get(i);
        }

        if (placedTiles.isEmpty() && new String(tiles).equals(answer)) {

            int first = -1;
            int second = -1;

            for (int i = 0; i < WORD_LENGTH; i++) {
                if (tiles[i] != tiles[0]) {
                    first = 0;
                    second = i;
                    break;
                }
            }

            if (first != -1) {
                char temp = tiles[first];
                tiles[first] = tiles[second];
                tiles[second] = temp;
            }
        }
        // TODO Người 2
    }

    /** Chuỗi đang ghép trên hàng trả lời. */
    public String getCurrentInput() {
        StringBuilder result = new StringBuilder();

        for (int index : placedTiles) {
            result.append(tiles[index]);
        }

        return result.toString(); // TODO Người 2
    }

    public boolean isInputComplete() {
        return placedTiles.size() == WORD_LENGTH; // TODO Người 2
    }

    /** Nộp hàng trả lời; luôn tính 1 lượt. Sai thì mọi ô về khay. Trả true nếu đúng đáp án. */
    public boolean submit() {
        if (over || !isInputComplete()) {
            return false;
        }

        guessCount++;

        if (getCurrentInput().equals(answer)) {
            won = true;
            over = true;
            return true;
        }

        // Trả tất cả ô về khay nếu trả lời sai
        for (int index : placedTiles) {
            used[index] = false;
        }

        placedTiles.clear();

        // Đã hết 6 lượt
        if (guessCount >= MAX_GUESSES) {
            over = true;
        }

        return false; // TODO Người 2
    }

    /** Số lượt đã nộp. */
    public int getGuessCount() {
        return guessCount; // TODO Người 2
    }

    public boolean isOver() {
        return over; // TODO Người 2
    }

    public boolean isWon() {
        return won; // TODO Người 2
    }
}
