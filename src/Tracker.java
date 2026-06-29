import java.util.Arrays;

public class Tracker {
    public static void main(String[] args) {
        int[][] STUDENT_MARKS = {
                {4, 3, 2, 1},
                {1, 1, 2, 1},
                {10, 10, 10, 10},
                {4, 3, 2, 1},
                {8, 8, 8, 3},
                {0, 1, 1, 3},
                {2, 1, 2, 0},
                {0, 0, 1, 0},
        };
        printMarks(STUDENT_MARKS);
    }


    public static void printMarks(int[][] marks) {
        for (int[] row : marks) {
            int average = GradeCalculator.calculateAverage(row);
            char letter = GradeCalculator.assignLetterGrade(average);
            GradeReporter.print(row, average, letter);
        }
    }


}
