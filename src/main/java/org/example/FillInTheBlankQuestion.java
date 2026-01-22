package org.example;

import java.time.LocalDateTime;

public class FillInTheBlankQuestion extends Question {
    private String correctAnswer;

    public FillInTheBlankQuestion(String text, String author, LocalDateTime date, int difficulty, double maxPoints, String correctAnswer) {
        super(text, author, date, difficulty, maxPoints);
        this.correctAnswer = correctAnswer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public <T> Correctness checkAnswer(T answer) {
        String studentAnswer = (String) answer;

        if (studentAnswer.equals(correctAnswer))
            return Correctness.CORRECT;

        int correctAnswerLen = correctAnswer.length();
        int answerLen = studentAnswer.length();

        int minDif = correctAnswerLen - 2;
        int maxDif = correctAnswerLen + 2;

        if (answerLen >= minDif && answerLen <= maxDif &&
                (correctAnswer.contains(studentAnswer) || studentAnswer.contains(correctAnswer)))
            return Correctness.PARTIAL;

        return Correctness.WRONG;
    }

    public double answerPoints(Correctness correctness) {
        if (correctness == Correctness.CORRECT)
            return 1;

        if (correctness == Correctness.PARTIAL)
            return 0.5;

        return 0;
    }
}
