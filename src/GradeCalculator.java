public class GradeCalculator {
    public static int calculateAverage(int[] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return Math.round((float) sum / marks.length);
    }

    public static char assignLetterGrade(int grade) {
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
