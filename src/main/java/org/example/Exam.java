package org.example;

import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Exam {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");

    private String name;
    private LocalDateTime dateStart;
    private LocalDateTime dateEnd;
    private Set<Question> questionHistory;
    private Set<Question> examQuestions;
    private Map<Student, Double> studentGrades;

    public Exam(String name, LocalDateTime dateStart, LocalDateTime dateEnd) {
        this.name = name;
        this.dateStart = dateStart;
        this.dateEnd = dateEnd;

        this.questionHistory = new TreeSet<>(
                Comparator.comparing(Question::getDate).thenComparing(Question::getAuthor)
        );

        this.examQuestions = new TreeSet<>(
                Comparator.comparingInt(Question::getDifficulty).thenComparing(Question::getText)
        );

        this.studentGrades = new TreeMap<>(
                Comparator.comparing(Student::getName)
        );
    }

    public void addQuestion(Question question) {
        questionHistory.add(question);
        examQuestions.add(question);
    }

    public void printQuestionsHistory(PrintWriter writer) {
        for (Question question : questionHistory)
            writer.println(question.toStringPrintHistory());
    }

    public void printExamQuestions(PrintWriter writer) {
        for (Question question : examQuestions)
            writer.println(question.toStringPrintExam());
    }

    public void submitAnswers(LocalDateTime date, Student student, String[] answers) {
        if (date.isBefore(dateStart) || date.isAfter(dateEnd)) {
            student.addGrade(name, 0);
            studentGrades.put(student, 0.0);
            throw new SubmissionOutsideTimeIntervalException(
                    date.format(formatter) + " | Submission outside of time interval for student " + student.getName()
            );
        }

        double score = 0;
        int i = 0;
        for (Question question : examQuestions) {
            Correctness correctness;
            if (question instanceof MultipleChoiceQuestion)
                correctness = question.checkAnswer(ResponseOption.valueOf(answers[i]));
            else
                correctness = question.checkAnswer(answers[i]);

            score += question.answerPoints(correctness) * question.getMaxPoints();
            i++;
        }

        student.addGrade(name, score);
        studentGrades.put(student, score);
    }

    public void generateExamReport(PrintWriter writer) {
        for (Student student : studentGrades.keySet())
            writer.println(String.format("%s | %.2f", student.getName(), studentGrades.get(student)));
    }
}
