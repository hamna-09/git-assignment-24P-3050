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
}
