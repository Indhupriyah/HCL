import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class StudentPerformanceAnalytics {

    public static void main(String[] args) {
        List<Student> studentRecords = new ArrayList<>();

        studentRecords.add(new Student(101, "Arun", "CSE", 4, 88, 91, 85));
        studentRecords.add(new Student(102, "Bala", "IT", 4, 72, 68, 75));
        studentRecords.add(new Student(103, "Charan", "ECE", 4, 81, 79, 84));
        studentRecords.add(new Student(104, "Divya", "CSE", 4, 95, 92, 96));
        studentRecords.add(new Student(105, "Ezhil", "IT", 4, 89, 86, 90));
        studentRecords.add(new Student(106, "Farah", "EEE", 4, 65, 71, 69));
        studentRecords.add(new Student(107, "Gokul", "ECE", 4, 76, 82, 78));
        studentRecords.add(new Student(108, "Hari", "EEE", 4, 91, 87, 89));
        studentRecords.add(new Student(109, "Isha", "CSE", 4, 78, 80, 83));
        studentRecords.add(new Student(110, "Jeeva", "IT", 4, 94, 90, 93));

        // An unmodifiable view prevents changes through this reference.
        List<Student> students = Collections.unmodifiableList(studentRecords);

        System.out.println("========== ALL STUDENT RECORDS ==========");
        students.forEach(System.out::println);

        System.out.println("\n========== STUDENTS ABOVE 75% ==========");
        students.stream()
                .filter(student -> student.getPercentage() > 75.0)
                .forEach(System.out::println);

        double averageMarks = students.stream()
                .mapToDouble(Student::getPercentage)
                .average()
                .orElse(0.0);
        System.out.printf("%nAverage student percentage: %.2f%%%n", averageMarks);

        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(Student::getTotalMarks));

        System.out.println("\n========== HIGHEST TOTAL MARKS ==========");
        if (topper.isPresent()) {
            topper.get().toString();
            System.out.println(topper.get());
        } else {
            System.out.println("No student records available.");
        }

        Map<String, List<Student>> departmentGroups = students.stream()
                .collect(Collectors.groupingBy(Student::getDepartment));

        System.out.println("\n========== DEPARTMENT-WISE STUDENTS ==========");
        departmentGroups.forEach((department, records) -> {
            System.out.println("\nDepartment: " + department);
            records.forEach(System.out::println);
        });

        System.out.println("\n========== STUDENTS SORTED BY TOTAL MARKS ==========");
        students.stream()
                .sorted(Comparator.comparingDouble(Student::getTotalMarks).reversed())
                .forEach(System.out::println);

        System.out.println("\n========== TOP 3 STUDENTS ==========");
        students.stream()
                .sorted(Comparator.comparingDouble(Student::getTotalMarks).reversed())
                .limit(3)
                .forEach(System.out::println);

        // Optional handles a search that may not return a student.
        Optional<Student> searchedStudent = students.stream()
                .filter(student -> student.getStudentId() == 999)
                .findFirst();

        System.out.println("\n========== STUDENT SEARCH ==========");
        if (searchedStudent.isPresent()) {
            System.out.println(searchedStudent.get());
        } else {
            System.out.println("Student with ID 999 was not found.");
        }

        // CompletableFuture generates the department report asynchronously.
        System.out.println("\n========== ASYNCHRONOUS DEPARTMENT REPORT ==========");
        CompletableFuture<String> reportFuture = CompletableFuture.supplyAsync(
                () -> generateDepartmentReport(departmentGroups)
        );

        System.out.println(reportFuture.join());
    }

    private static String generateDepartmentReport(Map<String, List<Student>> departmentGroups) {
        StringBuilder report = new StringBuilder();

        departmentGroups.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    String department = entry.getKey();
                    List<Student> records = entry.getValue();

                    double departmentAverage = records.stream()
                            .mapToDouble(Student::getPercentage)
                            .average()
                            .orElse(0.0);

                    Optional<Student> departmentTopper = records.stream()
                            .max(Comparator.comparingDouble(Student::getTotalMarks));

                    report.append("\nDepartment: ").append(department)
                          .append("\nNumber of students: ").append(records.size())
                          .append(String.format("\nAverage percentage: %.2f%%", departmentAverage));

                    report.append("\nDepartment topper: ");
                    if (departmentTopper.isPresent()) {
                        Student student = departmentTopper.get();
                        report.append(student.getStudentName())
                              .append(" (")
                              .append(String.format("%.1f", student.getTotalMarks()))
                              .append("/300)");
                    } else {
                        report.append("No records");
                    }
                    report.append("\n");
                });

        return report.toString();
    }
}
