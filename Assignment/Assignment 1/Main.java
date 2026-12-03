import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {

        // Store at least ten students in a collection
        List<Student> students = Arrays.asList(
            new Student(101, "Arun", 85),
            new Student(102, "Bala", 42),
            new Student(103, "Charan", 67),
            new Student(104, "Divya", 90),
            new Student(105, "Ezhil", 35),
            new Student(106, "Farhan", 55),
            new Student(107, "Gokul", 48),
            new Student(108, "Harini", 76),
            new Student(109, "Ishaan", 50),
            new Student(110, "Janani", 28)
        );

        // Predicate: check whether a student scored 50 or above
        Predicate<Student> passed = student -> student.getMarks() >= 50;

        // Function: convert student details into a display string
        Function<Student, String> studentDetails = student ->
            "ID: " + student.getStudentId()
            + ", Name: " + student.getName()
            + ", Marks: " + student.getMarks();

        // Consumer: print the display string
        Consumer<String> printStudent = result -> System.out.println(result);

        System.out.println("Students who scored 50 or above:");

        students.stream()
                .filter(passed)
                .map(studentDetails)
                .forEach(printStudent);
    }
}
