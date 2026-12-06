package com.example.wordle.game;

/** Trạng thái một ô chữ / một phím. Thứ tự khai báo = từ tệ đến tốt (dùng để "màu phím chỉ tốt lên"). */
public enum LetterState {
    EMPTY,
    ABSENT,
    PRESENT,
    CORRECT
}
