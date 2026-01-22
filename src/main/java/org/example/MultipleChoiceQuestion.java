package org.example;

import java.time.LocalDateTime;

public class MultipleChoiceQuestion extends Question {
    private ResponseOption correctAnswer;

    public MultipleChoiceQuestion(String text, String author, LocalDateTime date, int difficulty, double maxPoints, ResponseOption correctAnswer) {
        super(text, author, date, difficulty, maxPoints);
        this.correctAnswer = correctAnswer;
    }

    public ResponseOption getCorrectAnswer() {
        return correctAnswer;
    }

    public <T> Correctness checkAnswer(T answer) {
        ResponseOption studentAnswer = (ResponseOption) answer;

        if (studentAnswer.equals(correctAnswer))
            return Correctness.CORRECT;

        return Correctness.WRONG;
    }

    public double answerPoints(Correctness correctness) {
        if (correctness == Correctness.CORRECT)
            return 1;

        return 0;
    }
}
