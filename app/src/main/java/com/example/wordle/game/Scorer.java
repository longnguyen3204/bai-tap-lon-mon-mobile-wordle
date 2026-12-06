package com.example.wordle.game;

/** Chấm màu theo luật Wordle (Người 2). */
public final class Scorer {

    private Scorer() {}

    /** Trả về trạng thái từng chữ của guess so với answer. Cả hai đều in hoa, dài WORD_LENGTH. */
    public static LetterState[] score(String guess, String answer) {
        // TODO Người 2: thuật toán 2 lượt, xử lý chữ lặp
        LetterState[] states = new LetterState[guess.length()];
        java.util.Arrays.fill(states, LetterState.ABSENT);
        return states;
    }
}
