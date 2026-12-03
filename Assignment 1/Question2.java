import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Question2 {

    static class Student {
        private int studentId;
        private String name;
        private double marks;

        Student(int studentId, String name, double marks) {
            this.studentId = studentId;
            this.name = name;
            this.marks = marks;
        }

        public int getStudentId() {
            return studentId;
        }

        public String getName() {
            return name;
        }

        public double getMarks() {
            return marks;
        }
    }

    public static void main(String[] args) {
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

        // Predicate filters students who scored 50 or above.
        Predicate<Student> passed = student -> student.getMarks() >= 50;

        // Function converts each student into a display string.
        Function<Student, String> toDisplayString = student ->
                "ID: " + student.getStudentId()
                + ", Name: " + student.getName()
                + ", Marks: " + student.getMarks();

        // Consumer prints the display string.
        Consumer<String> printResult = result -> System.out.println(result);

        System.out.println("Students who scored 50 or above:");
        students.stream()
                .filter(passed)
                .map(toDisplayString)
                .forEach(printResult);
    }
}
