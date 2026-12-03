package ru.petrova.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student {
    private String name;
    private final List<Integer> grades;

    public Student(String name) {
        setName(name);
        this.grades = new ArrayList<>();
    }

    public Student(String name, int... grades) {
        setName(name);
        this.grades = new ArrayList<>();
        for (int grade : grades) {
            addGrade(grade);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        this.name = name.trim();
    }

    public void addGrade(int grade) {
        if (grade < 2 || grade > 5) {
            throw new IllegalArgumentException(
                    "Оценка должна быть в диапазоне от 2 до 5, получено: " + grade);
        }
        grades.add(grade);
    }

    public List<Integer> getGrades() {
        return Collections.unmodifiableList(grades);
    }

    public double getAverage() {
        if (grades.isEmpty()) return 0;
        double sum = 0;
        for (int grade : grades) sum += grade;
        return sum / grades.size();
    }

    public boolean isExcellent() {
        if (grades.isEmpty()) return false;
        for (int grade : grades) {
            if (grade != 5) return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return name + ": " + grades;
    }
}
