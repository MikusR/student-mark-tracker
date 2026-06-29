import java.util.Arrays;

public class Tracker {
    public static void main(String[] args) {
        int[][] marks = {
                {4, 3, 2, 1},
                {1, 1, 3, 1},
                {10, 10, 10, 10},
                {4, 3, 2, 1},
                {8, 8, 8, 3},
                {0, 1, 1, 3},
                {2, 1, 2, 0},
                {0, 0, 2, 0},
        };
        printMarks(marks);
    }

    public static int average(int[] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (int) (sum / marks.length);
    }

    public static void printMarks(int[][] marks) {
        for (int[] row : marks) {
            System.out.print("Marks: ");
            System.out.print(Arrays.toString(row) + " average: ");
            System.out.print(average(row) + " Letter Grade: ");
            System.out.println(letterGrade(average(row)));

        }
    }

    public static char letterGrade(int grade) {
        return switch (grade) {
            case 10, 9, 8 -> 'A';
            case 7, 6 -> 'B';
            case 5, 4 -> 'C';
            case 3, 2 -> 'D';
            case 1 -> 'E';
            case 0 -> 'F';
            default -> '?';
        };
    }
}
