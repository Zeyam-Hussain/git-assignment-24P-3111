public class GradeTracker {
    public static void main(String[] args) {
        Student studentOne = new Student("Zeyam Hussain", "24P-3111", new int[]{85, 90, 88});
        Student studentTwo = new Student("Ahmed Ali", "24P-3112", new int[]{72, 78, 75});
        Student studentThree = new Student("Sara Khan", "24P-3113", new int[]{91, 94, 89});

        printAverage(studentOne);
        printAverage(studentTwo);
        printAverage(studentThree);
    }

    private static void printAverage(Student student) {
        System.out.printf("%s (Roll: %s) average: %.2f%n",
                student.getName(), student.getRollNumber(), student.average());
    }
}
