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
    private final List<String> UnscrambleAnswers = new ArrayList<>();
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

        if (UnscrambleAnswers.isEmpty()) {
            throw new IllegalStateException("Danh sách đáp án đang trống!");
        }
        try (
                InputStream inputStream = context.getAssets().open(Constants.UNSCRAMBLE_ANSWERS_FILE);

                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))
        ) {
            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim().toUpperCase();

                if (line.matches("[A-Z]{5}")) {
                    UnscrambleAnswers.add(line);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Không thể đọc file UnscrambleAnswers.txt", e);
        }

        if (UnscrambleAnswers.isEmpty()) {
            throw new IllegalStateException("Danh sách đáp án đang trống!");
        }

    }

    /** Một từ đáp án ngẫu nhiên, in hoa. */
    public String randomAnswer() {
        return answers.get(random.nextInt(answers.size()));
    }

    public String randomUnscrambleAnswer() {
        return UnscrambleAnswers.get(random.nextInt(UnscrambleAnswers.size()));
    }
}
