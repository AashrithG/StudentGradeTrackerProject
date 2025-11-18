package studentgradetracker;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Student Grade Tracker ===");
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("How many grades? ");
        int count = scanner.nextInt();

        double[] grades = new double[count];

        // Loop
        for (int i = 0; i < count; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = scanner.nextDouble();
        }

        // Create Student object (OOP)
        Student student = new Student(name, grades);

        System.out.println("\n--- RESULTS ---");
        student.printGrades();

        double avg = GradeCalculator.calculateAverage(grades);
        char letter = GradeCalculator.calculateLetterGrade(avg);

        System.out.println("Average: " + avg);
        System.out.println("Letter Grade: " + letter);
        System.out.println("Highest Grade: " + GradeCalculator.highest(grades));
        System.out.println("Lowest Grade: " + GradeCalculator.lowest(grades));

        System.out.println("\nThanks for using the Grade Tracker!");
        scanner.close();
    }
}
