package daily.day28;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional(readOnly = true)
    public Page<Student> getStudentsByCourse(
            String courseName, int page, int size) {

        if (page < 0 || size <= 0) {
            throw new IllegalArgumentException(
                    "Page must be zero or greater and size must be positive"
            );
        }

        PageRequest pageRequest = PageRequest.of(
                page,
                size,
                Sort.by("name").ascending()
        );

        return studentRepository.findByCourse_CourseName(
                courseName,
                pageRequest
        );
    }

    @Transactional
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
}
