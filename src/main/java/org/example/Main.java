package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");

    private static void parseCreateExam(String[] commandParts, Platform platform) {
        String name = commandParts[2];
        LocalDateTime dateStart = LocalDateTime.parse(commandParts[3], formatter);
        LocalDateTime dateEnd = LocalDateTime.parse(commandParts[4], formatter);

        platform.createExam(name, dateStart, dateEnd);
    }

    private static void parseAddQuestion(String[] commandParts, Platform platform) {
        LocalDateTime date = LocalDateTime.parse(commandParts[0], formatter);
        String questionType = commandParts[2];
        String examName = commandParts[3];
        String author =  commandParts[4];
        int difficulty = Integer.parseInt(commandParts[5]);
        double maxPoints = Double.parseDouble(commandParts[6]);
        String text = commandParts[7];
        String answer = commandParts[8];

        platform.addQuestion(date, questionType, examName, author, difficulty, maxPoints, text, answer);
    }

    private static void parsePrintHistory(String[] commandParts, Platform platform) {
        String timestamp = commandParts[0];
        String examName = commandParts[2];

        platform.printQuestionsHistory(timestamp, examName);
    }

    private static void parsePrintExam(String[] commandParts, Platform platform) {
        String timestamp = commandParts[0];
        String examName = commandParts[2];

        platform.printExam(timestamp, examName);
    }

    private static void parseRegisterStudent(String[] commandParts, Platform platform) {
        String name = commandParts[2];
        String group =  commandParts[3];

        platform.registerStudent(name, group);
    }

    private static void parseSubmitExam(String[] commandParts, Platform platform) {
        LocalDateTime date = LocalDateTime.parse(commandParts[0], formatter);
        String examName = commandParts[2];
        String studentName = commandParts[3];
        String[] answers = Arrays.copyOfRange(commandParts, 4, commandParts.length);

        platform.submitExam(date, examName, studentName, answers);
    }

    private static void parseStudentScore(String[] commandParts, Platform platform) {
        String date = commandParts[0];
        String studentName = commandParts[2];
        String examName = commandParts[3];

        platform.showStudentScore(date, studentName, examName);
    }

    private static void parseGenerateReport(String[] commandParts, Platform platform) {
        String date = commandParts[0];
        String examName = commandParts[2];

        platform.generateReport(date, examName);
    }

    public static void main(String[] args) {
        String antetResources = "src/main/resources/";
        String testDir = antetResources + args[0] + "/";
        String inputFileName = testDir + "input.in";

        File inputFile = new File(inputFileName);
        Scanner scanner;
        try {
            scanner = new Scanner(inputFile);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        Platform platform = new Platform(testDir);

        while (scanner.hasNextLine()) {
            String command = scanner.nextLine();

            String[] commandParts = command.split(" \\| ");

            switch (commandParts[1]) {
                case "create_exam":
                    parseCreateExam(commandParts, platform);
                    break;
                case "add_question":
                    parseAddQuestion(commandParts, platform);
                    break;
                case "list_questions_history":
                    parsePrintHistory(commandParts, platform);
                    break;
                case "print_exam":
                    parsePrintExam(commandParts, platform);
                    break;
                case "register_student":
                    parseRegisterStudent(commandParts, platform);
                    break;
                case "submit_exam":
                    parseSubmitExam(commandParts, platform);
                    break;
                case "show_student_score":
                    parseStudentScore(commandParts, platform);
                    break;
                case "generate_report":
                    parseGenerateReport(commandParts, platform);
                    break;
                case "exit":
                    break;
            }
        }
    }
}