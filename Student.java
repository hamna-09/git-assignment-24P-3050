public class Student {

    String name;
    String rollNumber;
    double marks;

    Student(String name, String rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    double average() {
        return marks;
    }

    String grade() {
        if (average() >= 85) {
            return "A";
        } else if (average() >= 80) {
            return "B";
        } else if (average() >= 70) {
            return "C";
        } else if (average() >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}
