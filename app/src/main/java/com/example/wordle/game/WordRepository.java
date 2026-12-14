package com.example.wordle.game;

import android.content.Context;

import com.example.wordle.Constants;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Nạp từ điển từ assets/ (Người 2). Class duy nhất trong game/ được import android.*. */
public class WordRepository {
    private final List<String> answers = new ArrayList<>();
    private final Random random = new Random();
    public WordRepository(Context context) {
        try (
                InputStream inputStream = context.getAssets().open(Constants.ANSWERS_FILE);

                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))
        ) {
            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim().toUpperCase();

                if (line.matches("[A-Z]{5}")) {
                    answers.add(line);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Không thể đọc file answers.txt", e);
        }

        if (answers.isEmpty()) {
            throw new IllegalStateException("Danh sách đáp án đang trống!");
        }
    }

    /** Một từ đáp án ngẫu nhiên, in hoa. */
    public String randomAnswer() {
        return answers.get(random.nextInt(answers.size()));
    }

    /**
     * Đáp án cho Unscramble: chỉ chọn từ mà các chữ của nó không ghép được từ nào khác trong danh sách
     * (ví dụ bỏ LEMON/MELON), nếu không người chơi xếp đúng từ kia vẫn bị tính sai.
     */
    public String randomUnscrambleAnswer() {
        return randomAnswer(); // TODO Người 2: loại các từ có từ đảo chữ trong danh sách
    }
}
