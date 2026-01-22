package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Question implements Gradable {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");

    private String text;
    private String author;
    private LocalDateTime date;
    private int difficulty;
    private double maxPoints;

    public Question(String text, String author, LocalDateTime date, int difficulty, double maxPoints) {
        this.text = text;
        this.author = author;
        this.date = date;
        this.difficulty = difficulty;
        this.maxPoints = maxPoints;
    }

    public String getText() {
        return text;
    }

    public String getAuthor() {
        return author;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public double getMaxPoints() {
        return maxPoints;
    }

    public abstract <T> Correctness checkAnswer(T input);
    public abstract Object getCorrectAnswer();

    public String toStringPrintHistory() {
        return String.format("%s | %s | %s | %d | %.1f | %s",
                date.format(formatter), text, getCorrectAnswer(), difficulty, maxPoints, author);
    }

    public String toStringPrintExam() {
        return String.format("%.1f | %s | %d | %s", maxPoints, text, difficulty, getCorrectAnswer());
    }
}
