package studentgradetracker;

public class GradeCalculator {

    public static double calculateAverage(double[] grades) {
        double sum = 0;

        // Loop to calculate sum
        for (double g : grades) {
            sum += g;
        }

        return grades.length > 0 ? sum / grades.length : 0;
    }

    public static char calculateLetterGrade(double avg) {
        // Conditionals
        if (avg >= 90) return 'A';
        else if (avg >= 80) return 'B';
        else if (avg >= 70) return 'C';
        else if (avg >= 60) return 'D';
        else return 'F';
    }

    public static double highest(double[] grades) {
        double max = Double.MIN_VALUE;
        for (double g : grades) {
            if (g > max) max = g; // Conditional
        }
        return max;
    }

    public static double lowest(double[] grades) {
        double min = Double.MAX_VALUE;
        for (double g : grades) {
            if (g < min) min = g;
        }
        return min;
    }
}