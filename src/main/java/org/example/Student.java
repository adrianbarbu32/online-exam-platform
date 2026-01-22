package org.example;

import java.util.HashMap;
import java.util.Map;

public class Student {
    private Map<String, Double> grades;
    private String name;
    private String group;

    public Student(String name, String group) {
        grades = new HashMap<>();
        this.name = name;
        this.group = group;
    }

    public String getName() {
        return name;
    }

    public void addGrade(String examName, double points) {
        grades.put(examName, points);
    }

    public double getGrade(String examName) {
        return grades.get(examName);
    }
}
