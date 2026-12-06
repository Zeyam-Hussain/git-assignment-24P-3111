public class Student {
    private String name;
    private String rollNumber;
    private int[] marks;

    public Student(String name, String rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public int[] getMarks() {
        return marks;
    }

    public double average() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return marks.length == 0 ? 0.0 : (double) total / marks.length;
    }

    public char grade() {
        double average = average();
        if (average >= 85.0) {
            return 'A';
        } else if (average >= 75) {
            return 'B';
        } else if (average >= 65) {
            return 'C';
        } else if (average >= 50) {
            return 'D';
        }
        return 'F';
    }
}
