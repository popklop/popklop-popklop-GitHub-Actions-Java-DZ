package ru.homework.textanalyzer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TextAnalyzerTest {
    @Test
    void countsWordsCharactersAndLines() {
        TextStatistics result = TextAnalyzer.analyze("Hello world\nJava is ready");

        assertEquals(25, result.characters());
        assertEquals(5, result.words());
        assertEquals(2, result.lines());
    }

    @Test
    void returnsZeroCountsForEmptyText() {
        TextStatistics result = TextAnalyzer.analyze("");

        assertEquals(0, result.characters());
        assertEquals(0, result.words());
        assertEquals(0, result.lines());
    }

    @Test
    void ignoresExtraWhitespaceWhenCountingWords() {
        TextStatistics result = TextAnalyzer.analyze("  one   two\tthree  ");

        assertEquals(3, result.words());
        assertEquals(1, result.lines());
    }

    @Test
    void handlesSeveralLineSeparators() {
        TextStatistics result = TextAnalyzer.analyze("first\r\nsecond\nthird");

        assertEquals(3, result.lines());
        assertEquals(3, result.words());
    }

    @Test
    void rejectsNullText() {
        assertThrows(NullPointerException.class, () -> TextAnalyzer.analyze(null));
    }
}
