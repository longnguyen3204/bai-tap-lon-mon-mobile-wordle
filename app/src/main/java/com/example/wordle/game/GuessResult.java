package com.example.wordle.game;

/** Kết quả một lượt đoán: từ đã đoán + trạng thái của từng chữ. */
public class GuessResult {

    private final String guess;
    private final LetterState[] states;

    public GuessResult(String guess, LetterState[] states) {
        this.guess = guess;
        this.states = states;
    }

    public String getGuess() {
        return guess;
    }

    public LetterState[] getStates() {
        return states;
    }

    public boolean isWin() {
        for (LetterState s : states) {
            if (s != LetterState.CORRECT) return false;
        }
        return true;
    }
}
