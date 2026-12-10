import java.util.Arrays;
import java.util.List;

public class Student {
    private final int studentId;
    private final String studentName;
    private final String department;
    private final int semester;
    private final double subject1Marks;
    private final double subject2Marks;
    private final double subject3Marks;

    public Student(int studentId, String studentName, String department, int semester,
                   double subject1Marks, double subject2Marks, double subject3Marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.subject1Marks = subject1Marks;
        this.subject2Marks = subject2Marks;
        this.subject3Marks = subject3Marks;
    }

    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getDepartment() { return department; }
    public int getSemester() { return semester; }
    public double getSubject1Marks() { return subject1Marks; }
    public double getSubject2Marks() { return subject2Marks; }
    public double getSubject3Marks() { return subject3Marks; }

    public double getTotalMarks() {
        return subject1Marks + subject2Marks + subject3Marks;
    }

    public double getPercentage() {
        return getTotalMarks() / 3.0;
    }

    public List<Double> getMarks() {
        return Arrays.asList(subject1Marks, subject2Marks, subject3Marks);
    }

    @Override
    public String toString() {
        return String.format(
            "ID: %d | Name: %-12s | Department: %-5s | Semester: %d | Marks: %.1f, %.1f, %.1f | Total: %.1f/300 | Percentage: %.2f%%",
            studentId, studentName, department, semester,
            subject1Marks, subject2Marks, subject3Marks, getTotalMarks(), getPercentage()
        );
    }
}
