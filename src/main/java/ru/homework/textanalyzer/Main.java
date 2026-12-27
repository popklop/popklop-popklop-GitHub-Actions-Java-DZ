package ru.homework.textanalyzer;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java -jar text-analyzer-1.0.0.jar <text>");
            return;
        }

        String text = String.join(" ", args);
        TextStatistics statistics = TextAnalyzer.analyze(text);

        System.out.println("Characters: " + statistics.characters());
        System.out.println("Words: " + statistics.words());
        System.out.println("Lines: " + statistics.lines());
    }
}
