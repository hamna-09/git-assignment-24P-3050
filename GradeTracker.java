public class GradeTracker {

    public static void main(String[] args) {

        Student s1 = new Student("Hamna", "24P-3050", 85);
        Student s2 = new Student("Ali", "24P-3051", 90);
        Student s3 = new Student("Sara", "24P-3052", 75);

        System.out.println("Student Averages:");

        System.out.println(s1.name + ": " + s1.average());
        System.out.println(s2.name + ": " + s2.average());
        System.out.println(s3.name + ": " + s3.average());
    }
}
