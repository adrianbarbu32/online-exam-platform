package org.example;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class Platform {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");

    private String testDir;
    private Map<String, Exam> exams;
    private Map<String, Student> students;

    public Platform(String testDir) {
        this.testDir = testDir;
        this.exams = new HashMap<>();
        this.students = new HashMap<>();
    }

    public void createExam(String name, LocalDateTime dateStart, LocalDateTime dateEnd) {
        Exam exam = new Exam(name, dateStart, dateEnd);
        exams.put(name, exam);
    }

    public void addQuestion(LocalDateTime date, String questionType, String examName, String author, int difficulty,
                            double maxPoints, String text, String answer) {
        Question question;

        switch (questionType) {
            case "open_ended":
                question = new OpenEndedQuestion(text, author, date, difficulty, maxPoints, answer);
                break;
            case "fill_in_the_blank":
                question = new FillInTheBlankQuestion(text, author, date, difficulty, maxPoints, answer);
                break;
            case "multiple_choice":
                question = new MultipleChoiceQuestion(text, author, date, difficulty, maxPoints, ResponseOption.valueOf(answer));
                break;
            default:
                throw new IllegalArgumentException("Invalid question type");
        }

        exams.get(examName).addQuestion(question);
    }

    public void printQuestionsHistory(String timestamp, String examName) {
        String outputFileName = testDir + "questions_history_" + examName + "_" + timestamp + ".out";
        Exam exam = exams.get(examName);

        try (PrintWriter writer = new PrintWriter(new FileOutputStream(outputFileName))) {
            exam.printQuestionsHistory(writer);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void printExam(String date, String examName) {
        String outputFileName = testDir + "print_exam_" + examName + "_" + date + ".out";
        Exam exam = exams.get(examName);

        try (PrintWriter writer = new PrintWriter(new FileOutputStream(outputFileName))) {
            exam.printExamQuestions(writer);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void registerStudent(String name, String group) {
        Student student = new Student(name, group);
        students.put(name, student);
    }

    public void submitExam(LocalDateTime date, String examName, String studentName, String[] answers) {
        Exam exam = exams.get(examName);
        Student student = students.get(studentName);

        try {
            exam.submitAnswers(date, student, answers);
        } catch (SubmissionOutsideTimeIntervalException error1) {
            String outputFileName = testDir + "console.out";
            try (PrintWriter writer = new PrintWriter(new FileOutputStream(outputFileName, true))) {
                writer.println(error1.toString());
            } catch (FileNotFoundException error2) {
                throw new RuntimeException(error2);
            }
        }
    }

    public void showStudentScore(String date, String studentName, String examName) {
        String outputFileName = testDir + "console.out";

        try (PrintWriter writer = new PrintWriter(new FileOutputStream(outputFileName, true))) {
            Student student =  students.get(studentName);
            double points = student.getGrade(examName);

            writer.println(String.format("%s | The score of %s for exam %s is %.2f",
                    date, studentName, examName, points));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void generateReport(String date, String examName) {
        String outputFileName = testDir + "exam_report_" + examName + "_" + date + ".out";
        Exam exam = exams.get(examName);

        try (PrintWriter writer = new PrintWriter(new FileOutputStream(outputFileName))) {
            exam.generateExamReport(writer);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
