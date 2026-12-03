import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.IntStream;

public class Main {

    // Switch expression to map marks to grades
    public static String getGrade(int marks) {
        return switch (marks / 10) {
            case 10, 9 -> "A";
            case 8, 7 -> "B";
            case 6 -> "C";
            case 5 -> "D";
            default -> "F";
        };
    }

    public static void main(String[] args) {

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

        // Functional interfaces
        Predicate<Student> passed = student -> student.getMarks() >= 50;
        ToIntFunction<Student> marksExtractor = Student::getMarks;
        Consumer<Student> printStudent = student ->
            System.out.println(student.getName() + " - " + student.getMarks()
                + " - Grade " + getGrade(student.getMarks()));

        // Stream pipeline: passed count, highest mark and average mark
        long passedCount = students.stream()
                .filter(passed)
                .count();

        IntStream marksStream = students.stream().mapToInt(marksExtractor);
        int highestMark = marksStream.max().orElse(0);

        double averageMark = students.stream()
                .mapToInt(marksExtractor)
                .average()
                .orElse(0.0);

        // Optional: search for a student safely
        int searchId = 111;
        Optional<Student> foundStudent = students.stream()
                .filter(student -> student.getStudentId() == searchId)
                .findFirst();

        System.out.println("Student Search (ID: " + searchId + "):");
        foundStudent.ifPresentOrElse(
            student -> System.out.println("Found: " + student.getName()),
            () -> System.out.println("No student found with this ID.")
        );

        // Print student report using a Java text block
        String report = """
                STUDENT MARK REPORT
                -------------------
                Total Students : %d
                Passed Students: %d
                Highest Mark   : %d
                Average Mark   : %.2f
                """.formatted(students.size(), passedCount, highestMark, averageMark);

        System.out.println();
        System.out.println(report);

        System.out.println("STUDENT GRADES");
        students.stream()
                .filter(passed)
                .forEach(printStudent);
    }
}
