package org.example;

import java.time.LocalDateTime;

public class OpenEndedQuestion extends Question {
    private String correctAnswer;

    public OpenEndedQuestion(String text, String author, LocalDateTime date, int difficulty, double maxPoints, String correctAnswer) {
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

        int error = (int)Math.round(correctAnswerLen * 0.3);

        int minDif = correctAnswerLen - error;
        int maxDif = correctAnswerLen + error;

        if (answerLen >= minDif && answerLen <= maxDif &&
                (correctAnswer.contains(studentAnswer) || studentAnswer.contains(correctAnswer)))
            return Correctness.PARTIAL;

        return Correctness.WRONG;
    }

    public double answerPoints(Correctness correctness) {
        if (correctness == Correctness.CORRECT)
            return 1;

        if (correctness == Correctness.PARTIAL)
            return 0.7;

        return 0;
    }
}
