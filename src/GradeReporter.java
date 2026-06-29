import java.util.Arrays;

public class GradeReporter {
    public static void print(int[] marks, int average, char letterGrade) {
        System.out.print("Marks: ");
        System.out.print(Arrays.toString(marks) + " average: ");
        System.out.print(average + " Letter Grade: " + letterGrade + "\n");

    }
}


