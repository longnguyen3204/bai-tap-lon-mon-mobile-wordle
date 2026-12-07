package com.example.wordle.game;

/** Chấm màu theo luật Wordle (Người 2). */
public final class Scorer {

    private Scorer() {}

    /** Trả về trạng thái từng chữ của guess so với answer. Cả hai đều in hoa, dài WORD_LENGTH. */
    public static LetterState[] score(String guess, String answer) {
        // TODO Người 2: thuật toán 2 lượt, xử lý chữ lặp
        guess = guess.toUpperCase();
        answer = answer.toUpperCase();
        int len = guess.length();

        LetterState[] states = new LetterState[guess.length()];
        java.util.Arrays.fill(states, LetterState.ABSENT);

        boolean[] used = new boolean[len];
        java.util.Arrays.fill(used, false);

        for(int i = 0 ; i < len ; i++){
            if(guess.charAt(i) == answer.charAt(i)){
                states[i] = LetterState.CORRECT;
                used[i] = true;
            }
        }

        for(int i = 0 ; i < len ; i++){
            if(states[i] == LetterState.CORRECT)
                continue;
            for (int j = 0 ; j < len ; j++){
                if(!used[j] && guess.charAt(i) == answer.charAt(j)){
                    states[i] = LetterState.PRESENT;
                    used[j]=true;
                    break;
                }
            }
        }

        return states;
    }
}
