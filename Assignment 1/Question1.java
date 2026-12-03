import java.util.ArrayList;
import java.util.List;

public class Question1 {

    // Student class stores the details of each student.
    static class Student {
        private int studentId;
        private String name;
        private double marks;

        Student(int studentId, String name, double marks) {
            this.studentId = studentId;
            this.name = name;
            this.marks = marks;
        }

        void displayDetails() {
            System.out.println("ID: " + studentId
                    + ", Name: " + name
                    + ", Marks: " + marks);
        }
    }

    public static void main(String[] args) {
        // Collection containing 10 students.
        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Arun", 85));
        students.add(new Student(102, "Priya", 72));
        students.add(new Student(103, "Kavin", 45));
        students.add(new Student(104, "Divya", 90));
        students.add(new Student(105, "Rahul", 38));
        students.add(new Student(106, "Meena", 67));
        students.add(new Student(107, "Vijay", 55));
        students.add(new Student(108, "Anu", 49));
        students.add(new Student(109, "Sanjay", 78));
        students.add(new Student(110, "Nithya", 62));

        System.out.println("Student Details");
        for (Student student : students) {
            student.displayDetails();
        }
    }
}
