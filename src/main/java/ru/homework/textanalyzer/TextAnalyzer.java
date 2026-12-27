package ru.homework.textanalyzer;

import java.util.Objects;

public final class TextAnalyzer {
    private TextAnalyzer() {
    }

    public static TextStatistics analyze(String text) {
        Objects.requireNonNull(text, "text");

        int words = text.isBlank() ? 0 : text.trim().split("\\s+").length;
        long lines = text.lines().count();

        return new TextStatistics(text.length(), words, lines);
    }
}
