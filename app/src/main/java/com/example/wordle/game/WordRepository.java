package com.example.wordle.game;

import android.content.Context;

/** Nạp từ điển từ assets/ (Người 2). Class duy nhất trong game/ được import android.*. */
public class WordRepository {

    public WordRepository(Context context) {
        // TODO Người 2: đọc Constants.ANSWERS_FILE và Constants.ALLOWED_FILE vào HashSet
    }

    /** Một từ đáp án ngẫu nhiên, in hoa. */
    public String randomAnswer() {
        return "APPLE"; // TODO Người 2
    }

    /** Từ có trong từ điển không (không phân biệt hoa thường). */
    public boolean isValidWord(String word) {
        return true; // TODO Người 2
    }
}
