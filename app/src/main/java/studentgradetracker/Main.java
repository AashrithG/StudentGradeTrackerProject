package studentgradetracker;

import java.util.Scanner; // import is used to get classes from another package

public class Main {

    public static void main(String[] args) {
        //Define a scanner: This reads inputs
        Scanner scanner = new Scanner(System.in);

        //Opening Output Line
        System.out.println("=== Student Grade Tracker ===");
        
        //Ask for name + scan user input
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        //Ask for number of grades + scan user input
        System.out.print("How many grades? ");
        int count = scanner.nextInt();

        //Create an array: list of doubles
        double[] grades = new double[count];

        /*Loop through and ask the user for each grade
        Add each of these values to the grade array*/
        for(int i = 0; i < count; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = scanner.nextDouble();
        }

        //Create Student Object
        Student student = new Student(name, grades);

        /*
        Print out the results
        Recall that \n is equivalent to pressing enter: moves to a new line
        */
        
        System.out.println("\n--- RESULTS ---");

        /* 
        Print out the grades
        Notice that you call the printGrades function from the student class (you wrote this earlier!) 
        The format is object.method(inputs); In this case, there are no inputs.
        */
        student.printGrades();

        /* 
        GradeCalculator does not have a constructor
        We simply refer to class
        The format is class.method(inputs);
        */
       
        double avg = GradeCalculator.calculateAverage(grades);
        char letter = GradeCalculator.calculateLetterGrade(avg);
        
        /*
        Prints out processed grade info
        */
        System.out.println("Average: " + avg);
        System.out.println("Letter Grade: " + letter);
        System.out.println("Highest Grade: " + GradeCalculator.highest(grades));
        System.out.println("Lowest Grade: " + GradeCalculator.lowest(grades));

        System.out.println("\nThanks for using the Grade Tracker!");

        
        //Closing scanner: Stop Reading Inputs (good practice, can cause issues in time-intensive programs)
        scanner.close();
    }
}
