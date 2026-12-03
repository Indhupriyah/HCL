import java.util.List;

public class StudentSearch {
    public static Student findByRegisterNumber(
            List<Student> students, String registerNumber) {
        for (Student student : students) {
            if (student.getRegisterNumber().equalsIgnoreCase(registerNumber)) {
                return student;
            }
        }
        return null;
    }
}
