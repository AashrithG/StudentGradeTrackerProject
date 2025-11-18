package studentgradetracker;

import java.util.Arrays;

public class Student extends Person {
    private double[] grades; // Array of grades

    public Student(String name, double[] grades) {
        super(name);         // Inheritance
        this.grades = grades;
    }

    public double[] getGrades() {
        return grades;
    }

    public void printGrades() {
        System.out.println("Grades for " + name + ": " + Arrays.toString(grades));
    }
}